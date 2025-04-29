package com.comp301.a08dungeon.view;

import com.comp301.a08dungeon.controller.Controller;
import com.comp301.a08dungeon.model.Model;
import com.comp301.a08dungeon.model.Observer;
import javafx.scene.Parent;
import javafx.stage.Stage;
import javafx.scene.Scene;

public class View implements FXComponent, Observer {
  private final Controller controller;
  private final Model model;
  private final Stage stage;
  private boolean isDarkMode = true; // default to dark mode

  public View(Controller controller, Model model, Stage stage) {
    this.controller = controller;
    this.model = model;
    this.stage = stage;
  }

  @Override
  public Parent render() {
    if (model.getStatus() == Model.STATUS.END_GAME) {
      return new TitleScreenView(controller, model, this).render();
    } else {
      return new GameView(controller, model, isDarkMode).render();
    }
  }

  @Override
  public void update() {
    Parent root = render();
    Scene scene = new Scene(root, 600, 600);

    scene.getStylesheets().clear();
    scene.getStylesheets().add("dungeon.css");

    if (isDarkMode) {
      root.setStyle("-fx-background-color: #1e1e1e;");
    } else {
      root.setStyle("-fx-background-color: #ffffff;");
    }

    stage.setScene(scene);
  }

  public void toggleMode() {
    isDarkMode = !isDarkMode;
    update();
  }
}
