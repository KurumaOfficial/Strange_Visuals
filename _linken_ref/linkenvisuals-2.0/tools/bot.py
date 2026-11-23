import json
import os
import sqlite3
import threading
import time
import urllib.error
import urllib.parse
import urllib.request
from http.server import BaseHTTPRequestHandler, ThreadingHTTPServer


START_TEXT = (
    "Вас приветствует Linken Visuals, для того чтобы получить бесплатную "
    "версию Linken Visuals 1.21.4, вам необходимо подписаться на телеграм "
    "каналы наших партнёров, после подписки нажмите проверить"
)

DEFAULT_CHANNELS = [
    {
        "title": "Linken Visuals",
        "url": "https://t.me/LinkenVisuals",
        "chat_id": "@LinkenVisuals",
    }
]

# Каналы, на которые больше не требуется подписка (фильтруются из CHANNELS_JSON).
REMOVED_CHANNELS = {"artygrief", "l1rozelife"}

SUBSCRIBED_STATUSES = {"creator", "administrator", "member"}
DB_PATH = "bot.db"
STATS_PATH = "stats.json"
ADMINS_PATH = "admins.json"
USERS_PATH = "users.json"
BUILD_CONTROL_STATE_FILE = os.getenv("BUILD_CONTROL_STATE_FILE", "build-control.json")
BUILD_CONTROL_HOST = os.getenv("BUILD_CONTROL_HOST", "0.0.0.0")
BUILD_CONTROL_PORT = int(os.getenv("BUILD_CONTROL_PORT", "8091"))
BUILD_CONTROL_BUILDS = [
    build.strip() for build in os.getenv("BUILD_CONTROL_BUILDS", "1.0").split(",") if build.strip()
]
if not BUILD_CONTROL_BUILDS:
    BUILD_CONTROL_BUILDS = ["1.0"]
TEMP_UNAVAILABLE_TEXT = (
    'Временно недоступно, ожидайте новостей в нашем '
    '<a href="https://t.me/LinkenVisuals">ТГК</a>'
)


class TelegramAPIError(Exception):
    pass


def load_dotenv(path=".env"):
    if not os.path.exists(path):
        return

    with open(path, "r", encoding="utf-8") as file:
        for raw_line in file:
            line = raw_line.strip()
            if not line or line.startswith("#") or "=" not in line:
                continue

            key, value = line.split("=", 1)
            os.environ.setdefault(key.strip(), value.strip().strip('"').strip("'"))


def load_json(path, fallback):
    if not os.path.exists(path):
        return fallback
    try:
        with open(path, "r", encoding="utf-8") as file:
            return json.load(file)
    except Exception:
        return fallback


def write_json(path, payload):
    directory = os.path.dirname(path)
    if directory:
        os.makedirs(directory, exist_ok=True)
    with open(path, "w", encoding="utf-8") as file:
        json.dump(payload, file, ensure_ascii=False)


def load_build_control_state():
    data = load_json(BUILD_CONTROL_STATE_FILE, {})
    if not isinstance(data, dict):
        data = {}
    builds = data.get("builds", {})
    if not isinstance(builds, dict):
        builds = {}
    normalized_builds = {}
    for build, build_state in builds.items():
        if not isinstance(build_state, dict):
            continue
        normalized_builds[str(build)] = {
            "disabled": bool(build_state.get("disabled", False)),
            "reason": str(build_state.get("reason", "") or "").strip(),
            "updatedAt": int(build_state.get("updatedAt", 0) or 0),
        }
    return {
        "disabled": bool(data.get("disabled", False)),
        "reason": str(data.get("reason", "") or "").strip(),
        "updatedAt": int(data.get("updatedAt", 0) or 0),
        "builds": normalized_builds,
    }


