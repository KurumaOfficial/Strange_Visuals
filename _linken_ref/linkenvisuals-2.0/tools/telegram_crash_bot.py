import json
import os
import sys
import threading
import time
import uuid
from http.server import BaseHTTPRequestHandler, ThreadingHTTPServer
from pathlib import Path
from typing import Dict, Iterator, List, Optional, Set, Tuple
from urllib import error, parse, request

MAX_UPLOAD_BYTES = 50 * 1024 * 1024
DEFAULT_API_BASE = "https://api.telegram.org"

CODE_BOT_TOKEN = ""
CODE_CHAT_ID = ""

BOT_TOKEN = os.getenv("TG_BOT_TOKEN", CODE_BOT_TOKEN).strip()
CHAT_ID = os.getenv("TG_CHAT_ID", CODE_CHAT_ID).strip()
API_BASE = os.getenv("TG_API_BASE", DEFAULT_API_BASE).strip().rstrip("/")

CRASH_DIR = Path(os.getenv("CRASH_DIR", "run/crash-reports"))
CRASH_STATE_FILE = Path(os.getenv("CRASH_STATE_FILE", "run/linkenvisuals/tg-crash-sent.pybot.json"))
CRASH_POLL_INTERVAL_SEC = max(2, int(os.getenv("CRASH_POLL_INTERVAL_SEC", "10")))
CRASH_SCAN_MAX_BYTES = max(1024, int(os.getenv("CRASH_SCAN_MAX_BYTES", str(2 * 1024 * 1024))))
LINKEN_CRASH_MARKERS = (
    "linkenvisuals",
    "ru.method.linkenvisuals",
    "linkenvisuals.mixins",
    "[linkenvisuals]",
)

STATS_BIND_HOST = os.getenv("STATS_BIND_HOST", "127.0.0.1").strip()
STATS_BIND_PORT = int(os.getenv("STATS_BIND_PORT", "8091"))
STATS_ONLINE_TTL_SEC = max(10, int(os.getenv("STATS_ONLINE_TTL_SEC", "120")))
STATS_STATE_FILE = Path(os.getenv("STATS_STATE_FILE", "run/linkenvisuals/stats-bot-state.json"))
CONTROL_STATE_FILE = Path(os.getenv("BUILD_CONTROL_STATE_FILE", "run/linkenvisuals/build-control.json"))

BOT_POLL_TIMEOUT_SEC = max(2, int(os.getenv("BOT_POLL_TIMEOUT_SEC", "12")))
ALLOWED_CHAT_ID = os.getenv("TG_ALLOWED_CHAT_ID", CHAT_ID).strip()
SPECIAL_LOCATIONS = {"menu", "singleplayer", "unknown", "lan", "realms"}

stats_lock = threading.Lock()
stats_state = {
    "launchCount": 0,
    "launchByLocation": {},
    "heartbeatByLocation": {},
    "users": {}
}
build_control_state = {
    "disabled": False,
    "reason": "",
    "updatedAt": 0,
}


def now() -> int:
    return int(time.time())


def api_url(method: str) -> str:
    return f"{API_BASE}/bot{BOT_TOKEN}/{method}"


def is_placeholder(value: str) -> bool:
    normalized = str(value or "").strip()
    return normalized in {"PASTE_BOT_TOKEN_HERE", "PASTE_CHAT_ID_HERE"}


def safe_trim(value) -> str:
    return str(value or "").strip()


def extract_host(raw: str) -> str:
    value = safe_trim(raw).lower()
    if not value:
        return ""

    if "://" in value:
        value = value.split("://", 1)[1]

    value = value.split("/", 1)[0].split("?", 1)[0].split("#", 1)[0].strip()
    if not value:
        return ""

    if value.startswith("["):
        closing = value.find("]")
        if closing > 1:
            return value[1:closing].strip()

    if value.count(":") == 1:
        host, maybe_port = value.rsplit(":", 1)
        if maybe_port.isdigit():
            return host.strip()

    return value.strip()


