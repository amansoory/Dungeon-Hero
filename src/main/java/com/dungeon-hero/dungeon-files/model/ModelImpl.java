package com.comp301.a08dungeon.model;

import com.comp301.a08dungeon.model.board.*;
import com.comp301.a08dungeon.model.pieces.*;
import java.util.ArrayList;
import java.util.List;

public class ModelImpl implements Model {
    private final Board board;
    private final List<Observer> observers;
    private int curScore;
    private int highScore;
    private int level;
    private STATUS status;

    public ModelImpl(int width, int height) {
        this.board = new BoardImpl(width, height);
        this.observers = new ArrayList<>();
        this.curScore = 0;
        this.highScore = 0;
        this.level = 0;
        this.status = STATUS.END_GAME;
    }

    public ModelImpl(Board board) {
        this.board = board;
        this.observers = new ArrayList<>();
        this.curScore = 0;
        this.highScore = 0;
        this.level = 0;
        this.status = STATUS.IN_PROGRESS;
    }

    @Override
    public int getWidth() {
        return board.getWidth();
    }

    @Override
    public int getHeight() {
        return board.getHeight();
    }

    @Override
    public Piece get(Posn p) {
        return board.get(p);
    }

    @Override
    public int getCurScore() {
        return curScore;
    }

    @Override
    public int getHighScore() {
        return highScore;
    }

    @Override
    public int getLevel() {
        return level;
    }

    @Override
    public STATUS getStatus() {
        return status;
    }

    @Override
    public void startGame() {
        curScore = 0;
        level = 1;
        status = STATUS.IN_PROGRESS;
        board.init(level + 1, 2, 2);
        notifyObservers();
    }

    @Override
    public void endGame() {
        status = STATUS.END_GAME;
        if (curScore > highScore) {
            highScore = curScore;
        }
        notifyObservers();
    }

    private void levelUp() {
        level++;
        board.init(level + 1, 2, 2);
        notifyObservers();
    }

    @Override
    public void moveUp() {
        handleMove(-1, 0);
    }

    @Override
    public void moveDown() {
        handleMove(1, 0);
    }

    @Override
    public void moveLeft() {
        handleMove(0, -1);
    }

    @Override
    public void moveRight() {
        handleMove(0, 1);
    }

    private void handleMove(int drow, int dcol) {
        if (status != STATUS.IN_PROGRESS) {
            return;
        }

        CollisionResult result = board.moveHero(drow, dcol);

        if (result != null) {
            curScore += result.getPoints();

            if (result.getResults() == CollisionResult.Result.GAME_OVER) {
                endGame();
                return;
            } else if (result.getResults() == CollisionResult.Result.NEXT_LEVEL) {
                levelUp();
                return;
            }
        }

        notifyObservers();
    }

    @Override
    public void addObserver(Observer o) {
        if (o != null && !observers.contains(o)) {
            observers.add(o);
        }
    }

    public void removeObserver(Observer o) {
        observers.remove(o);
    }

    private void notifyObservers() {
        List<Observer> copy = new ArrayList<>(observers);
        for (Observer o : copy) {
            o.update();
        }
    }
}