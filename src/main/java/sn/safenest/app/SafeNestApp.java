package sn.safenest.app;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class SafeNestApp extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        // Load the Login FXML
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/fxml/LoginView.fxml")
        );

        Scene scene = new Scene(loader.load());
        primaryStage.setTitle("SafeNest - Login");
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);  // this starts JavaFX and calls start(...)
    }
}