def save_build_control_state(state):
    builds = state.get("builds", {})
    if not isinstance(builds, dict):
        builds = {}
    write_json(BUILD_CONTROL_STATE_FILE, {
        "disabled": bool(state.get("disabled", False)),
        "reason": str(state.get("reason", "") or "").strip(),
        "updatedAt": int(state.get("updatedAt", 0) or 0),
        "builds": builds,
    })


def normalize_build_id(build):
    build = str(build or "").strip()
    return build or BUILD_CONTROL_BUILDS[0]


def get_build_state(build=None):
    state = load_build_control_state()
    build = normalize_build_id(build)
    build_state = state.get("builds", {}).get(build)
    if build_state is None:
        return {
            "build": build,
            "disabled": bool(state.get("disabled", False)),
            "reason": str(state.get("reason", "") or "").strip(),
            "updatedAt": int(state.get("updatedAt", 0) or 0),
        }
    return {
        "build": build,
        "disabled": bool(build_state.get("disabled", False)),
        "reason": str(build_state.get("reason", "") or "").strip(),
        "updatedAt": int(build_state.get("updatedAt", 0) or 0),
    }


def set_build_disabled(disabled, reason="", build=None):
    state = load_build_control_state()
    build = normalize_build_id(build)
    builds = state.setdefault("builds", {})
    builds[build] = {
        "disabled": bool(disabled),
        "reason": str(reason or "").strip(),
        "updatedAt": int(time.time()),
    }
    save_build_control_state(state)
    return get_build_state(build)


def format_build_status(build=None):
    state = get_build_state(build)
    if state["disabled"]:
        suffix = f"\nReason: {state['reason']}" if state["reason"] else ""
        return f"BuildControl {state['build']}: disabled" + suffix
    return f"BuildControl {state['build']}: enabled"


def build_control_keyboard():
    rows = []
    for build in BUILD_CONTROL_BUILDS:
        state = get_build_state(build)
        action = "Enable" if state["disabled"] else "Disable"
        icon = "🔴" if state["disabled"] else "🟢"
        rows.append([{
            "text": f"{icon} {build} · {action}",
            "callback_data": f"build:toggle:{build}",
        }])
    rows.append([{"text": "Refresh", "callback_data": "build:menu"}])
    return {"inline_keyboard": rows}


def format_build_menu_text():
    lines = ["Build control:"]
    for build in BUILD_CONTROL_BUILDS:
        state = get_build_state(build)
        status = "disabled" if state["disabled"] else "enabled"
        reason = f" ({state['reason']})" if state["reason"] else ""
        lines.append(f"- {build}: {status}{reason}")
    return "\n".join(lines)


def db_connect():
    connection = sqlite3.connect(DB_PATH)
    connection.row_factory = sqlite3.Row
    return connection


def init_db():
    with db_connect() as db:
        db.execute("PRAGMA journal_mode=WAL")
        db.execute(
            """
            CREATE TABLE IF NOT EXISTS users (
                user_id INTEGER PRIMARY KEY,
                username TEXT,
                first_name TEXT,
                first_seen INTEGER NOT NULL,
                last_seen INTEGER NOT NULL
            )
            """
        )
        db.execute(
            """
            CREATE TABLE IF NOT EXISTS admins (
                user_id INTEGER PRIMARY KEY,
                added_at INTEGER NOT NULL
            )
            """
        )
        db.execute(
            """
            CREATE TABLE IF NOT EXISTS allowed_users (
                user_id INTEGER PRIMARY KEY,
                added_at INTEGER NOT NULL
            )
            """
        )
        db.execute(
            """
            CREATE TABLE IF NOT EXISTS link_received (
                user_id INTEGER PRIMARY KEY,
                received_at INTEGER NOT NULL
            )
            """
        )
        db.execute("CREATE INDEX IF NOT EXISTS idx_users_username ON users(username)")


