# An original backing track for the trailer: 104 BPM, Am - F - C - G, pad, bass, arpeggio, kick and hats.
import numpy as np, wave, sys
SR = 48000
BPM = 104
beat = 60 / BPM
length = float(sys.argv[2]) if len(sys.argv) > 2 else 56.0
n = int(SR * length)
t = np.arange(n) / SR
out = np.zeros((n, 2))
def note(m): return 440.0 * 2 ** ((m - 69) / 12)
chords = [[57, 60, 64], [53, 57, 60], [48, 52, 55], [55, 59, 62]]  # Am F C G
bar = 4 * beat
def env(seg, a, r):
    e = np.ones(seg); ai = int(a * SR); ri = int(r * SR)
    if ai: e[:ai] = np.linspace(0, 1, ai)
    if ri: e[-ri:] *= np.linspace(1, 0, ri)
    return e
def saw(f, tt): return 2 * ((tt * f) % 1.0) - 1
def lowpass(x, a):
    y = np.empty_like(x); acc = 0.0
    for i in range(len(x)):
        acc += a * (x[i] - acc); y[i] = acc
    return y
# pad: per bar, detuned saws, filtered
pad = np.zeros(n)
for b in range(int(length / bar) + 1):
    s = int(b * bar * SR); e = min(n, int((b + 1) * bar * SR))
    if s >= n: break
    tt = t[s:e] - t[s]; seg = e - s; sig = np.zeros(seg)
    for m in chords[b % 4]:
        for d in (-0.08, 0.08):
            sig += saw(note(m) * (1 + d / 100 * 3), tt)
    pad[s:e] += sig * env(seg, 0.4, 0.4) / 6
pad = np.convolve(pad, np.ones(24) / 24, mode='same')
# bass: eighths on the root
bass = np.zeros(n)
step = beat / 2
for k in range(int(length / step)):
    s = int(k * step * SR); seg = int(step * SR * 0.9)
    if s + seg > n: break
    root = chords[int(k * step / bar) % 4][0] - 24
    tt = np.arange(seg) / SR
    sq = np.sign(np.sin(2 * np.pi * note(root) * tt)) * 0.5 + np.sin(2 * np.pi * note(root) * tt)
    bass[s:s + seg] += sq * env(seg, 0.005, 0.05) * 0.22
bass = np.convolve(bass, np.ones(12) / 12, mode='same')
# arpeggio: sixteenths through the chord, plucked
arp = np.zeros(n)
st = beat / 4
for k in range(int(length / st)):
    s = int(k * st * SR); seg = int(st * SR)
    if s + seg > n: break
    ch = chords[int(k * st / bar) % 4]
    m = ch[k % 3] + 12 * (1 + (k // 3) % 2)
    tt = np.arange(seg) / SR
    arp[s:s + seg] += (saw(note(m), tt) * 0.5 + np.sin(2 * np.pi * note(m) * tt)) * np.exp(-tt * 18) * 0.10
# drums
drums = np.zeros(n)
for k in range(int(length / beat)):
    s = int(k * beat * SR); seg = int(0.35 * SR)
    if s + seg > n: break
    tt = np.arange(seg) / SR
    f = 50 + 120 * np.exp(-tt * 30)
    drums[s:s + seg] += np.sin(2 * np.pi * np.cumsum(f) / SR) * np.exp(-tt * 9) * 0.55
    hs = s + int(beat / 2 * SR); hseg = int(0.06 * SR)
    if hs + hseg < n:
        noise = np.random.default_rng(k).standard_normal(hseg)
        noise = noise - np.convolve(noise, np.ones(4) / 4, mode='same')
        drums[hs:hs + hseg] += noise * np.exp(-np.arange(hseg) / SR * 60) * 0.12
# structure: pad + arp first 2 bars, then everything
intro_end = 2 * bar
dmask = (t >= intro_end).astype(float)
mix_l = pad * 0.9 + arp * 1.0 + (bass + drums) * dmask
mix_r = pad * 0.9 + np.roll(arp, int(0.012 * SR)) * 1.0 + (bass + drums) * dmask
fade = np.minimum(1, np.minimum(t / 1.5, (length - t) / 3.0))
out[:, 0] = mix_l * fade; out[:, 1] = mix_r * fade
out /= np.max(np.abs(out)) * 1.12
with wave.open(sys.argv[1], 'wb') as w:
    w.setnchannels(2); w.setsampwidth(2); w.setframerate(SR)
    w.writeframes((out * 32767).astype('<i2').tobytes())
print('ok', length)