def normalize_location(raw: str) -> str:
    value = safe_trim(raw).lower()
    if not value:
        return "unknown"
    if value in SPECIAL_LOCATIONS:
        return value

    host = extract_host(value)
    if not host:
        return "unknown"
    if host in SPECIAL_LOCATIONS:
        return host

    return host[:120]


def is_server_location(location: str) -> bool:
    value = safe_trim(location).lower()
    if not value or value in SPECIAL_LOCATIONS:
        return False
    return "." in value and any(ch.isalpha() for ch in value)


def merge_mapped_bucket(bucket: dict) -> Dict[str, int]:
    merged: Dict[str, int] = {}
    if not isinstance(bucket, dict):
        return merged
    for loc, count in bucket.items():
        normalized = normalize_location(loc)
        merged[normalized] = merged.get(normalized, 0) + safe_int(count, 0)
    return merged


def migrate_stats_locations():
    with stats_lock:
        stats_state["launchByLocation"] = merge_mapped_bucket(stats_state.get("launchByLocation", {}))
        stats_state["heartbeatByLocation"] = merge_mapped_bucket(stats_state.get("heartbeatByLocation", {}))
        users = stats_state.get("users", {})
        if not isinstance(users, dict):
            stats_state["users"] = {}
            return
        for user_id, payload in users.items():
            if not isinstance(payload, dict):
                users[user_id] = {}
                continue
            payload["location"] = normalize_location(payload.get("location", "unknown"))
            payload["locationCounts"] = merge_mapped_bucket(payload.get("locationCounts", {}))


def percentage_text(part: int, total: int) -> str:
    if total <= 0:
        return "0%"
    pct = (part * 100.0) / total
    rounded = round(pct)
    if abs(pct - rounded) < 0.05:
        return f"{int(rounded)}%"
    return f"{pct:.1f}%"


def safe_int(value, fallback: int) -> int:
    try:
        return int(value)
    except Exception:
        return fallback


def load_json(path: Path, fallback):
    if not path.is_file():
        return fallback
    try:
        return json.loads(path.read_text("utf-8"))
    except Exception:
        return fallback


def write_json(path: Path, payload):
    path.parent.mkdir(parents=True, exist_ok=True)
    path.write_text(json.dumps(payload, ensure_ascii=False), encoding="utf-8")


def load_crash_state(path: Path) -> Set[str]:
    data = load_json(path, {})
    sent = data.get("sent", [])
    return {str(item).strip() for item in sent if str(item).strip()}


def save_crash_state(path: Path, sent: Set[str]):
    write_json(path, {"sent": sorted(sent), "baselineCreated": True, "updatedAt": now()})


def has_crash_baseline(path: Path) -> bool:
    data = load_json(path, {})
    return isinstance(data, dict) and bool(data.get("baselineCreated", False))


def load_stats_state(path: Path):
    global stats_state
    data = load_json(path, {})
    if not isinstance(data, dict):
        return
    stats_state = {
        "launchCount": safe_int(data.get("launchCount", 0), 0),
        "launchByLocation": dict(data.get("launchByLocation", {})) if isinstance(data.get("launchByLocation"), dict) else {},
        "heartbeatByLocation": dict(data.get("heartbeatByLocation", {})) if isinstance(data.get("heartbeatByLocation"), dict) else {},
        "users": dict(data.get("users", {})) if isinstance(data.get("users"), dict) else {}
    }
    migrate_stats_locations()


def save_stats_state(path: Path):
    with stats_lock:
        payload = {
            "launchCount": safe_int(stats_state.get("launchCount", 0), 0),
            "launchByLocation": stats_state.get("launchByLocation", {}),
            "heartbeatByLocation": stats_state.get("heartbeatByLocation", {}),
            "users": stats_state.get("users", {}),
            "updatedAt": now()
        }
    write_json(path, payload)


