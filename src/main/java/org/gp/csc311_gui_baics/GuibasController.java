package org.gp.csc311_gui_baics;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

public class GuibasController
{

    @FXML
    private Label label;
    @FXML private Button button;

    @FXML
    protected void onButtonClick()
    {
        label.setText("That's my name! hooray!");

        Pane root = (Pane) button.getParent();

        if (root.lookup("#nextBtn") != null) return;

        Button newButton = new Button("omg now click me next!");
        newButton.setId("nextBtn");
        newButton.setLayoutX(210);
        newButton.setLayoutY(300);

        newButton.setOnAction(event ->
        {

            String url = "https://media.tenor.com/9CPnifxqLpwAAAAe/sybau.png";
            Image img = new Image(url, false);

            if (img.isError())
            {
                System.out.println("Image load failed: " + img.getException());
                label.setText("Image failed to load");
                return;
            }

            ImageView iv = new ImageView(img);
            iv.setId("coolImg");
            iv.setLayoutX(20);      // definitely visible
            iv.setLayoutY(20);
            iv.setFitWidth(220);
            iv.setPreserveRatio(true);

            root.getChildren().add(iv);
            iv.toFront();

            System.out.println("Image shown. w=" + img.getWidth() + " h=" + img.getHeight());
        });


        root.getChildren().add(newButton);
    }
}
