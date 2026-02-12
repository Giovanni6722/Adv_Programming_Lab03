module org.gp.csc311_gui_baics {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.gp.csc311_gui_baics to javafx.fxml;
    exports org.gp.csc311_gui_baics;
}