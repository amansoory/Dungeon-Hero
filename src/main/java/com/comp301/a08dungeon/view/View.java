package com.comp301.a08dungeon.view;

import com.comp301.a08dungeon.controller.Controller;
import com.comp301.a08dungeon.model.Model;
import com.comp301.a08dungeon.model.;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class View implements FXComponent, com.comp301.a08dungeon.model.Observer {
  private final Controller controller;
  private final Model model;
  private final Stage stage;
  private final int width;
  private final int height;
  private final TitleScreenView titleView;
  private final GameView gameView;

  public View(Controller controller, Model model, Stage stage, int width, int height) {
    this.controller = controller;
    this.model = model;
    this.stage = stage;
    this.width = width;
    this.height = height;
    this.titleView = new TitleScreenView();
    this.gameView = new GameView();
  }

  @Override
  public Parent render() {
    if (model.getStatus() == STATUS.END_GAME) {
      return titleView.render();
    } else {
      return gameView.render();
    }
  }

  @Override
  public void update() {
    Scene scene = new Scene(render(), width, height);
    scene.getStylesheets().add("dungeon.css");
    stage.setScene(scene);
  }

  private class TitleScreenView implements FXComponent {
    @Override
    public Parent render() {
      VBox root = new VBox(10);
      root.setStyle("-fx-alignment:center; -fx-padding:20");
      Label title = new Label("Dungeon Crawler");
      title.setStyle("-fx-font-size:24px; -fx-font-weight:bold;");
      Label highScore = new Label("High Score: " + model.getHighScore());
      Label lastScore = new Label("Last Score: " + model.getCurScore());
      Button startBtn = new Button("Start Game");
      startBtn.setOnAction(e -> controller.startGame());
      root.getChildren().addAll(title, highScore, lastScore, startBtn);
      return root;
    }
  }

  private class GameView implements FXComponent {
    @Override
    public Parent render() {
      BorderPane root = new BorderPane();
      root.setCenter(new Label("Game In Progress"));
      Label scoreLabel = new Label("Score: " + model.getCurScore());
      root.setTop(scoreLabel);
      HBox controls = new HBox(10);
      Button up = new Button("Up");    up.setOnAction(e -> controller.moveUp());
      Button down = new Button("Down");down.setOnAction(e -> controller.moveDown());
      Button left = new Button("Left");left.setOnAction(e -> controller.moveLeft());
      Button right = new Button("Right");right.setOnAction(e -> controller.moveRight());
      controls.getChildren().addAll(up, down, left, right);
      root.setBottom(controls);
      return root;
    }
  }
}
