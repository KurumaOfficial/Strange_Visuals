import json
import os
import random
import threading
import time
import uuid
from http.server import BaseHTTPRequestHandler, ThreadingHTTPServer

HOST = os.getenv("SYNC_HOST", "0.0.0.0")
PORT = int(os.getenv("SYNC_PORT", "8080"))
API_KEY = os.getenv("SYNC_API_KEY", "").strip()
TTL_SECONDS = int(os.getenv("SYNC_TTL_SECONDS", "60"))
MARKER_TTL_SECONDS = int(os.getenv("SYNC_MARKER_TTL_SECONDS", "60"))
MARKER_LIMIT = int(os.getenv("SYNC_MARKER_LIMIT", "2"))
CODE_LENGTH = int(os.getenv("SYNC_INVITE_LENGTH", "6"))
CODE_ALPHABET = os.getenv("SYNC_INVITE_ALPHABET", "ABCDEFGHJKLMNPQRSTUVWXYZ23456789").strip()

_lock = threading.Lock()
_state = {}
_codes = set()
_rand = random.SystemRandom()


def _now() -> float:
    return time.time()


def _ensure_server(server: str):
    return _state.setdefault(server, {"users": {}, "parties": {}, "user_party": {}})


def _normalize_code(code: str) -> str:
    return str(code or "").strip().upper()


def _generate_code() -> str:
    alphabet = CODE_ALPHABET or "ABCDEFGHJKLMNPQRSTUVWXYZ23456789"
    length = max(4, min(12, CODE_LENGTH))
    for _ in range(40):
        code = "".join(_rand.choice(alphabet) for _ in range(length))
        if code not in _codes:
            _codes.add(code)
            return code
    fallback = uuid.uuid4().hex[:length].upper()
    _codes.add(fallback)
    return fallback


def _cleanup_expired():
    cutoff = _now() - TTL_SECONDS
    marker_cutoff = _now() - MARKER_TTL_SECONDS
    servers_to_delete = []
    for server, data in list(_state.items()):
        users = data.get("users", {})
        parties = data.get("parties", {})
        user_party = data.get("user_party", {})

        expired_users = [uuid_ for uuid_, item in users.items() if item["last_seen"] < cutoff]
        for uuid_ in expired_users:
            users.pop(uuid_, None)
            _detach_user(data, uuid_)

        for code in list(parties.keys()):
            party = parties.get(code)
            if party is None:
                continue
            members = party.get("members", {})
            expired_members = [uuid_ for uuid_, item in members.items() if item["last_seen"] < cutoff]
            for uuid_ in expired_members:
                members.pop(uuid_, None)
                user_party.pop(uuid_, None)

            markers = party.get("markers", [])
            if markers:
                party["markers"] = [m for m in markers if m.get("created_at", 0) >= marker_cutoff]

            if not members:
                parties.pop(code, None)
                _codes.discard(code)

        if not users and not parties:
            servers_to_delete.append(server)

    for server in servers_to_delete:
        _state.pop(server, None)


def _get_users(data):
    users = data.get("users", {})
    return [{"uuid": uuid_, "name": item["name"]} for uuid_, item in users.items()]


def _get_all_users():
    merged = {}
    for data in _state.values():
        for uuid_, item in data.get("users", {}).items():
            current = merged.get(uuid_)
            if current is None or item.get("last_seen", 0) > current.get("last_seen", 0):
                merged[uuid_] = item
    return [{"uuid": uuid_, "name": item["name"]} for uuid_, item in merged.items()]


def _upsert_user(data, uuid_: str, name: str):
    users = data.setdefault("users", {})
    users[uuid_] = {"name": name, "last_seen": _now()}

    code = data.get("user_party", {}).get(uuid_)
    if code:
        party = data.get("parties", {}).get(code)
        if party and uuid_ in party.get("members", {}):
            party["members"][uuid_]["last_seen"] = _now()
            party["members"][uuid_]["name"] = name


def _detach_user(data, uuid_: str):
    user_party = data.get("user_party", {})
    code = user_party.pop(uuid_, None)
    if not code:
        return
    party = data.get("parties", {}).get(code)
    if party:
        party.get("members", {}).pop(uuid_, None)
        if not party.get("members"):
            data.get("parties", {}).pop(code, None)
            _codes.discard(code)


def _party_payload(code: str, party: dict):
    members = [
        {"uuid": uuid_, "name": item["name"]}
        for uuid_, item in party.get("members", {}).items()
    ]
    markers = []
    for marker in party.get("markers", []):
        markers.append({
            "id": marker.get("id"),
            "x": marker.get("x"),
            "y": marker.get("y"),
            "z": marker.get("z"),
            "dim": marker.get("dim"),
            "owner": marker.get("owner"),
            "owner_uuid": marker.get("owner_uuid"),
        })
    return {
        "code": code,
        "members": members,
        "markers": markers,
        "marker_ttl": MARKER_TTL_SECONDS,
    }


def _sync_payload(server: str, data: dict, uuid_: str):
    payload = {"server": server, "users": _get_all_users(), "ttl": TTL_SECONDS}
    code = data.get("user_party", {}).get(uuid_)
    if code:
        party = data.get("parties", {}).get(code)
        if party:
            payload["party"] = _party_payload(code, party)
    return payload


