"""Read every file in Minecraft F3+L captures; write a compact, reproducible JSON summary."""
import csv
import hashlib
import json
from pathlib import Path
import re
import statistics
import sys


def summarize(folder):
    profile = (folder / 'client/profiling.txt').read_text(encoding='utf8')
    duration = int(re.search(r'Time span: (\d+)', profile)[1])
    frames = int(re.search(r'Tick span: (\d+)', profile)[1])
    metrics = {}
    for path in sorted((folder / 'client/metrics').glob('*.csv')):
        rows = list(csv.reader(path.open(encoding='utf8')))
        values = {}
        for index, name in enumerate(rows[0][1:], 1):
            samples = sorted(float(row[index]) for row in rows[1:] if row[index])
            values[name] = {'mean': statistics.mean(samples), 'p95': samples[int(.95 * (len(samples) - 1))],
                            'max': samples[-1], 'min': samples[0]}
        metrics[path.stem] = values
    # All profile text retained: nested percentages must not be added to parents.
    return {'capture': folder.name, 'duration_ms': duration, 'render_frames': frames,
            'average_fps': 1000 * frames / duration,
            'sections': [line for line in profile.splitlines() if re.match(r'\[\d+\].*%', line)],
            'metrics': metrics,
            'options': (folder / 'client/options.txt').read_text(encoding='utf8'),
            'system': (folder / 'system.txt').read_text(encoding='utf8'),
            'files': {str(p.relative_to(folder)): hashlib.sha256(p.read_bytes()).hexdigest()
                      for p in sorted(folder.rglob('*')) if p.is_file()}}


if __name__ == '__main__':
    results = [summarize(p) for p in sorted(Path(sys.argv[1]).iterdir()) if p.is_dir()]
    output = Path(sys.argv[2])
    output.parent.mkdir(parents=True, exist_ok=True)
    output.write_text(json.dumps(results, ensure_ascii=False, indent=2), encoding='utf8')
    for result in results:
        tick = result['metrics']['ticking']['ticktime']
        print(result['capture'], 'FPS', round(result['average_fps'], 2),
              'frame ms mean/p95/max', *(round(tick[k] / 1e6, 3) for k in ('mean', 'p95', 'max')))
