# Kuruma 1.21.11 golden captures

These PNGs were captured before the 2026-11-12 Soup font-metric migration. The runtime now uses
Soup's integer string-bounds cells, nearest glyph sampling, cell-width advances and skips the
fully transparent space quads, so text layout differs from these images.

Re-capture a scene before using its golden for a formal diff. The migration evidence and the
measured Watermark width are recorded in `Docs/PARITY_CONSTANTS.md`.