def _create_party(data: dict, uuid_: str, name: str):
    _detach_user(data, uuid_)
    code = _generate_code()
    data.setdefault("parties", {})[code] = {
        "members": {uuid_: {"name": name, "last_seen": _now()}},
        "markers": [],
        "created_at": _now(),
    }
    data.setdefault("user_party", {})[uuid_] = code
    return code, data["parties"][code]


def _join_party(data: dict, code: str, uuid_: str, name: str):
    party = data.get("parties", {}).get(code)
    if party is None:
        return None
    _detach_user(data, uuid_)
    party.setdefault("members", {})[uuid_] = {"name": name, "last_seen": _now()}
    data.setdefault("user_party", {})[uuid_] = code
    return party


def _add_marker(party: dict, marker: dict):
    markers = party.setdefault("markers", [])
    markers.append(marker)
    if len(markers) > MARKER_LIMIT > 0:
        party["markers"] = markers[-MARKER_LIMIT:]


class SyncHandler(BaseHTTPRequestHandler):
    server_version = "LinkenVisualsSync/1.1"

    def _send_json(self, status_code: int, payload: dict):
        data = json.dumps(payload, ensure_ascii=True).encode("utf-8")
        self.send_response(status_code)
        self.send_header("Content-Type", "application/json")
        self.send_header("Content-Length", str(len(data)))
        self.end_headers()
        self.wfile.write(data)

    def _read_json(self):
        length = int(self.headers.get("Content-Length", "0"))
        if length <= 0:
            return None
        data = self.rfile.read(length)
        try:
            return json.loads(data.decode("utf-8"))
        except json.JSONDecodeError:
            return None

    def _check_auth(self, payload: dict) -> bool:
        if not API_KEY:
            return True
        token = self.headers.get("X-Api-Key", "").strip()
        if not token and isinstance(payload, dict):
            token = str(payload.get("token", "")).strip()
        return token == API_KEY

    def do_GET(self):
        if self.path == "/health":
            self._send_json(200, {"ok": True})
            return
        self._send_json(404, {"error": "not_found"})

    def do_POST(self):
        if self.path not in {"/sync", "/party/create", "/party/join", "/party/mark"}:
            self._send_json(404, {"error": "not_found"})
            return

        payload = self._read_json()
        if not isinstance(payload, dict):
            self._send_json(400, {"error": "bad_json"})
            return

        if not self._check_auth(payload):
            self._send_json(403, {"error": "forbidden"})
            return

        server = str(payload.get("server", "")).strip().lower()
        user = payload.get("user") or {}
        uuid_ = str(user.get("uuid", "")).strip().lower()
        name = str(user.get("name", "")).strip()

        if not server or not uuid_ or not name:
            self._send_json(400, {"error": "missing_fields"})
            return

        with _lock:
            data = _ensure_server(server)
            _upsert_user(data, uuid_, name)

            if self.path == "/sync":
                _cleanup_expired()
                self._send_json(200, _sync_payload(server, data, uuid_))
                return

            if self.path == "/party/create":
                code, party = _create_party(data, uuid_, name)
                _cleanup_expired()
                self._send_json(200, {"server": server, "party": _party_payload(code, party)})
                return

            if self.path == "/party/join":
                code = _normalize_code(payload.get("code"))
                if not code:
                    self._send_json(400, {"error": "missing_code"})
                    return
                party = _join_party(data, code, uuid_, name)
                if party is None:
                    self._send_json(404, {"error": "party_not_found"})
                    return
                _cleanup_expired()
                self._send_json(200, {"server": server, "party": _party_payload(code, party)})
                return

            if self.path == "/party/mark":
                code = _normalize_code(payload.get("code"))
                if not code:
                    self._send_json(400, {"error": "missing_code"})
                    return
                party = data.get("parties", {}).get(code)
                if party is None:
                    self._send_json(404, {"error": "party_not_found"})
                    return
                if uuid_ not in party.get("members", {}):
                    self._send_json(403, {"error": "not_in_party"})
                    return

                marker = payload.get("marker") or {}
                try:
                    x = float(marker.get("x"))
                    y = float(marker.get("y"))
                    z = float(marker.get("z"))
                except (TypeError, ValueError):
                    self._send_json(400, {"error": "bad_marker"})
                    return

                dim = str(marker.get("dim", "")).strip()
                marker_entry = {
                    "id": uuid.uuid4().hex[:8],
                    "x": x,
                    "y": y,
                    "z": z,
                    "dim": dim,
                    "owner": name,
                    "owner_uuid": uuid_,
                    "created_at": _now(),
                }
                _add_marker(party, marker_entry)
                _cleanup_expired()
                self._send_json(200, {"server": server, "party": _party_payload(code, party)})
                return

        self._send_json(500, {"error": "server_error"})

    def log_message(self, format, *args):
        return


def run():
    httpd = ThreadingHTTPServer((HOST, PORT), SyncHandler)
    print(f"[sync] listening on {HOST}:{PORT}")
    httpd.serve_forever()


if __name__ == "__main__":
    run()
