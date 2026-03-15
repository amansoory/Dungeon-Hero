package com.comp301.a08dungeon.model.pieces;

public class Enemy extends APiece implements MovablePiece {
  public Enemy() {
    super("Enemy", "default");
  }

  @Override
  public CollisionResult collide(Piece other) {
    if (other == null) {
      return new CollisionResult(0, CollisionResult.Result.CONTINUE);
    }
    if (other instanceof Wall || other instanceof Exit) {
      throw new IllegalArgumentException("Enemy cannot collide with Wall or Exit");
    }
    if (other instanceof Treasure) {
      return new CollisionResult(0, CollisionResult.Result.CONTINUE);
    }
    if (other instanceof Hero) {
      return new CollisionResult(0, CollisionResult.Result.GAME_OVER);
    }
    throw new IllegalArgumentException("Enemy collided with unknown piece");
  }
}
