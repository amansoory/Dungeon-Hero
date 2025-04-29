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
        title.setStyle("-fx-font-size: 30px; -fx-text-fill: white;");

        Label lastScore = new Label("Last Score: " + model.getCurScore());
        lastScore.setStyle("-fx-font-size: 20px; -fx-text-fill: white;");

        Button startButton = new Button("Start Game");
        startButton.setOnAction(e -> controller.startGame());

        ToggleButton toggleTheme = new ToggleButton("Switch Mode");
        toggleTheme.setOnAction(e -> view.toggleMode());

        root.getChildren().addAll(title, lastScore, startButton, toggleTheme);
        return root;
    }
}
