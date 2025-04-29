package com.comp301.a08dungeon.view;

import javafx.scene.Parent;
import javafx.scene.layout.Pane;

public class DummyFXComponent implements FXComponent {
    public DummyFXComponent() {}

    @Override
    public Parent render() {
        return new Pane();
    }
}
