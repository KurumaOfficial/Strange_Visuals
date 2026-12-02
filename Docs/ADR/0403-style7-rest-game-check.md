# ADR-0403: style7 rest, game check and known defects

Status: accepted. Date: 2026-12-02.

## Check

One client run (style 7, 1280x720, software GL) plus a second and third short run made only to find the ghost defect (diagnostic logging, removed afterwards). Frames: `Docs/evidence/2026-12-02/rain-rest/`.

- NoFluid "under lava": works (l1 against l2).
- Menu ghost: appears at the right place, holds, fades; its picture is wrongly enlarged (see below).
- Saturation "show empty": not shown by the frames, because saturation stayed at 20. The run gave `hunger` in survival; it did not drain it (the world seems to refill it). Checked by code, tests and the parity gate only.

## Known defect: the ghost picture is enlarged

The visible part is about 0.89 of the width and 0.91 of the height of the menu, from the bottom left, stretched over the whole sheet. What was ruled out with logging:

- the rect and the crop (130,60)-(1150,660) match the panel;
- a full frame dump at capture time shows the whole menu at that rect;
- the snapshot texture is created as 1020x600;
- the copy argument order was checked in `GlCommandEncoder`;
- the sheet corners on screen match the panel edges.

The cause was not found. The effect is opt-in (`style7menu3d`, off by default). Next step: read the snapshot texture back (my readback callback never fired) and compare it with the frame dump.

## Not done

Saturation frame with partial saturation; a cleaner ghost frame without lava.
