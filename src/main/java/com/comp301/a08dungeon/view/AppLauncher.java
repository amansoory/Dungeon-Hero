package com.comp301.a08dungeon.view;

import com.comp301.a08dungeon.controller.Controller;
import com.comp301.a08dungeon.controller.ControllerImpl;
import com.comp301.a08dungeon.model.Model;
import com.comp301.a08dungeon.model.ModelImpl;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;


public class AppLauncher extends Application {
    private static final int WIDTH  = 600;
    private static final int HEIGHT = 400;

    @Override
    public void start(Stage stage) {
        stage.setTitle("Arman's Dungeon Crawler");

        // MVC setup
        Model model = new ModelImpl(WIDTH, HEIGHT);
        Controller controller = new ControllerImpl(model);
        View view = new View(controller, model, stage, WIDTH, HEIGHT);
        model.addObserver(view);

        // initial scene
        Scene scene = new Scene(view.render(), WIDTH, HEIGHT);
        scene.getStylesheets().add("dungeon.css");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}