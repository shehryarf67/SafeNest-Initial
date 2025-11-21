module com.example.sda {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.bootstrapfx.core;
    requires eu.hansolo.tilesfx;
    requires com.almasb.fxgl.all;

    // FXML controllers (LoginController etc.)
    opens sn.safenest.ui.controller to javafx.fxml;

    // Your JavaFX Application class (SafeNestApp)
    exports sn.safenest.app;
}
