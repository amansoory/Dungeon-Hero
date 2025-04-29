// GameView.java
package com.comp301.a08dungeon.view;

import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;

public class GameView implements FXComponent {
    private final FXComponent boardComponent;
    private final Label scoreLabel;

    public GameView(FXComponent boardComponent) {
        this.boardComponent = boardComponent;
        this.scoreLabel = new Label("Score: 0");
    }

    @Override
    public Parent render() {
        StackPane root = new StackPane();
        root.getChildren().addAll(boardComponent.render(), scoreLabel);
        return root;
    }
}