def load_build_control_state(path: Path):
    global build_control_state
    data = load_json(path, {})
    if not isinstance(data, dict):
        return
    build_control_state = {
        "disabled": bool(data.get("disabled", False)),
        "reason": safe_trim(data.get("reason", "")),
        "updatedAt": safe_int(data.get("updatedAt", 0), 0),
    }


def save_build_control_state(path: Path):
    write_json(path, {
        "disabled": bool(build_control_state.get("disabled", False)),
        "reason": safe_trim(build_control_state.get("reason", "")),
        "updatedAt": safe_int(build_control_state.get("updatedAt", 0), 0),
    })


def set_build_disabled(disabled: bool, reason: str = ""):
    build_control_state["disabled"] = bool(disabled)
    build_control_state["reason"] = safe_trim(reason)
    build_control_state["updatedAt"] = now()
    save_build_control_state(CONTROL_STATE_FILE)


def format_build_status() -> str:
    disabled = bool(build_control_state.get("disabled", False))
    reason = safe_trim(build_control_state.get("reason", ""))
    if disabled:
        return "BuildControl: билд выключен" + (f"\nПричина: {reason}" if reason else "")
    return "BuildControl: билд включен"


def fingerprint(path: Path) -> str:
    stat = path.stat()
    return f"{path.name}|{stat.st_size}|{int(stat.st_mtime)}"


def iter_crash_reports(crash_dir: Path) -> Iterator[Path]:
    if not crash_dir.is_dir():
        return
    for item in sorted(crash_dir.iterdir(), key=lambda p: p.name):
        if item.is_file() and item.suffix.lower() == ".txt":
            yield item


def is_linkenvisuals_crash(path: Path) -> bool:
    try:
        with path.open("rb") as file:
            raw = file.read(CRASH_SCAN_MAX_BYTES)
    except Exception as exc:
        print(f"[tg-crash-bot] failed to inspect {path.name}: {exc}")
        return False
    text = raw.decode("utf-8", "ignore").lower()
    return any(marker in text for marker in LINKEN_CRASH_MARKERS)


def baseline_existing_crashes(sent: Set[str]) -> bool:
    changed = False
    for report in iter_crash_reports(CRASH_DIR):
        try:
            fp = fingerprint(report)
        except Exception as exc:
            print(f"[tg-crash-bot] fingerprint failed for {report.name}: {exc}")
            continue
        if fp not in sent:
            sent.add(fp)
            changed = True
    if changed:
        print(f"[tg-crash-bot] baseline created for existing crash reports: {len(sent)}")
    return changed


def build_multipart(chat_id: str, caption: str, file_name: str, file_bytes: bytes, content_type: str) -> Tuple[bytes, str]:
    boundary = f"----LVPyBoundary{uuid.uuid4().hex}"
    boundary_bytes = boundary.encode("utf-8")
    crlf = b"\r\n"

    chunks: List[bytes] = []

    def text_part(name: str, value: str):
        chunks.extend([
            b"--" + boundary_bytes + crlf,
            f'Content-Disposition: form-data; name="{name}"'.encode("utf-8") + crlf,
            crlf,
            value.encode("utf-8") + crlf,
        ])

    text_part("chat_id", chat_id)
    if caption.strip():
        text_part("caption", caption.strip())

    chunks.extend([
        b"--" + boundary_bytes + crlf,
        f'Content-Disposition: form-data; name="document"; filename="{file_name}"'.encode("utf-8") + crlf,
        f"Content-Type: {content_type}".encode("utf-8") + crlf,
        crlf,
        file_bytes,
        crlf,
        b"--" + boundary_bytes + b"--" + crlf,
    ])

    return b"".join(chunks), boundary


