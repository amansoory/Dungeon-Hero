package com.comp301.a08dungeon.view;

import com.comp301.a08dungeon.controller.Controller;
import com.comp301.a08dungeon.model.Model;
import com.comp301.a08dungeon.model.board.Posn;
import com.comp301.a08dungeon.model.pieces.*;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.*;

public class GameView implements FXComponent {
    private final Controller controller;
    private final Model model;
    private final boolean isDarkMode;

    public GameView(Controller controller, Model model, boolean isDarkMode) {
        this.controller = controller;
        this.model = model;
        this.isDarkMode = isDarkMode;
    }

    @Override
    public Parent render() {
        BorderPane root = new BorderPane();
        GridPane grid = new GridPane();

        int width = model.getWidth();
        int height = model.getHeight();

        for (int r = 0; r < height; r++) {
            for (int c = 0; c < width; c++) {
                Piece p = model.get(new Posn(r, c));
                Label tile = new Label(getSymbol(p));
                tile.setPrefSize(40, 40);
                tile.setAlignment(Pos.CENTER);
                tile.setStyle(getTileStyle(p));
                grid.add(tile, c, r);
            }
        }

        grid.setAlignment(Pos.CENTER);
        root.setCenter(grid);

        Label scoreLabel = new Label("Score: " + model.getCurScore());
        scoreLabel.setStyle(isDarkMode ? "-fx-font-size: 20px; -fx-text-fill: white;" : "-fx-font-size: 20px; -fx-text-fill: black;");
        BorderPane.setAlignment(scoreLabel, Pos.CENTER);
        root.setTop(scoreLabel);

        // D-Pad button layout
        VBox dpad = new VBox(10);
        HBox middleRow = new HBox(10);

        Button up    = createStyledButton("↑", () -> controller.moveUp());
        Button down  = createStyledButton("↓", () -> controller.moveDown());
        Button left  = createStyledButton("←", () -> controller.moveLeft());
        Button right = createStyledButton("→", () -> controller.moveRight());

        middleRow.getChildren().addAll(left, right);
        middleRow.setAlignment(Pos.CENTER);

        dpad.getChildren().addAll(up, middleRow, down);
        dpad.setAlignment(Pos.CENTER);
        dpad.setPadding(new Insets(15));

        root.setBottom(dpad);

        return root;
    }

    private Button createStyledButton(String text, Runnable action) {
        Button btn = new Button(text);
        btn.setStyle("-fx-font-size: 18px; -fx-padding: 10px 15px; -fx-background-color: #3a3a3a; -fx-text-fill: white;");
        btn.setOnMouseEntered(e -> btn.setStyle("-fx-font-size: 18px; -fx-padding: 10px 15px; -fx-background-color: #666; -fx-text-fill: white;"));
        btn.setOnMouseExited(e -> btn.setStyle("-fx-font-size: 18px; -fx-padding: 10px 15px; -fx-background-color: #3a3a3a; -fx-text-fill: white;"));
        btn.setOnAction(e -> action.run());
        return btn;
    }

    private String getSymbol(Piece p) {
        if (p == null) {
            return ".";
        } else if (p instanceof Hero) {
            return "H";
        } else if (p instanceof Wall) {
            return "#";
        } else if (p instanceof Enemy) {
            return "E";
        } else if (p instanceof Treasure) {
            return "$";
        } else if (p instanceof Exit) {
            return "X";
        } else {
            return "?";
        }
    }

    private String getTileStyle(Piece p) {
        String color;

        if (p == null) {
            color = isDarkMode ? "white" : "black";
        } else if (p instanceof Hero) {
            color = "gold";
        } else if (p instanceof Wall) {
            color = "gray";
        } else if (p instanceof Enemy) {
            color = "red";
        } else if (p instanceof Treasure) {
            color = "green";
        } else if (p instanceof Exit) {
            color = "blue";
        } else {
            color = "white";
        }

        return "-fx-border-color: gray; -fx-font-size: 20px; -fx-text-fill: " + color + ";";
    }
}