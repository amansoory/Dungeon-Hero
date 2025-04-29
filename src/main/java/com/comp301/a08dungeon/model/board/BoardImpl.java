package com.comp301.a08dungeon.model.board;

import com.comp301.a08dungeon.model.pieces.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class BoardImpl implements Board {
  private final Piece[][] board;
  private final int width;
  private final int height;
  private final Random rand;
  private Hero hero;
  private List<Enemy> enemies;

  public BoardImpl(int width, int height) {
    this.width = width;
    this.height = height;
    this.board = new Piece[height][width];
    this.rand = new Random();
    this.enemies = new ArrayList<>();
  }

  public BoardImpl(Piece[][] board) {
    this.height = board.length;
    this.width = board[0].length;
    this.board = board;
    this.rand = new Random();
    this.enemies = new ArrayList<>();

    for (int r = 0; r < height; r++) {
      for (int c = 0; c < width; c++) {
        Piece piece = board[r][c];
        if (piece instanceof Hero) {
          hero = (Hero) piece;
        } else if (piece instanceof Enemy) {
          enemies.add((Enemy) piece);
        }
      }
    }
  }

  @Override
  public void init(int numEnemies, int numTreasures, int numWalls) {
    clearBoard();
    enemies.clear();

    int totalPieces = 1 + 1 + numEnemies + numTreasures + numWalls;
    if (totalPieces > width * height) {
      throw new IllegalArgumentException("Not enough space");
    }

    hero = new Hero();
    placeRandomly(hero);
    placeRandomly(new Exit());

    for (int i = 0; i < numWalls; i++) {
      placeRandomly(new Wall());
    }
    for (int i = 0; i < numTreasures; i++) {
      placeRandomly(new Treasure());
    }
    for (int i = 0; i < numEnemies; i++) {
      Enemy enemy = new Enemy();
      placeRandomly(enemy);
      enemies.add(enemy);
    }
  }

  @Override
  public int getWidth() {
    return width;
  }

  @Override
  public int getHeight() {
    return height;
  }

  @Override
  public Piece get(Posn posn) {
    return board[posn.getRow()][posn.getCol()];
  }

  @Override
  public void set(Piece p, Posn newPos) {
    if (!isValidMove(newPos.getRow(), newPos.getCol())) {
      throw new IllegalArgumentException("Out of bounds");
    }
    board[newPos.getRow()][newPos.getCol()] = p;
    p.setPosn(newPos);

    if (p instanceof Hero) {
      hero = (Hero) p;
    }
    if (p instanceof Enemy && !enemies.contains(p)) {
      enemies.add((Enemy) p);
    }
  }

  @Override
  public CollisionResult moveHero(int drow, int dcol) {
    if (hero == null) {
      throw new IllegalStateException("Hero not placed");
    }

    int currentRow = hero.getPosn().getRow();
    int currentCol = hero.getPosn().getCol();
    int newRow = currentRow + drow;
    int newCol = currentCol + dcol;

    if (!isValidMove(newRow, newCol)) {
      return new CollisionResult(0, CollisionResult.Result.CONTINUE);
    }

    Piece destination = board[newRow][newCol];
    if (destination instanceof Wall) {
      return new CollisionResult(0, CollisionResult.Result.CONTINUE);
    }

    CollisionResult heroCollision = hero.collide(destination);

    if (destination instanceof Treasure
            || destination instanceof Exit
            || destination instanceof Enemy) {
      board[newRow][newCol] = null;
      destination.setPosn(null);
    }

    board[currentRow][currentCol] = null;
    board[newRow][newCol] = hero;
    hero.setPosn(new Posn(newRow, newCol));

    int points = heroCollision.getPoints();
    CollisionResult.Result result = heroCollision.getResults();

    if (result == CollisionResult.Result.NEXT_LEVEL) {
      return new CollisionResult(points, CollisionResult.Result.NEXT_LEVEL);
    }

    if (result == CollisionResult.Result.GAME_OVER) {
      return new CollisionResult(points, CollisionResult.Result.GAME_OVER);
    }

    boolean heroDied = moveEnemies();

    if (heroDied) {
      return new CollisionResult(points, CollisionResult.Result.GAME_OVER);
    }

    return new CollisionResult(points, CollisionResult.Result.CONTINUE);
  }

  private void clearBoard() {
    for (int r = 0; r < height; r++) {
      for (int c = 0; c < width; c++) {
        board[r][c] = null;
      }
    }
  }

  private void placeRandomly(Piece piece) {
    while (true) {
      int row = rand.nextInt(height);
      int col = rand.nextInt(width);
      if (board[row][col] == null) {
        board[row][col] = piece;
        piece.setPosn(new Posn(row, col));
        return;
      }
    }
  }

  private boolean isValidMove(int row, int col) {
    return row >= 0 && col >= 0 && row < height && col < width;
  }

  private boolean moveEnemies() {
    for (Enemy enemy : enemies) {
      int[] drows = {-1, 1, 0, 0};
      int[] dcols = {0, 0, -1, 1};

      int currentRow = enemy.getPosn().getRow();
      int currentCol = enemy.getPosn().getCol();

      List<Integer> directions = List.of(0, 1, 2, 3);
      List<Integer> shuffled = new ArrayList<>(directions);
      java.util.Collections.shuffle(shuffled, rand);

      for (int dir : shuffled) {
        int newRow = currentRow + drows[dir];
        int newCol = currentCol + dcols[dir];

        if (isValidMove(newRow, newCol)) {
          Piece target = board[newRow][newCol];

          if (target instanceof Wall || target instanceof Exit || target instanceof Enemy) {
            continue;
          }

          if (target instanceof Hero) {
            return true;
          }

          board[currentRow][currentCol] = null;
          board[newRow][newCol] = enemy;
          enemy.setPosn(new Posn(newRow, newCol));
          break;
        }
      }
    }
    return false;
  }
}
