package com.zackbiehl.connectfour.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BoardTest {
    private Board board;

    @BeforeEach
    void setUp() {
        board = new Board();
    }

    @Test
    void newBoardIsEmpty() {
        assertEquals(Piece.EMPTY, board.getPiece(0, 0));
        assertEquals(Piece.EMPTY, board.getPiece(Board.ROWS - 1, Board.COLUMNS - 1));
    }

    @Test
    void pieceLandsInBottomRowOfEmptyColumn() {
        int row = board.drop(3, Piece.PLAYER_ONE);

        assertEquals(0, row);
        assertEquals(Piece.PLAYER_ONE, board.getPiece(0, 3));
    }

    @Test
    void secondPieceStacksOnTopOfFirst() {
        board.drop(2, Piece.PLAYER_ONE);
        int row = board.drop(2, Piece.PLAYER_TWO);

        assertEquals(1, row);
        assertEquals(Piece.PLAYER_TWO, board.getPiece(1, 2));
        assertEquals(Piece.PLAYER_ONE, board.getPiece(0, 2));
    }

    @Test
    void droppingIntoFullColumnIsRejected() {
        for (int i = 0; i < Board.ROWS; i++) {
            board.drop(0, Piece.PLAYER_ONE);
        }

        assertTrue(board.isColumnFull(0));
        assertThrows(IllegalStateException.class, () -> board.drop(0, Piece.PLAYER_TWO));
    }

    @Test
    void droppingIntoInvalidColumnIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> board.drop(-1, Piece.PLAYER_ONE));
        assertThrows(IllegalArgumentException.class, () -> board.drop(Board.COLUMNS, Piece.PLAYER_ONE));
        assertFalse(board.isColumnFull(0));
    }
}
