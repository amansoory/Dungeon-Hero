package com.comp301.a08dungeon.view;

import com.comp301.a08dungeon.controller.Controller;
import com.comp301.a08dungeon.model.Model;
import com.comp301.a08dungeon.model.board.Posn;
import com.comp301.a08dungeon.model.pieces.Piece;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;

public class GameView implements FXComponent {
    private final Controller controller;
    private final Model model;

    public GameView(Controller controller, Model model) {
        this.controller = controller;
        this.model = model;
    }

    @Override
    public Parent render() {
        BorderPane root = new BorderPane();
        GridPane grid = new GridPane();
        for (int r = 0; r < model.getHeight(); r++) {
            for (int c = 0; c < model.getWidth(); c++) {
                Piece p = model.get(new Posn(r, c));
                String imagePath = (p == null
                        ? "/images/floor.png"
                        : "/images/" + p.getResourcePath());
                ImageView iv = new ImageView(
                        new Image(getClass().getResourceAsStream(imagePath))
                );
                iv.setFitWidth(32);
                iv.setFitHeight(32);
                grid.add(iv, c, r);
            }
        }
        root.setCenter(grid);

        Label scoreLabel = new Label("Score: " + model.getCurScore());
        root.setTop(scoreLabel);

        HBox controls = new HBox(10);
        Button up    = new Button("Up");    up.setOnAction(e -> controller.moveUp());
        Button down  = new Button("Down");  down.setOnAction(e -> controller.moveDown());
        Button left  = new Button("Left");  left.setOnAction(e -> controller.moveLeft());
        Button right = new Button("Right"); right.setOnAction(e -> controller.moveRight());
        controls.getChildren().addAll(up, down, left, right);
        root.setBottom(controls);

        return root;
    }
}