def send_document(path: Path, caption: str) -> Tuple[bool, str]:
    if is_placeholder(BOT_TOKEN):
        return False, "bot_token_placeholder"
    if is_placeholder(CHAT_ID):
        return False, "chat_id_placeholder"
    if not BOT_TOKEN:
        return False, "empty_bot_token"
    if not CHAT_ID:
        return False, "empty_chat_id"
    if not path.is_file():
        return False, "file_not_found"
    if path.stat().st_size > MAX_UPLOAD_BYTES:
        return False, "file_too_large"

    file_bytes = path.read_bytes()
    body, boundary = build_multipart(CHAT_ID, caption, path.name.replace('"', "_"), file_bytes, "text/plain")
    req = request.Request(
        api_url("sendDocument"),
        data=body,
        method="POST",
        headers={"Content-Type": f"multipart/form-data; boundary={boundary}"},
    )
    try:
        with request.urlopen(req, timeout=20) as resp:
            raw = resp.read().decode("utf-8", "replace")
            if resp.status != 200:
                return False, f"http_{resp.status}"
            payload = json.loads(raw)
            if payload.get("ok") is True:
                return True, ""
            return False, "telegram_not_ok"
    except error.HTTPError as exc:
        return False, f"http_{exc.code}"
    except Exception as exc:
        return False, f"{exc.__class__.__name__}:{exc}"


def send_message(chat_id: str, text: str) -> Tuple[bool, str]:
    payload = {"chat_id": chat_id, "text": text}
    data = json.dumps(payload, ensure_ascii=False).encode("utf-8")
    req = request.Request(
        api_url("sendMessage"),
        data=data,
        method="POST",
        headers={"Content-Type": "application/json"},
    )
    try:
        with request.urlopen(req, timeout=20) as resp:
            raw = resp.read().decode("utf-8", "replace")
            if resp.status != 200:
                return False, f"http_{resp.status}"
            body = json.loads(raw)
            return (body.get("ok") is True), "ok" if body.get("ok") is True else "telegram_not_ok"
    except Exception as exc:
        return False, f"{exc.__class__.__name__}:{exc}"


def get_updates(offset: Optional[int], timeout_sec: int) -> List[dict]:
    params = {"timeout": timeout_sec}
    if offset is not None:
        params["offset"] = offset
    url = api_url("getUpdates") + "?" + parse.urlencode(params)
    req = request.Request(url, method="GET")
    with request.urlopen(req, timeout=timeout_sec + 8) as resp:
        raw = resp.read().decode("utf-8", "replace")
        payload = json.loads(raw)
        if payload.get("ok") is not True:
            return []
        result = payload.get("result", [])
        return result if isinstance(result, list) else []


def discover_chat_ids() -> int:
    if is_placeholder(BOT_TOKEN) or not BOT_TOKEN:
        print("[tg-crash-bot] set TG_BOT_TOKEN first")
        return 1
    try:
        updates = get_updates(None, 1)
    except Exception as exc:
        print(f"[tg-crash-bot] getUpdates failed: {exc}")
        return 1

    seen = set()
    for item in updates:
        for key in ("message", "edited_message", "channel_post"):
            msg = item.get(key) or {}
            chat = msg.get("chat") or {}
            chat_id = chat.get("id")
            title = chat.get("title") or chat.get("username") or chat.get("first_name") or "unknown"
            if chat_id is None:
                continue
            row = f"{chat_id}\t{title}"
            if row not in seen:
                seen.add(row)
                print(row)

    if not seen:
        print("[tg-crash-bot] no chats found in getUpdates yet")
        print("[tg-crash-bot] send any message to the bot first, then retry")
    return 0


def update_counter(bucket: Dict[str, int], key: str, delta: int = 1):
    bucket[key] = safe_int(bucket.get(key, 0), 0) + delta


