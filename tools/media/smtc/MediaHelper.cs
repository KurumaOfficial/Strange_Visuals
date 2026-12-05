// Media helper (ADR-0461): reads the Windows System Media Transport Controls and prints one JSON line per change
// on stdout; reads commands, one per line, on stdin. Built by tools/media/smtc/build.ps1 with the C# compiler of
// the .NET Framework that ships with Windows 10 and 11; no SDK, no packages.
//
// Output lines:
//   {"t":"state","title":"..","artist":"..","album":"..","pos":12345,"dur":200000,"playing":true,"app":".."}
//   {"t":"none"}                                    - no media session
//   {"t":"cover","png":"<base64>"}                  - cover art of the current track as a PNG, at most 128x128
//   {"t":"nocover"}
// Input lines: "toggle", "next", "prev", "quit".
// The helper exits when stdin closes, so it never outlives the game.

using System;
using System.Drawing;
using System.Drawing.Drawing2D;
using System.Drawing.Imaging;
using System.IO;
using System.Runtime;
using System.Runtime.InteropServices;
using System.Text;
using System.Threading;
using Windows.Foundation;
using Windows.Media.Control;
using Windows.Storage.Streams;

internal static class MediaHelper
{
    private const int PollMillis = 400;
    private const int ResyncMillis = 5000;
    private const int CoverSize = 128;
    // Players often publish the title before the art (a browser tab fetches it afterwards): a track whose
    // cover is missing is asked again a few times, about a second apart (ADR-0465).
    private const int CoverRetries = 4;
    private const int CoverRetryMillis = 1000;
    // Every poll leaves a few WinRT wrappers and strings behind; the heap creeps up by ~0.04 MB/s until a GC.
    // Once a minute (and after start-up and each cover) the helper collects and hands its idle pages back to
    // Windows, so it stays at a few MB of working set instead of tens (ADR-0471).
    private const int TrimMillis = 60000;

    [DllImport("kernel32.dll")]
    private static extern IntPtr GetCurrentProcess();

    [DllImport("kernel32.dll")]
    private static extern bool SetProcessWorkingSetSize(IntPtr process, IntPtr minimum, IntPtr maximum);

    private static readonly object Gate = new object();
    private static GlobalSystemMediaTransportControlsSessionManager manager;
    private static volatile bool running = true;
    private static StreamWriter Out;
    private static StreamReader In;

    private static int Main()
    {
        // A windowless helper has no console to set encodings on: wrap the redirected handles directly.
        Out = new StreamWriter(Console.OpenStandardOutput(), new UTF8Encoding(false));
        In = new StreamReader(Console.OpenStandardInput(), new UTF8Encoding(false));
        // No background GC thread: a helper this small has nothing to gain from concurrent collections.
        GCSettings.LatencyMode = GCLatencyMode.Batch;
        try
        {
            manager = Await(GlobalSystemMediaTransportControlsSessionManager.RequestAsync());
        }
        catch (Exception)
        {
            Emit("{\"t\":\"none\"}");
            return 1;
        }
        Thread input = new Thread(ReadCommands);
        input.IsBackground = true;
        input.Start();
        string lastState = null;
        string lastTrack = null;
        long lastSent = 0;
        int coverRetriesLeft = 0;
        long nextCoverTry = 0;
        bool trimSoon = true;
        long nextTrim = Environment.TickCount + TrimMillis;
        while (running)
        {
            long tick = Environment.TickCount;
            if (trimSoon || tick - nextTrim >= 0)
            {
                Trim();
                trimSoon = false;
                nextTrim = tick + TrimMillis;
            }
            try
            {
                GlobalSystemMediaTransportControlsSession session = manager.GetCurrentSession();
                if (session == null)
                {
                    if (lastState != "none")
                    {
                        Emit("{\"t\":\"none\"}");
                        lastState = "none";
                        lastTrack = null;
                        coverRetriesLeft = 0;
                    }
                }
                else
                {
                    var props = Await(session.TryGetMediaPropertiesAsync());
                    var timeline = session.GetTimelineProperties();
                    var playback = session.GetPlaybackInfo();
                    bool playing = playback.PlaybackStatus == GlobalSystemMediaTransportControlsSessionPlaybackStatus.Playing;
                    long pos = (long)timeline.Position.TotalMilliseconds;
                    long dur = (long)(timeline.EndTime - timeline.StartTime).TotalMilliseconds;
                    // The reported position is the one at LastUpdatedTime; advance it to now while playing.
                    if (playing && timeline.LastUpdatedTime.Year > 2000)
                    {
                        long since = (long)(DateTimeOffset.Now - timeline.LastUpdatedTime).TotalMilliseconds;
                        if (since > 0) pos += since;
                    }
                    if (dur > 0 && pos > dur) pos = dur;
                    if (pos < 0) pos = 0;
                    string title = props.Title ?? "";
                    string artist = props.Artist ?? "";
                    string album = props.AlbumTitle ?? "";
                    string app = session.SourceAppUserModelId ?? "";
                    string key = title + "\u0001" + artist + "\u0001" + album + "\u0001" + playing + "\u0001" + dur + "\u0001" + app;
                    long now = Environment.TickCount;
                    if (key != lastState || now - lastSent > ResyncMillis)
                    {
                        Emit("{\"t\":\"state\",\"title\":" + Json(title) + ",\"artist\":" + Json(artist) + ",\"album\":"
                            + Json(album) + ",\"pos\":" + pos + ",\"dur\":" + dur + ",\"playing\":" + (playing ? "true" : "false")
                            + ",\"app\":" + Json(app) + "}");
                        lastState = key;
                        lastSent = now;
                    }
                    string track = title + "\u0001" + artist + "\u0001" + album;
                    if (track != lastTrack)
                    {
                        lastTrack = track;
                        trimSoon = true;
                        if (SendCover(props.Thumbnail))
                        {
                            coverRetriesLeft = 0;
                        }
                        else
                        {
                            Emit("{\"t\":\"nocover\"}");
                            coverRetriesLeft = CoverRetries;
                            nextCoverTry = now + CoverRetryMillis;
                        }
                    }
                    else if (coverRetriesLeft > 0 && now - nextCoverTry >= 0)
                    {
                        // Only a found cover is sent: the game already shows the placeholder.
                        coverRetriesLeft = SendCover(props.Thumbnail) ? 0 : coverRetriesLeft - 1;
                        nextCoverTry = now + CoverRetryMillis;
                    }
                }
            }
            catch (Exception)
            {
                // A player that closes mid-read throws; the next poll sees the new state.
            }
            Thread.Sleep(PollMillis);
        }
        return 0;
    }

