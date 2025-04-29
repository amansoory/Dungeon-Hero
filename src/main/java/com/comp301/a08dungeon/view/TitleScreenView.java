package com.comp301.a08dungeon.view;

import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class TitleScreenView implements FXComponent {
    private final Runnable onStart;

    public TitleScreenView(Runnable onStart) {
        this.onStart = onStart;
    }

    @Override
    public Parent render() {
        VBox root = new VBox(10);
        root.setStyle("-fx-alignment: center; -fx-padding: 20");
        Label title = new Label("Dungeon Crawler");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");
        Button start = new Button("Start Game");
        start.setOnAction(e -> onStart.run());
        root.getChildren().addAll(title, start);
        return root;
    }
}