def load_env_admin_ids():
    admin_ids = set()
    raw_ids = ",".join(value for value in (os.getenv("ADMIN_IDS", ""), os.getenv("LV_ADMIN_IDS", "")) if value)
    for raw_admin_id in raw_ids.split(","):
        raw_admin_id = raw_admin_id.strip()
        if raw_admin_id:
            admin_ids.add(int(raw_admin_id))
    return admin_ids


def add_admin_id(user_id):
    with db_connect() as db:
        db.execute(
            "INSERT OR IGNORE INTO admins (user_id, added_at) VALUES (?, ?)",
            (int(user_id), int(time.time())),
        )


def remove_admin_id(user_id):
    with db_connect() as db:
        db.execute("DELETE FROM admins WHERE user_id = ?", (int(user_id),))


def add_allowed_user_id(user_id):
    with db_connect() as db:
        db.execute(
            "INSERT OR IGNORE INTO allowed_users (user_id, added_at) VALUES (?, ?)",
            (int(user_id), int(time.time())),
        )


def remove_allowed_user_id(user_id):
    with db_connect() as db:
        db.execute("DELETE FROM allowed_users WHERE user_id = ?", (int(user_id),))


def is_admin(user_id):
    with db_connect() as db:
        row = db.execute("SELECT 1 FROM admins WHERE user_id = ?", (int(user_id),)).fetchone()
    return row is not None


def is_allowed_user(user_id):
    with db_connect() as db:
        row = db.execute("SELECT 1 FROM allowed_users WHERE user_id = ?", (int(user_id),)).fetchone()
    return row is not None


def user_has_access(user_id):
    return is_admin(user_id) or is_allowed_user(user_id)


def admin_count():
    with db_connect() as db:
        row = db.execute("SELECT COUNT(*) AS count FROM admins").fetchone()
    return row["count"]


def remember_user(user):
    now = int(time.time())
    with db_connect() as db:
        db.execute(
            """
            INSERT INTO users (user_id, username, first_name, first_seen, last_seen)
            VALUES (?, ?, ?, ?, ?)
            ON CONFLICT(user_id) DO UPDATE SET
                username = excluded.username,
                first_name = excluded.first_name,
                last_seen = excluded.last_seen
            """,
            (
                int(user["id"]),
                user.get("username"),
                user.get("first_name"),
                now,
                now,
            ),
        )


def remember_link_received(user):
    with db_connect() as db:
        db.execute(
            "INSERT OR IGNORE INTO link_received (user_id, received_at) VALUES (?, ?)",
            (int(user["id"]), int(time.time())),
        )


def resolve_user_identifier(identifier):
    if not identifier:
        return None

    identifier = identifier.strip()
    if identifier.isdigit():
        return int(identifier)

    username = identifier.lstrip("@").lower()
    if not username:
        return None

    with db_connect() as db:
        row = db.execute(
            "SELECT user_id FROM users WHERE lower(username) = ?",
            (username,),
        ).fetchone()

    return int(row["user_id"]) if row else None


def get_user_label(user_id):
    with db_connect() as db:
        row = db.execute(
            "SELECT username, first_name FROM users WHERE user_id = ?",
            (int(user_id),),
        ).fetchone()

    if not row:
        return str(user_id)
    if row["username"]:
        return f"{user_id} (@{row['username']})"
    if row["first_name"]:
        return f"{user_id} ({row['first_name']})"
    return str(user_id)


def get_allowed_user_labels():
    with db_connect() as db:
        rows = db.execute("SELECT user_id FROM allowed_users ORDER BY user_id").fetchall()
    return [get_user_label(row["user_id"]) for row in rows]


def build_stats_text():
    with db_connect() as db:
        users_count = db.execute("SELECT COUNT(*) AS count FROM users").fetchone()["count"]
        link_count = db.execute("SELECT COUNT(*) AS count FROM link_received").fetchone()["count"]
    return (
        "Статистика бота:\n"
        f"Пользователей: {users_count}\n"
        f"Получили ссылку: {link_count}"
    )


