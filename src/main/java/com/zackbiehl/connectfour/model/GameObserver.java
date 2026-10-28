package com.zackbiehl.connectfour.model;

/**
 * PATTERN: Observer (interface).
 *
 * WHERE: model package. Game is the subject; the Swing board and status display
 * will be the observers.
 * HOW: Observers register with Game and are told whenever a move is made, so the
 * UI can redraw without Game knowing anything about Swing.
 */
public interface GameObserver {
    void onMoveMade(int row, int column, Piece piece);
}
