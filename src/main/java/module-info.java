module com.fictionaloctotrain.app {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.fictionaloctotrain.app.controller to javafx.fxml;

    exports com.fictionaloctotrain.app;
}
