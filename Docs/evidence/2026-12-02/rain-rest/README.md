# rain-rest: frames of the one client run (2026-12-02)

Launch: `:devrun:runClient -PquickPlay='New World' -Pwindow=1280x720` under Xvfb, software GL, settings changed through the local MCP.

| Frame | What it shows |
|---|---|
| l1_lava_fog_vanilla / l2_lava_fog_cleared | NoFluid "under lava" off and on (ADR-0401). The fog is gone in l2. Works. |
| s1_saturation_empty_on / s2_saturation_empty_off | Saturation "show empty". NOT conclusive: saturation stayed at 20 (full) in this world, so both frames are the same. The behaviour is covered by the renderer code and the parity gate only. |
| m0_menu_open | The style 7 menu open. |
| m1_ghost_whole / m3_ghost_fading | The closed menu left in the world (ADR-0399). It hangs in the world at the right place and fades, BUT its picture is enlarged: about the bottom-left 90% of the menu is visible, the header and the right column are cut. In this run the player also stood in lava. Known defect, see ADR-0403. |
| z0_no_zoom / z1_zoom_held | Zoom, style 7 mode, key held. |
| t1_title | Title screen, style 7. |