def record_stats_ping(payload: dict):
    if not isinstance(payload, dict):
        return

    event = str(payload.get("event", "heartbeat")).strip().lower()
    raw_location = payload.get("location", "")
    location = normalize_location(raw_location)
    timestamp = safe_int(payload.get("timestamp", now()), now())

    user = payload.get("user") or {}
    name = str(user.get("name", "")).strip()
    uuid_raw = str(user.get("uuid", "")).strip().lower()
    if not uuid_raw:
        if not name:
            return
        uuid_raw = "name:" + name.lower()

    with stats_lock:
        users = stats_state["users"]
        launch_count = safe_int(stats_state.get("launchCount", 0), 0)
        existing_entry = users.get(uuid_raw)
        previous_name = ""
        previous_location = "unknown"
        if isinstance(existing_entry, dict):
            previous_name = safe_trim(existing_entry.get("name", ""))
            previous_location = normalize_location(existing_entry.get("location", "unknown"))

        if not name:
            name = previous_name or uuid_raw

        should_update_location = bool(safe_trim(raw_location))
        if not is_server_location(location) and is_server_location(previous_location):
            should_update_location = False
        effective_location = location if should_update_location else previous_location

        user_entry = existing_entry or {
            "name": name,
            "lastSeen": timestamp,
            "location": effective_location,
            "launches": 0,
            "locationCounts": {}
        }

        if name:
            user_entry["name"] = name
        user_entry["lastSeen"] = timestamp
        user_entry["location"] = effective_location
        if not isinstance(user_entry.get("locationCounts"), dict):
            user_entry["locationCounts"] = {}

        if is_server_location(effective_location):
            update_counter(user_entry["locationCounts"], effective_location)
            update_counter(stats_state["heartbeatByLocation"], effective_location)

        if event == "launch":
            launch_count += 1
            stats_state["launchCount"] = launch_count
            if is_server_location(effective_location):
                update_counter(stats_state["launchByLocation"], effective_location)
            user_entry["launches"] = safe_int(user_entry.get("launches", 0), 0) + 1

        users[uuid_raw] = user_entry


def build_stats_snapshot() -> dict:
    current = now()
    with stats_lock:
        users = dict(stats_state.get("users", {}))
        launch_count = safe_int(stats_state.get("launchCount", 0), 0)
        launch_by_location = dict(stats_state.get("launchByLocation", {}))
        heartbeat_by_location = dict(stats_state.get("heartbeatByLocation", {}))

    online_users = []
    online_by_location: Dict[str, int] = {}
    unique_by_location: Dict[str, int] = {}

    for user_id, data in users.items():
        if not isinstance(data, dict):
            continue
        location = normalize_location(data.get("location", "unknown"))
        last_seen = safe_int(data.get("lastSeen", 0), 0)
        display_name = safe_trim(data.get("name", "")) or str(user_id)
        if current - last_seen <= STATS_ONLINE_TTL_SEC:
            online_users.append({
                "uuid": user_id,
                "name": display_name,
                "location": location,
                "lastSeen": last_seen
            })
            online_by_location[location] = online_by_location.get(location, 0) + 1

        location_counts = data.get("locationCounts", {})
        if isinstance(location_counts, dict):
            for loc in location_counts.keys():
                normalized = normalize_location(loc)
                unique_by_location[normalized] = unique_by_location.get(normalized, 0) + 1

    top_heartbeat = sorted(
        [(loc, safe_int(cnt, 0)) for loc, cnt in heartbeat_by_location.items()],
        key=lambda row: row[1],
        reverse=True
    )
    top_launches = sorted(
        [(loc, safe_int(cnt, 0)) for loc, cnt in launch_by_location.items()],
        key=lambda row: row[1],
        reverse=True
    )
    server_heartbeat = [(loc, cnt) for loc, cnt in top_heartbeat if is_server_location(loc)]
    server_launches = [(loc, cnt) for loc, cnt in top_launches if is_server_location(loc)]
    online_by_server_location = {
        loc: cnt for loc, cnt in online_by_location.items() if is_server_location(loc)
    }
    online_server_users = [item for item in online_users if is_server_location(item.get("location", ""))]
    total_server_heartbeat = sum(cnt for _, cnt in server_heartbeat)
    total_server_launches = sum(cnt for _, cnt in server_launches)

    return {
        "launchCount": launch_count,
        "onlineUsers": online_users,
        "onlineByLocation": online_by_location,
        "topHeartbeat": top_heartbeat,
        "topLaunches": top_launches,
        "topServerHeartbeat": server_heartbeat,
        "topServerLaunches": server_launches,
        "onlineByServerLocation": online_by_server_location,
        "onlineServerUsers": online_server_users,
        "totalServerHeartbeat": total_server_heartbeat,
        "totalServerLaunches": total_server_launches,
        "uniqueByLocation": unique_by_location,
        "uniqueUsersTotal": len(users)
    }


