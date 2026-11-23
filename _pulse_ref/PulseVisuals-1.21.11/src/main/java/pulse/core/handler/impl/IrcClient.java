package pulse.core.handler.impl;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.ThreadLocalRandom;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import pulse.Pulse;
import pulse.services.accounts.UserInfo;

@Environment(EnvType.CLIENT)
public final class IrcClient {
   private static final String[] HOSTS = new String[]{"irc.ircnet.ru"};
   private static final int PORT = 6688;
   private static final String CHANNEL = "#pulsevisual";
   private static final String NICK = nick();
   private static Socket socket;
   private static Writer writer;
   private static volatile boolean running;
   private static Thread thread;

   private IrcClient() {
   }

   private static String nick() {
      return "pulse" + ThreadLocalRandom.current().nextInt(100000, 999999);
   }

   public static synchronized void start() {
      if (running) {
         return;
      }

      running = true;
      thread = new Thread(IrcClient::loop, "PulseIRC");
      thread.setDaemon(true);
      thread.start();
   }

   public static synchronized void stop() {
      running = false;
      close();
   }

   private static void close() {
      try {
         if (writer != null) {
            writer.close();
         }
      } catch (Exception var2) {
      }

      try {
         if (socket != null) {
            socket.close();
         }
      } catch (Exception var2) {
      }

      writer = null;
      socket = null;
   }

   private static void loop() {
      while (running) {
         try {
            socket = new Socket(HOSTS[0], PORT);
            socket.setSoTimeout(120000);
            writer = new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8);
            sendRaw("NICK " + NICK);
            sendRaw("USER " + NICK + " 0 * :Pulse IRC");

            BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));

            String line;
            while (running && (line = reader.readLine()) != null) {
               handle(line);
            }
         } catch (Exception var2) {
         } finally {
            close();
         }

         if (running) {
            try {
               Thread.sleep(10000L);
            } catch (InterruptedException var1) {
               Thread.currentThread().interrupt();
               return;
            }
         }
      }
   }

   private static void handle(String line) {
      if (line.startsWith("PING")) {
         String token = line.substring(4).trim();
         sendRaw("PONG " + token);
         return;
      }

      if (line.contains(" 001 ")) {
         sendRaw("JOIN " + CHANNEL);
         return;
      }

      String prefix = " PRIVMSG " + CHANNEL + " :";
      int index = line.indexOf(prefix);
      if (index <= 0) {
         return;
      }

      int bang = line.indexOf('!');
      if (bang <= 0) {
         return;
      }

      String nick = line.substring(1, bang);
      String text = line.substring(index + prefix.length());
      if (text.startsWith("\u0001ACTION ")) {
         text = "* " + nick + " " + text.substring(8).replace("\u0001", "");
      }

      final String who = nick;
      final String body = text;
      MinecraftClient.getInstance().execute(() -> {
         net.minecraft.text.MutableText message = net.minecraft.text.Text.literal("[")
            .append(net.minecraft.text.Text.literal("irc").setStyle(net.minecraft.text.Style.EMPTY.withColor(net.minecraft.text.TextColor.fromRgb(0xAA00FF))))
            .append(net.minecraft.text.Text.literal("] " + who + ": " + body));
         pulse.utils.game.ChatUtils.a(message);
      });
   }

   public static synchronized void sendMessage(String text) {
      if (!running) {
         return;
      }

      String clean = text.replace('\n', ' ').replace('\r', ' ');
      sendRaw("PRIVMSG " + CHANNEL + " :" + clean);
   }

   private static synchronized void sendRaw(String line) {
      if (writer == null) {
         return;
      }

      try {
         writer.write(line + "\r\n");
         writer.flush();
      } catch (Exception var2) {
         close();
      }
   }
}
