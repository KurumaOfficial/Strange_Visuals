package dev.kuruma.features.client.presence;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.google.gson.JsonObject;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.BooleanSupplier;
import org.junit.jupiter.api.Test;

class PresenceWorkerTest {

    private static final String ID = "123456789012345678";

    private static Presence presence(String details) {
        return new Presence(details, "line", "winter_1", "large", "state_menu", "small", 1_800_000_000L);
    }

    private static void until(BooleanSupplier condition, String what) throws InterruptedException {
        long deadline = System.currentTimeMillis() + 5_000;
        while (!condition.getAsBoolean()) {
            if (System.currentTimeMillis() > deadline) {
                throw new AssertionError("timed out waiting for " + what);
            }
            Thread.sleep(5);
        }
    }

    private static String details(JsonObject command) {
        return command.getAsJsonObject("args").getAsJsonObject("activity").get("details").getAsString();
    }

    @Test
    void connectsHandshakesAndSendsTheLatestPresence() throws Exception {
        FakeChatApp app = new FakeChatApp();
        PresenceWorker worker = new PresenceWorker(() -> app, ID, 77, new ReconnectBackoff(5, 20), 0);
        worker.submit(presence("first"));
        worker.start();
        until(() -> !app.commandsSoFar().isEmpty(), "the first presence");
        assertEquals(ID, app.handshakesSoFar().get(0).get("client_id").getAsString());
        assertEquals("first", details(app.commandsSoFar().get(0)));
        assertEquals(77, app.commandsSoFar().get(0).getAsJsonObject("args").get("pid").getAsLong());
        assertTrue(worker.connected());
        worker.submit(presence("second"));
        until(() -> app.commandsSoFar().size() >= 2, "the second presence");
        assertEquals("second", details(app.commandsSoFar().get(1)));
        worker.stop();
        worker.join(5_000);
        until(app::isClosed, "the connection to be closed");
        List<JsonObject> commands = app.commandsSoFar();
        assertFalse(commands.get(commands.size() - 1).getAsJsonObject("args").has("activity"), "cleared on exit");
        assertFalse(worker.connected());
    }

    @Test
    void presencesSubmittedWithinTheGapAreMergedIntoTheNewest() throws Exception {
        FakeChatApp app = new FakeChatApp();
        PresenceWorker worker = new PresenceWorker(() -> app, ID, 1, new ReconnectBackoff(5, 20), 300);
        worker.submit(presence("aa"));
        worker.start();
        until(() -> app.commandsSoFar().size() == 1, "the first presence");
        worker.submit(presence("bb"));
        worker.submit(presence("cc"));
        until(() -> app.commandsSoFar().size() == 2, "the merged presence");
        assertEquals("cc", details(app.commandsSoFar().get(1)));
        worker.stop();
        worker.join(5_000);
    }

    @Test
    void keepsTryingWhileTheApplicationIsNotRunningThenConnects() throws Exception {
        FakeChatApp app = new FakeChatApp();
        AtomicInteger attempts = new AtomicInteger();
        PresenceWorker worker = new PresenceWorker(() -> {
            if (attempts.incrementAndGet() < 4) {
                throw new IOException("no socket");
            }
            return app;
        }, ID, 1, new ReconnectBackoff(5, 20), 0);
        worker.submit(presence("late"));
        worker.start();
        until(() -> !app.commandsSoFar().isEmpty(), "the presence after the retries");
        assertTrue(attempts.get() >= 4);
        assertEquals("late", details(app.commandsSoFar().get(0)));
        worker.stop();
        worker.join(5_000);
    }

    @Test
    void reconnectsAfterTheLinkIsLostAndSendsTheNewestPresenceAgain() throws Exception {
        List<FakeChatApp> apps = new ArrayList<>();
        PresenceWorker worker = new PresenceWorker(() -> {
            synchronized (apps) {
                FakeChatApp app = new FakeChatApp();
                apps.add(app);
                return app;
            }
        }, ID, 1, new ReconnectBackoff(5, 20), 0);
        worker.submit(presence("one"));
        worker.start();
        until(() -> { synchronized (apps) { return !apps.isEmpty() && !apps.get(0).commandsSoFar().isEmpty(); } }, "the first link");
        apps.get(0).drop();
        until(() -> { synchronized (apps) { return apps.size() >= 2 && !apps.get(1).commandsSoFar().isEmpty(); } }, "the second link");
        assertEquals("one", details(apps.get(1).commandsSoFar().get(0)));
        worker.submit(presence("two"));
        until(() -> apps.get(1).commandsSoFar().size() >= 2, "the update on the second link");
        assertEquals("two", details(apps.get(1).commandsSoFar().get(1)));
        worker.stop();
        worker.join(5_000);
    }

    @Test
    void answersAPingOfTheApplication() throws Exception {
        FakeChatApp app = new FakeChatApp();
        PresenceWorker worker = new PresenceWorker(() -> app, ID, 1, new ReconnectBackoff(5, 20), 0);
        worker.start();
        until(worker::connected, "the connection");
        app.sendToGame(FakeChatApp.frame(IpcFrame.PING, "{\"nonce\":\"p\"}"));
        until(() -> app.pongs() == 1, "the pong");
        worker.stop();
        worker.join(5_000);
    }

    @Test
    void stopBeforeTheApplicationShowsUpEndsTheThread() throws Exception {
        PresenceWorker worker = new PresenceWorker(() -> {
            throw new IOException("never");
        }, ID, 1, new ReconnectBackoff(60_000, 60_000), 0);
        worker.start();
        Thread.sleep(50);
        worker.stop();
        worker.join(2_000);
        assertFalse(worker.connected());
    }
}
