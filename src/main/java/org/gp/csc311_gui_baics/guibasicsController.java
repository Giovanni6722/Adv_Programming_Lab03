package org.gp.csc311_gui_baics;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class guibasicsController {
    @FXML
    private Label welcomeText;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }
}
