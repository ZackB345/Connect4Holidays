package com.zackbiehl.connectfour.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Observer subject. Turn order and win detection will be added later.
 *
 * Dependency injection: the Board is passed in through the constructor
 * instead of being created here.
 */
public class Game {
    private final Board board;
    private final List<GameObserver> observers = new ArrayList<>();

    public Game(Board board) {
        this.board = board;
    }

    public void addObserver(GameObserver observer) {
        observers.add(observer);
    }

    public void play(int column, Piece piece) {
        int row = board.drop(column, piece);
        for (GameObserver observer : observers) {
            observer.onMoveMade(row, column, piece);
        }
    }
}