def format_stats(snapshot: dict) -> str:
    lines = [
        f"Запусков всего: {snapshot['launchCount']}",
        f"Онлайн сейчас: {len(snapshot['onlineUsers'])}",
        f"Уникальных юзеров: {snapshot['uniqueUsersTotal']}",
    ]

    online_top = sorted(snapshot["onlineByServerLocation"].items(), key=lambda row: row[1], reverse=True)[:3]
    if online_top:
        lines.append("")
        lines.append("Сейчас играют (по адресу):")
        for loc, cnt in online_top:
            lines.append(f"- {loc}: {cnt}")

    usual_top = snapshot["topServerHeartbeat"][:3]
    if usual_top:
        lines.append("")
        lines.append("Обычно играют (по адресу):")
        total = safe_int(snapshot.get("totalServerHeartbeat", 0), 0)
        for loc, cnt in usual_top:
            lines.append(f"- {loc}: {percentage_text(cnt, total)} ({cnt} пингов)")

    lines.append("")
    lines.append("Команды: /stats /online /where /launches /help")
    return "\n".join(lines)


def format_online(snapshot: dict) -> str:
    users = snapshot["onlineServerUsers"]
    if not users:
        return "Онлайн по адресу сейчас: 0"

    lines = [f"Онлайн по адресу сейчас: {len(users)}"]
    by_loc = sorted(snapshot["onlineByServerLocation"].items(), key=lambda row: row[1], reverse=True)
    for loc, cnt in by_loc:
        lines.append(f"- {loc}: {cnt}")

    lines.append("")
    lines.append("Игроки:")
    for user in users[:20]:
        lines.append(f"- {user['name']} ({user['location']})")

    return "\n".join(lines)


def format_where(snapshot: dict) -> str:
    top = snapshot["topServerHeartbeat"]
    if not top:
        return "Пока нет данных по адресам серверов."

    total = safe_int(snapshot.get("totalServerHeartbeat", 0), 0)
    lines = ["Где обычно играют (по адресу):"]
    for idx, (loc, cnt) in enumerate(top[:10], start=1):
        unique_cnt = snapshot["uniqueByLocation"].get(loc, 0)
        lines.append(f"{idx}. {loc} - {percentage_text(cnt, total)} ({cnt} пингов, {unique_cnt} юзеров)")
    return "\n".join(lines)


def format_launches(snapshot: dict) -> str:
    lines = [f"Количество запусков: {snapshot['launchCount']}"]
    top = snapshot["topServerLaunches"]
    if top:
        total = safe_int(snapshot.get("totalServerLaunches", 0), 0)
        lines.append("")
        lines.append("Запуски по адресам:")
        for idx, (loc, cnt) in enumerate(top[:10], start=1):
            lines.append(f"{idx}. {loc} - {percentage_text(cnt, total)} ({cnt})")
    return "\n".join(lines)


def normalize_command(text: str) -> str:
    token = (text or "").strip().split(" ", 1)[0]
    if "@" in token:
        token = token.split("@", 1)[0]
    return token.lower()


