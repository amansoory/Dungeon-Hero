package com.comp301.a08dungeon.model.pieces;

public class Hero extends APiece implements MovablePiece {
  public Hero() {
    super("Hero", "default");
  }

  @Override
  public CollisionResult collide(Piece other) {
    if (other == null) {
      return new CollisionResult(0, CollisionResult.Result.CONTINUE);
    }
    if (other instanceof Wall) {
      throw new IllegalArgumentException("Hero cannot collide with Wall");
    }
    if (other instanceof Treasure) {
      Treasure t = (Treasure) other;
      return new CollisionResult(t.getValue(), CollisionResult.Result.CONTINUE);
    }
    if (other instanceof Enemy) {
      return new CollisionResult(0, CollisionResult.Result.GAME_OVER);
    }
    if (other instanceof Exit) {
      return new CollisionResult(0, CollisionResult.Result.NEXT_LEVEL);
    }
    throw new IllegalArgumentException("Hero collided with unknown piece");
  }
}
