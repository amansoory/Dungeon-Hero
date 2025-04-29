package com.comp301.a08dungeon.view;

import com.comp301.a08dungeon.controller.Controller;
import com.comp301.a08dungeon.model.Model;
import com.comp301.a08dungeon.model.Observer;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class View implements FXComponent, Observer {
  private final Controller controller;
  private final Model model;
  private final Stage stage;
  private final int width;
  private final int height;

  public View(Controller controller, Model model, Stage stage, int width, int height) {
    this.controller = controller;
    this.model = model;
    this.stage = stage;
    this.width = width;
    this.height = height;
  }

  @Override
  public Parent render() {
    StackPane root = new StackPane();
    root.getChildren().add(new Label("Hello, World"));

    root.addEventHandler(KeyEvent.KEY_PRESSED, e -> {
      KeyCode code = e.getCode();
      if (code == KeyCode.UP) {
        controller.moveUp();
      } else if (code == KeyCode.DOWN) {
        controller.moveDown();
      } else if (code == KeyCode.LEFT) {
        controller.moveLeft();
      } else if (code == KeyCode.RIGHT) {
        controller.moveRight();
      } else if (code == KeyCode.ENTER) {
        controller.startGame();
      }
    });
    root.setFocusTraversable(true);
    return root;
  }

  @Override
  public void update() {
    Scene scene = new Scene(render(), width, height);
    scene.getStylesheets().add("dungeon.css");
    stage.setScene(scene);
  }
}