def migrate_json_files():
    if os.path.exists(STATS_PATH):
        with open(STATS_PATH, "r", encoding="utf-8") as file:
            stats = json.load(file)

        for raw_user_id, user_data in stats.get("users", {}).items():
            now = int(user_data.get("last_seen") or user_data.get("first_seen") or time.time())
            with db_connect() as db:
                db.execute(
                    """
                    INSERT INTO users (user_id, username, first_name, first_seen, last_seen)
                    VALUES (?, ?, ?, ?, ?)
                    ON CONFLICT(user_id) DO UPDATE SET
                        username = excluded.username,
                        first_name = excluded.first_name,
                        last_seen = max(users.last_seen, excluded.last_seen)
                    """,
                    (
                        int(raw_user_id),
                        user_data.get("username"),
                        user_data.get("first_name"),
                        int(user_data.get("first_seen") or now),
                        now,
                    ),
                )

        for raw_user_id, received_at in stats.get("link_received", {}).items():
            with db_connect() as db:
                db.execute(
                    "INSERT OR IGNORE INTO link_received (user_id, received_at) VALUES (?, ?)",
                    (int(raw_user_id), int(received_at or time.time())),
                )

    if os.path.exists(ADMINS_PATH):
        with open(ADMINS_PATH, "r", encoding="utf-8") as file:
            for admin_id in json.load(file):
                add_admin_id(admin_id)

    if os.path.exists(USERS_PATH):
        with open(USERS_PATH, "r", encoding="utf-8") as file:
            for user_id in json.load(file):
                add_allowed_user_id(user_id)

    for admin_id in load_env_admin_ids():
        add_admin_id(admin_id)


def load_channels():
    raw_channels = os.getenv("CHANNELS_JSON")
    if not raw_channels:
        return DEFAULT_CHANNELS

    channels = json.loads(raw_channels)
    for channel in channels:
        if not all(key in channel for key in ("title", "url", "chat_id")):
            raise ValueError("Each channel needs title, url, and chat_id fields.")
    return [channel for channel in channels if not is_removed_channel(channel)]


def is_removed_channel(channel):
    for value in (channel.get("title"), channel.get("url"), channel.get("chat_id")):
        token = (value or "").strip().lstrip("@").rsplit("/", 1)[-1].lower()
        if token in REMOVED_CHANNELS:
            return True
    return False


def api_request(method, payload=None):
    token = os.getenv("BOT_TOKEN")
    if not token:
        raise RuntimeError("BOT_TOKEN is not set. Add it to .env.")

    url = f"https://api.telegram.org/bot{token}/{method}"
    data = None
    headers = {}

    if payload is not None:
        data = json.dumps(payload).encode("utf-8")
        headers["Content-Type"] = "application/json"

    request = urllib.request.Request(url, data=data, headers=headers, method="POST")

    try:
        with urllib.request.urlopen(request, timeout=35) as response:
            result = json.loads(response.read().decode("utf-8"))
    except urllib.error.HTTPError as error:
        details = error.read().decode("utf-8", errors="replace")
        raise TelegramAPIError(details) from error
    except urllib.error.URLError as error:
        raise TelegramAPIError(str(error)) from error

    if not result.get("ok"):
        raise TelegramAPIError(result.get("description", "Telegram API error"))

    return result["result"]


def build_keyboard(channels):
    keyboard = [[{"text": channel["title"], "url": channel["url"]}] for channel in channels]
    keyboard.append([{"text": "Проверить", "callback_data": "check_subscriptions"}])
    return {"inline_keyboard": keyboard}


def send_message(chat_id, text, reply_markup=None, parse_mode=None):
    payload = {"chat_id": chat_id, "text": text}
    if reply_markup:
        payload["reply_markup"] = reply_markup
    if parse_mode:
        payload["parse_mode"] = parse_mode
    return api_request("sendMessage", payload)