    /** Collects the garbage of past polls and returns the idle pages to Windows (they come back on demand). */
    private static void Trim()
    {
        try
        {
            GC.Collect();
            GC.WaitForPendingFinalizers();
            GC.Collect();
            SetProcessWorkingSetSize(GetCurrentProcess(), new IntPtr(-1), new IntPtr(-1));
        }
        catch (Exception)
        {
        }
    }

    /** Emits the cover and returns true, or returns false when the player has none (yet). */
    private static bool SendCover(Windows.Storage.Streams.IRandomAccessStreamReference thumbnail)
    {
        if (thumbnail == null)
        {
            return false;
        }
        try
        {
            byte[] bytes;
            using (var stream = Await(thumbnail.OpenReadAsync()))
            using (var reader = new DataReader(stream))
            {
                uint loaded = Await(reader.LoadAsync((uint)Math.Min(stream.Size, 8u << 20)));
                bytes = new byte[loaded];
                reader.ReadBytes(bytes);
            }
            using (MemoryStream input = new MemoryStream(bytes))
            using (Image source = Image.FromStream(input))
            {
                int side = Math.Min(source.Width, source.Height);
                int size = Math.Min(CoverSize, side);
                using (Bitmap scaled = new Bitmap(size, size, PixelFormat.Format32bppArgb))
                {
                    using (Graphics g = Graphics.FromImage(scaled))
                    {
                        g.InterpolationMode = InterpolationMode.HighQualityBicubic;
                        g.PixelOffsetMode = PixelOffsetMode.HighQuality;
                        // Square crop from the centre: players hand out wide video thumbnails too.
                        Rectangle from = new Rectangle((source.Width - side) / 2, (source.Height - side) / 2, side, side);
                        g.DrawImage(source, new Rectangle(0, 0, size, size), from, GraphicsUnit.Pixel);
                    }
                    using (MemoryStream png = new MemoryStream())
                    {
                        scaled.Save(png, ImageFormat.Png);
                        Emit("{\"t\":\"cover\",\"png\":\"" + Convert.ToBase64String(png.ToArray()) + "\"}");
                    }
                }
            }
            return true;
        }
        catch (Exception)
        {
            return false;
        }
    }

    private static void ReadCommands()
    {
        string line;
        while ((line = In.ReadLine()) != null)
        {
            line = line.Trim();
            if (line == "quit") break;
            try
            {
                GlobalSystemMediaTransportControlsSession session = manager.GetCurrentSession();
                if (session == null) continue;
                if (line == "toggle") Await(session.TryTogglePlayPauseAsync());
                else if (line == "next") Await(session.TrySkipNextAsync());
                else if (line == "prev") Await(session.TrySkipPreviousAsync());
            }
            catch (Exception)
            {
            }
        }
        running = false;
        Environment.Exit(0);
    }

    // Waits for a WinRT operation without the projection helpers, so only the Windows metadata is needed.
    private static T Await<T>(IAsyncOperation<T> operation)
    {
        int waited = 0;
        while (operation.Status == AsyncStatus.Started)
        {
            if (waited > 3000) { operation.Cancel(); throw new TimeoutException(); }
            Thread.Sleep(5);
            waited += 5;
        }
        if (operation.Status != AsyncStatus.Completed) throw new InvalidOperationException(operation.Status.ToString());
        return operation.GetResults();
    }

    private static void Emit(string line)
    {
        lock (Gate)
        {
            try
            {
                Out.Write(line);
                Out.Write('\n');
                Out.Flush();
            }
            catch (IOException)
            {
                // The game closed the pipe: nobody is listening any more.
                Environment.Exit(0);
            }
        }
    }

    private static string Json(string value)
    {
        StringBuilder sb = new StringBuilder(value.Length + 2);
        sb.Append('"');
        foreach (char c in value)
        {
            switch (c)
            {
                case '"': sb.Append("\\\""); break;
                case '\\': sb.Append("\\\\"); break;
                case '\n': sb.Append("\\n"); break;
                case '\r': sb.Append("\\r"); break;
                case '\t': sb.Append("\\t"); break;
                default:
                    if (c < 0x20) sb.Append("\\u").Append(((int)c).ToString("x4"));
                    else sb.Append(c);
                    break;
            }
        }
        sb.Append('"');
        return sb.ToString();
    }
}