def is_chat_allowed(chat_id: str) -> bool:
    if not ALLOWED_CHAT_ID:
        return True
    return str(chat_id).strip() == ALLOWED_CHAT_ID


def command_reply(text: str) -> Optional[str]:
    cmd = normalize_command(text)
    snapshot = build_stats_snapshot()
    parts = (text or "").strip().split(" ", 1)
    arg_text = parts[1].strip() if len(parts) > 1 else ""

    if cmd == "/stats":
        return format_stats(snapshot)
    if cmd == "/online":
        return format_online(snapshot)
    if cmd == "/where":
        return format_where(snapshot)
    if cmd == "/launches":
        return format_launches(snapshot)
    if cmd in {"/disable_build", "/disablebuild", "/build_off"}:
        set_build_disabled(True, arg_text)
        return format_build_status()
    if cmd in {"/enable_build", "/enablebuild", "/build_on"}:
        set_build_disabled(False, "")
        return format_build_status()
    if cmd in {"/build_status", "/buildstatus"}:
        return format_build_status()
    if cmd == "/help":
        return "Команды:\n/stats\n/online\n/where\n/launches\n/build_status\n/disable_build [причина]\n/enable_build"
    return None
def process_updates(offset: Optional[int]) -> int:
    updates = get_updates(offset, BOT_POLL_TIMEOUT_SEC)
    new_offset = offset if offset is not None else 0

    for update in updates:
        update_id = safe_int(update.get("update_id"), 0)
        new_offset = max(new_offset, update_id + 1)

        msg = update.get("message") or update.get("edited_message") or update.get("channel_post") or {}
        chat = msg.get("chat") or {}
        chat_id = str(chat.get("id", "")).strip()
        text = str(msg.get("text", "")).strip()
        if not chat_id or not text.startswith("/"):
            continue
        if not is_chat_allowed(chat_id):
            continue

        reply = command_reply(text)
        if reply:
            ok, reason = send_message(chat_id, reply)
            if not ok:
                print(f"[tg-crash-bot] sendMessage failed: {reason}")

    return new_offset


def scan_and_send_crashes(sent: Set[str]) -> bool:
    changed = False
    for report in iter_crash_reports(CRASH_DIR):
        try:
            fp = fingerprint(report)
        except Exception as exc:
            print(f"[tg-crash-bot] fingerprint failed for {report.name}: {exc}")
            continue
        if fp in sent:
            continue
        if not is_linkenvisuals_crash(report):
            sent.add(fp)
            changed = True
            continue
        ok, reason = send_document(report, f"Crash report: {report.name}")
        if ok:
            sent.add(fp)
            changed = True
            print(f"[tg-crash-bot] sent: {report.name}")
            break
        else:
            print(f"[tg-crash-bot] send failed for {report.name}: {reason}")
            break
    return changed


class StatsRequestHandler(BaseHTTPRequestHandler):
    server_version = "LVStatsBot/1.0"

    def _json_response(self, status_code: int, payload: dict):
        raw = json.dumps(payload, ensure_ascii=False).encode("utf-8")
        self.send_response(status_code)
        self.send_header("Content-Type", "application/json")
        self.send_header("Content-Length", str(len(raw)))
        self.end_headers()
        self.wfile.write(raw)

    def _read_json(self):
        length = safe_int(self.headers.get("Content-Length", "0"), 0)
        if length <= 0:
            return None
        data = self.rfile.read(length)
        try:
            return json.loads(data.decode("utf-8"))
        except Exception:
            return None

    def do_GET(self):
        if self.path == "/health":
            self._json_response(200, {"ok": True})
            return
        if self.path == "/stats":
            self._json_response(200, {"ok": True, "stats": build_stats_snapshot()})
            return
        if self.path.startswith("/build/status"):
            self._json_response(200, {
                "ok": True,
                "disabled": bool(build_control_state.get("disabled", False)),
                "reason": safe_trim(build_control_state.get("reason", "")),
                "updatedAt": safe_int(build_control_state.get("updatedAt", 0), 0),
            })
            return
        self._json_response(404, {"ok": False, "error": "not_found"})

    def do_POST(self):
        if self.path != "/stats/ping":
            self._json_response(404, {"ok": False, "error": "not_found"})
            return
        payload = self._read_json()
        if not isinstance(payload, dict):
            self._json_response(400, {"ok": False, "error": "bad_json"})
            return
        record_stats_ping(payload)
        save_stats_state(STATS_STATE_FILE)
        self._json_response(200, {"ok": True})

    def log_message(self, fmt, *args):
        return


