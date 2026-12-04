# Gridloom

A focused, browser-first classic block puzzle. Place pieces on the board, complete horizontal or vertical lines to clear space, and build your personal best.

## Play

Open [Gridloom](https://boltgamingofficial.github.io/Gridloom/) after enabling GitHub Pages, or serve this repository locally:

```bash
python3 -m http.server 8000
```

Then visit http://localhost:8000.

No build step, package manager, external assets, or runtime dependencies are required.

## Classic rules

- The board is an 8 × 8 grid.
- Drag one of the three available pieces onto the board without overlapping occupied cells. On laptops, use a mouse or trackpad; on phones and tablets, use touch.
- Complete a full row or column to clear it, with a short burst animation and celebratory effects.
- Use all three pieces to receive a fresh set.
- The round ends when none of the available pieces can be placed.
- Your personal best is saved in this browser with local storage.

## Record comeback

If a round ends with a score higher than the personal best you had when that round began, Gridloom offers one optional continuation. The board remains exactly as it was at the end of the round, the available pieces are replaced, and the score resets to zero. This preserves the challenge without carrying the record-breaking score into the continuation.

## Controls

- Drag a piece directly from its tray slot onto the board; the original piece element follows the pointer.
- Or tap a piece, then tap a board cell.
- Use Escape to clear the current selection.
- Use the top-right reset control to start a new round.

## Technology

Gridloom is a static HTML, CSS, and JavaScript game. Its piece catalogue contains 37 classic geometric orientations. The board and controls adapt to phone, tablet, laptop, and desktop layouts. The interface uses original CSS-rendered blocks and effects; it does not bundle Block Blast's proprietary artwork or image assets. No server-side component or external runtime dependency is required.

## Project

- Repository: https://github.com/BoltGamingOfficial/Gridloom
- Current mode: Classic
