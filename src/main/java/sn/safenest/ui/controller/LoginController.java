package sn.safenest.ui.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import sn.safenest.model.User;
import sn.safenest.service.AuthService;
import sn.safenest.service.AuthenticationException;
import sn.safenest.service.ServiceRegistry;

public class LoginController {

    @FXML
    private TextField emailField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label errorLabel;

    // Get AuthService from our registry
    private final AuthService authService = ServiceRegistry.getAuthService();

    @FXML
    private void onLoginClicked(ActionEvent event) {
        String email = emailField.getText();
        String password = passwordField.getText();
        errorLabel.setText("");

        try {
            // Use the business layer now
            User user = authService.authenticate(email, password);

            // Load the main User window
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/fxml/UserMainView.fxml")
            );
            Scene scene = new Scene(loader.load());

            // Get the controller and pass the logged-in user
            UserMainController mainController = loader.getController();
            mainController.setLoggedInUser(user);

            Stage mainStage = new Stage();
            mainStage.setTitle("SafeNest - Homeowner");
            mainStage.setScene(scene);
            mainStage.setMaximized(true);
            mainStage.show();

            // Close login
            Stage loginStage = (Stage) emailField.getScene().getWindow();
            loginStage.close();

        } catch (AuthenticationException ex) {
            errorLabel.setText(ex.getMessage());
        } catch (Exception ex) {
            ex.printStackTrace();
            errorLabel.setText("Failed to open main window.");
        }
    }
}