def edit_message_text(chat_id, message_id, text, reply_markup=None):
    payload = {"chat_id": chat_id, "message_id": message_id, "text": text}
    if reply_markup:
        payload["reply_markup"] = reply_markup
    return api_request("editMessageText", payload)


def answer_callback_query(callback_query_id, text=None, show_alert=False):
    payload = {"callback_query_id": callback_query_id, "show_alert": show_alert}
    if text:
        payload["text"] = text
    return api_request("answerCallbackQuery", payload)


def get_updates(offset=None):
    payload = {"timeout": 30, "allowed_updates": ["message", "callback_query"]}
    if offset is not None:
        payload["offset"] = offset
    return api_request("getUpdates", payload)


def get_chat_member(chat_id, user_id):
    return api_request("getChatMember", {"chat_id": chat_id, "user_id": user_id})


def is_user_subscribed(channel, user_id):
    try:
        member = get_chat_member(channel["chat_id"], user_id)
    except TelegramAPIError:
        return False, "technical_error"

    status = member.get("status")
    if status in SUBSCRIBED_STATUSES:
        return True, None

    return False, channel["title"]


def parse_target_argument(message):
    text = message.get("text", "")
    parts = text.split(maxsplit=1)
    if len(parts) != 2:
        return None
    return parts[1].strip()


def parse_user_id_argument(message):
    target = parse_target_argument(message)
    if target and target.isdigit():
        return int(target)
    return None


def send_temp_unavailable(user_id):
    send_message(user_id, TEMP_UNAVAILABLE_TEXT, parse_mode="HTML")


def handle_start(message, channels):
    send_message(message["chat"]["id"], START_TEXT, build_keyboard(channels))


def handle_check(callback_query, channels):
    user_id = callback_query["from"]["id"]
    chat_id = callback_query["message"]["chat"]["id"]
    missing_channels = []

    for channel in channels:
        subscribed, problem = is_user_subscribed(channel, user_id)
        if subscribed:
            continue
        if problem == "technical_error":
            answer_callback_query(
                callback_query["id"],
                "Проверка временно недоступна. Попробуйте позже.",
                show_alert=True,
            )
            return
        missing_channels.append(problem)

    if missing_channels:
        answer_callback_query(
            callback_query["id"],
            "Вы подписались не на все каналы.",
            show_alert=True,
        )
        send_message(
            chat_id,
            "Подпишитесь на все каналы и нажмите «Проверить» ещё раз.",
            build_keyboard(channels),
        )
        return

    answer_callback_query(callback_query["id"], "Подписка подтверждена.")
    remember_link_received(callback_query["from"])
    download_link = os.getenv("DOWNLOAD_LINK", "").strip()
    if download_link:
        send_message(chat_id, f"Спасибо за подписку. Бесплатная версия Linken Visuals 1.21.4:\n{download_link}")
    else:
        send_message(chat_id, "Спасибо за подписку. Проверка пройдена.")


def handle_stats(message):
    if not is_admin(message["from"]["id"]):
        send_message(message["chat"]["id"], "У вас нет доступа к статистике.")
        return
    send_message(message["chat"]["id"], build_stats_text())


def handle_add_admin(message):
    chat_id = message["chat"]["id"]
    if not is_admin(message["from"]["id"]):
        send_message(chat_id, "У вас нет доступа к управлению админами.")
        return

    new_admin_id = parse_user_id_argument(message)
    if new_admin_id is None:
        send_message(chat_id, "Использование: /addadmin 123456789")
        return

    add_admin_id(new_admin_id)
    send_message(chat_id, f"Админ добавлен: {new_admin_id}")


