package com.comp301.a08dungeon.view;

import com.comp301.a08dungeon.model.Model;
import com.comp301.a08dungeon.model.ModelImpl;
import com.comp301.a08dungeon.controller.Controller;
import com.comp301.a08dungeon.controller.ControllerImpl;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class AppLauncher extends Application {
    @Override
    public void start(Stage stage) {
        stage.setTitle("Arman's Dungeon Crawler");

        Model model = new ModelImpl(5, 5); // <-- safe 5x5 board
        Controller controller = new ControllerImpl(model);
        View view = new View(controller, model, stage);
        model.addObserver(view);

        Scene scene = new Scene(view.render(), 600, 600);
        scene.getStylesheets().add("dungeon.css");
        stage.setScene(scene);
        stage.show();
    }
}
