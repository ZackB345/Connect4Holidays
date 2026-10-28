package com.zackbiehl.connectfour.model;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GameTest {
    @Test
    void observersAreNotifiedOfEachMove() {
        Game game = new Game(new Board());
        List<String> events = new ArrayList<>();
        game.addObserver((row, column, piece) -> events.add(piece + "@" + row + "," + column));

        game.play(3, Piece.PLAYER_ONE);
        game.play(3, Piece.PLAYER_TWO);

        assertEquals(List.of("PLAYER_ONE@0,3", "PLAYER_TWO@1,3"), events);
    }
}