def start_stats_server() -> ThreadingHTTPServer:
    server = ThreadingHTTPServer((STATS_BIND_HOST, STATS_BIND_PORT), StatsRequestHandler)
    thread = threading.Thread(target=server.serve_forever, daemon=True, name="tg-stats-http")
    thread.start()
    print(f"[tg-crash-bot] stats server listening on {STATS_BIND_HOST}:{STATS_BIND_PORT}")
    return server


def run_once() -> int:
    if is_placeholder(BOT_TOKEN) or is_placeholder(CHAT_ID):
        print("[tg-crash-bot] set CODE_BOT_TOKEN/CODE_CHAT_ID in script or use env vars")
        return 1
    if not BOT_TOKEN or not CHAT_ID:
        print("[tg-crash-bot] missing TG_BOT_TOKEN or TG_CHAT_ID")
        return 1

    sent = load_crash_state(CRASH_STATE_FILE)
    if not has_crash_baseline(CRASH_STATE_FILE):
        baseline_existing_crashes(sent)
        save_crash_state(CRASH_STATE_FILE, sent)
    elif scan_and_send_crashes(sent):
        save_crash_state(CRASH_STATE_FILE, sent)
    return 0


def run_loop() -> int:
    if is_placeholder(BOT_TOKEN) or is_placeholder(CHAT_ID):
        print("[tg-crash-bot] set CODE_BOT_TOKEN/CODE_CHAT_ID in script or use env vars")
        return 1
    if not BOT_TOKEN or not CHAT_ID:
        print("[tg-crash-bot] missing TG_BOT_TOKEN or TG_CHAT_ID")
        return 1

    load_stats_state(STATS_STATE_FILE)
    load_build_control_state(CONTROL_STATE_FILE)
    sent = load_crash_state(CRASH_STATE_FILE)
    if not has_crash_baseline(CRASH_STATE_FILE):
        baseline_existing_crashes(sent)
        save_crash_state(CRASH_STATE_FILE, sent)
    offset: Optional[int] = None
    last_crash_scan = 0.0

    server = start_stats_server()
    print(f"[tg-crash-bot] started. crash_dir={CRASH_DIR} interval={CRASH_POLL_INTERVAL_SEC}s")

    try:
        while True:
            now_ts = time.time()
            if now_ts - last_crash_scan >= CRASH_POLL_INTERVAL_SEC:
                if scan_and_send_crashes(sent):
                    save_crash_state(CRASH_STATE_FILE, sent)
                last_crash_scan = now_ts

            try:
                offset = process_updates(offset)
            except Exception as exc:
                print(f"[tg-crash-bot] update polling error: {exc}")
                time.sleep(2)
    finally:
        save_crash_state(CRASH_STATE_FILE, sent)
        save_stats_state(STATS_STATE_FILE)
        save_build_control_state(CONTROL_STATE_FILE)
        server.shutdown()
        server.server_close()


def main() -> int:
    if len(sys.argv) > 1 and sys.argv[1] == "discover-chat-id":
        return discover_chat_ids()
    if len(sys.argv) > 1 and sys.argv[1] == "once":
        return run_once()
    return run_loop()


if __name__ == "__main__":
    raise SystemExit(main())
