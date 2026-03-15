package com.comp301.a08dungeon.view;

import com.comp301.a08dungeon.controller.Controller;
import com.comp301.a08dungeon.model.Model;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ToggleButton;
import javafx.scene.layout.VBox;
import javafx.geometry.Pos;

public class TitleScreenView implements FXComponent {
    private final Controller controller;
    private final Model model;
    private final View view;

    public TitleScreenView(Controller controller, Model model, View view) {
        this.controller = controller;
        this.model = model;
        this.view = view;
    }

    @Override
    public Parent render() {
        VBox root = new VBox(20);
        root.setAlignment(Pos.CENTER);

        Label title = new Label("Arman's Dungeon Crawler");
        title.setStyle(
                "-fx-font-family: 'Georgia';" +
                        "-fx-font-size: 40px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: darkred;" +
                        "-fx-effect: dropshadow(one-pass-box, black, 5, 0.0, 2, 2);"
        );

        Label lastScore = new Label("Last Score: " + model.getCurScore());
        lastScore.setStyle(
                "-fx-font-family: 'Georgia';" +
                        "-fx-font-size: 24px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: darkred;"
        );

        Button startButton = new Button("Start Game");
        startButton.setStyle("-fx-font-size: 18px; -fx-background-color: #2e7d32; -fx-text-fill: white; -fx-background-radius: 10;");
        startButton.setOnMouseEntered(e -> startButton.setStyle("-fx-font-size: 18px; -fx-background-color: #388e3c; -fx-text-fill: white; -fx-background-radius: 10;"));
        startButton.setOnMouseExited(e -> startButton.setStyle("-fx-font-size: 18px; -fx-background-color: #2e7d32; -fx-text-fill: white; -fx-background-radius: 10;"));
        startButton.setOnAction(e -> controller.startGame());

        ToggleButton toggleTheme = new ToggleButton("Switch Mode");
        toggleTheme.setStyle("-fx-font-size: 16px; -fx-background-color: #3a3a3a; -fx-text-fill: white; -fx-background-radius: 10;");
        toggleTheme.setOnMouseEntered(e -> toggleTheme.setStyle("-fx-font-size: 16px; -fx-background-color: #666666; -fx-text-fill: white; -fx-background-radius: 10;"));
        toggleTheme.setOnMouseExited(e -> toggleTheme.setStyle("-fx-font-size: 16px; -fx-background-color: #3a3a3a; -fx-text-fill: white; -fx-background-radius: 10;"));
        toggleTheme.setOnAction(e -> view.toggleMode());

        root.getChildren().addAll(title, lastScore, startButton, toggleTheme);

        return root;
    }
}