def handle_remove_admin(message):
    chat_id = message["chat"]["id"]
    if not is_admin(message["from"]["id"]):
        send_message(chat_id, "У вас нет доступа к управлению админами.")
        return

    removed_admin_id = parse_user_id_argument(message)
    if removed_admin_id is None:
        send_message(chat_id, "Использование: /removeadmin 123456789")
        return

    if removed_admin_id == message["from"]["id"] and admin_count() == 1:
        send_message(chat_id, "Нельзя удалить последнего админа.")
        return

    remove_admin_id(removed_admin_id)
    send_message(chat_id, f"Админ удалён: {removed_admin_id}")


def handle_add_user(message):
    chat_id = message["chat"]["id"]
    if not is_admin(message["from"]["id"]):
        send_message(chat_id, "У вас нет доступа к управлению пользователями.")
        return

    target_user_id = resolve_user_identifier(parse_target_argument(message))
    if target_user_id is None:
        send_message(chat_id, "Использование: /adduser 123456789 или /adduser @username. Username должен уже быть в базе бота.")
        return

    add_allowed_user_id(target_user_id)
    send_message(chat_id, f"Доступ к скачиванию выдан: {get_user_label(target_user_id)}")


def handle_remove_user(message):
    chat_id = message["chat"]["id"]
    if not is_admin(message["from"]["id"]):
        send_message(chat_id, "У вас нет доступа к управлению пользователями.")
        return

    target_user_id = resolve_user_identifier(parse_target_argument(message))
    if target_user_id is None:
        send_message(chat_id, "Использование: /removeuser 123456789 или /removeuser @username.")
        return

    remove_allowed_user_id(target_user_id)
    send_message(chat_id, f"Доступ к скачиванию удалён: {get_user_label(target_user_id)}")


def handle_user_list(message):
    chat_id = message["chat"]["id"]
    if not is_admin(message["from"]["id"]):
        send_message(chat_id, "У вас нет доступа к списку пользователей.")
        return

    labels = get_allowed_user_labels()
    if not labels:
        send_message(chat_id, "Список пользователей с доступом пуст.")
        return

    send_message(chat_id, "Пользователи с доступом к скачиванию:\n" + "\n".join(f"- {label}" for label in labels))


def handle_myid(message):
    send_message(message["chat"]["id"], f"Ваш Telegram ID: {message['from']['id']}")


def handle_build_control(message, command):
    chat_id = message["chat"]["id"]
    if not is_admin(message["from"]["id"]):
        send_message(chat_id, "Only admins can control builds.")
        return

    if command in {"/build_menu", "/builds", "/build"}:
        send_message(chat_id, format_build_menu_text(), build_control_keyboard())
        return

    arg_text = parse_target_argument(message) or ""
    parts = arg_text.split(maxsplit=1)
    build = parts[0] if parts else BUILD_CONTROL_BUILDS[0]
    reason = parts[1] if len(parts) > 1 else ""

    if command in {"/disable_build", "/disablebuild", "/build_off"}:
        set_build_disabled(True, reason, build)
        send_message(chat_id, format_build_status(build), build_control_keyboard())
        return

    if command in {"/enable_build", "/enablebuild", "/build_on"}:
        set_build_disabled(False, "", build)
        send_message(chat_id, format_build_status(build), build_control_keyboard())
        return

    send_message(chat_id, format_build_status(build), build_control_keyboard())


def handle_build_control_callback(callback_query):
    user_id = callback_query["from"]["id"]
    if not is_admin(user_id):
        answer_callback_query(callback_query["id"], "Only admins can control builds.", show_alert=True)
        return

    data = callback_query.get("data", "")
    message = callback_query.get("message") or {}
    chat_id = (message.get("chat") or {}).get("id")
    message_id = message.get("message_id")

    if data.startswith("build:toggle:"):
        build = normalize_build_id(data.split(":", 2)[2])
        state = get_build_state(build)
        set_build_disabled(not state["disabled"], "", build)
        answer_callback_query(callback_query["id"], format_build_status(build))
    else:
        answer_callback_query(callback_query["id"], "Refreshed.")

    if chat_id and message_id:
        edit_message_text(chat_id, message_id, format_build_menu_text(), build_control_keyboard())


