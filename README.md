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
- Choose one of the three available pieces and place it without overlapping occupied cells.
- Complete a full row or column to clear it.
- Use all three pieces to receive a fresh set.
- The round ends when none of the available pieces can be placed.
- Your personal best is saved in this browser with local storage.

## Record comeback

If a round ends with a score higher than the personal best you had when that round began, Gridloom offers one optional continuation. The board remains exactly as it was at the end of the round, the available pieces are replaced, and the score resets to zero. This preserves the challenge without carrying the record-breaking score into the continuation.

## Controls

- Select a piece, then select a board cell.
- Or drag a piece onto the board.
- Use Escape to clear the current selection.
- Use the top-right reset control to start a new round.

## Technology

Gridloom is a static HTML, CSS, and JavaScript game. It is designed to run on modern desktop and mobile browsers, with no server-side component.

## Project

- Repository: https://github.com/BoltGamingOfficial/Gridloom
- Current mode: Classic
