package com.comp301.a08dungeon.view;

import com.comp301.a08dungeon.controller.Controller;
import com.comp301.a08dungeon.model.Model;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class TitleScreenView implements FXComponent {
    private final Controller controller;
    private final Model model;

    public TitleScreenView(Controller controller, Model model) {
        this.controller = controller;
        this.model = model;
    }

    @Override
    public Parent render() {
        VBox root = new VBox(10);
        root.setStyle("-fx-alignment:center; -fx-padding:20");
        Label title     = new Label("Dungeon Crawler");
        title.setStyle("-fx-font-size:24px; -fx-font-weight:bold;");
        Label highScore = new Label("High Score: " + model.getHighScore());
        Label lastScore = new Label("Last Score: " + model.getCurScore());
        Button startBtn = new Button("Start Game");
        startBtn.setOnAction(e -> controller.startGame());
        root.getChildren().addAll(title, highScore, lastScore, startBtn);
        return root;
    }
}