class BuildControlRequestHandler(BaseHTTPRequestHandler):
    server_version = "LVDownloadBotBuildControl/1.0"

    def do_GET(self):
        parsed = urllib.parse.urlparse(self.path)
        if parsed.path != "/build/status":
            self._json_response(404, {"ok": False, "error": "not_found"})
            return

        query = urllib.parse.parse_qs(parsed.query)
        build = normalize_build_id((query.get("build") or [None])[0])
        state = get_build_state(build)
        self._json_response(200, {
            "ok": True,
            "build": state["build"],
            "disabled": bool(state["disabled"]),
            "reason": state["reason"],
            "updatedAt": int(state["updatedAt"]),
        })

    def _json_response(self, status_code, payload):
        raw = json.dumps(payload, ensure_ascii=False).encode("utf-8")
        self.send_response(status_code)
        self.send_header("Content-Type", "application/json")
        self.send_header("Content-Length", str(len(raw)))
        self.end_headers()
        self.wfile.write(raw)

    def log_message(self, fmt, *args):
        return


def start_build_control_server():
    try:
        server = ThreadingHTTPServer((BUILD_CONTROL_HOST, BUILD_CONTROL_PORT), BuildControlRequestHandler)
    except OSError as error:
        print(f"BuildControl server not started: {error}")
        return None

    thread = threading.Thread(target=server.serve_forever, daemon=True, name="build-control-http")
    thread.start()
    print(f"BuildControl server started on {BUILD_CONTROL_HOST}:{BUILD_CONTROL_PORT}")
    return server


def handle_update(update, channels):
    message = update.get("message")
    callback_query = update.get("callback_query")

    if message:
        remember_user(message["from"])
    elif callback_query:
        remember_user(callback_query["from"])

    if message:
        text = message.get("text", "")
        command = text.split(maxsplit=1)[0].split("@", 1)[0] if text.startswith("/") else ""

        if not user_has_access(message["from"]["id"]):
            send_temp_unavailable(message["from"]["id"])
            return

        if command == "/start":
            handle_start(message, channels)
        elif command == "/stats":
            handle_stats(message)
        elif command == "/addadmin":
            handle_add_admin(message)
        elif command == "/removeadmin":
            handle_remove_admin(message)
        elif command == "/adduser":
            handle_add_user(message)
        elif command == "/removeuser":
            handle_remove_user(message)
        elif command == "/userlist":
            handle_user_list(message)
        elif command == "/myid":
            handle_myid(message)
        elif command in {"/build_menu", "/builds", "/build", "/disable_build", "/disablebuild", "/build_off", "/enable_build", "/enablebuild", "/build_on", "/build_status", "/buildstatus"}:
            handle_build_control(message, command)
        return

    if callback_query:
        if not user_has_access(callback_query["from"]["id"]):
            answer_callback_query(callback_query["id"], "Временно недоступно.", show_alert=True)
            send_temp_unavailable(callback_query["from"]["id"])
            return

        data = callback_query.get("data")
        if data == "check_subscriptions":
            handle_check(callback_query, channels)
        elif isinstance(data, str) and data.startswith("build:"):
            handle_build_control_callback(callback_query)


def main():
    load_dotenv()
    init_db()
    migrate_json_files()
    channels = load_channels()
    build_control_server = start_build_control_server()
    offset = None

    print("Bot started. Press Ctrl+C to stop.")
    while True:
        try:
            updates = get_updates(offset)
            for update in updates:
                offset = update["update_id"] + 1
                handle_update(update, channels)
        except KeyboardInterrupt:
            print("Bot stopped.")
            break
        except Exception as error:
            print(f"Error: {error}")
            time.sleep(3)
    if build_control_server:
        build_control_server.shutdown()
        build_control_server.server_close()


if __name__ == "__main__":
    main()
