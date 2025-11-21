package sn.safenest.ui.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import sn.safenest.model.User;

import java.io.IOException;

public class UserMainController {

    // Top bar
    @FXML
    private Label currentUserLabel;

    @FXML
    private Button logoutButton;

    // Navigation buttons
    @FXML
    private Button dashboardButton;

    @FXML
    private Button devicesButton;

    @FXML
    private Button alertsButton;

    @FXML
    private Button schedulesButton;

    @FXML
    private Button historyButton;

    // Center content area
    @FXML
    private StackPane contentArea;

    private User loggedInUser;

    @FXML
    private void initialize() {
        // Load dashboard by default when main window opens
        loadDashboardView();
    }

    public void setLoggedInUser(User user) {
        this.loggedInUser = user;
        if (currentUserLabel != null && user != null) {
            currentUserLabel.setText("Logged in as: " + user.getEmail());
        }
    }

    @FXML
    private void onLogoutClicked(javafx.event.ActionEvent event) {
        System.out.println("Logout clicked (not implemented yet).");
        // Later: close this stage and reopen login.
    }

    @FXML
    private void onDashboardClicked(javafx.event.ActionEvent event) {
        loadDashboardView();
    }

    @FXML
    private void onDevicesClicked(javafx.event.ActionEvent event) {
        loadDevicesView();
    }

    @FXML
    private void onAlertsClicked(javafx.event.ActionEvent event) {
        loadAlertsView();
    }

    @FXML
    private void onSchedulesClicked(javafx.event.ActionEvent event) {
        setContentPlaceholder("Schedules view (placeholder)");
    }

    @FXML
    private void onHistoryClicked(javafx.event.ActionEvent event) {
        setContentPlaceholder("History / Logs view (placeholder)");
    }

    private void loadDashboardView() {
        try {
            contentArea.getChildren().clear();
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/fxml/DashboardView.fxml")
            );
            contentArea.getChildren().add(loader.load());
        } catch (IOException e) {
            e.printStackTrace();
            setContentPlaceholder("Failed to load Dashboard.");
        }
    }

    private void loadDevicesView() {
        try {
            contentArea.getChildren().clear();
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/fxml/DevicesView.fxml")
            );
            contentArea.getChildren().add(loader.load());
        } catch (IOException e) {
            e.printStackTrace();
            setContentPlaceholder("Failed to load Devices view.");
        }
    }

    private void loadAlertsView() {
        try {
            contentArea.getChildren().clear();
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/fxml/AlertsView.fxml")
            );
            contentArea.getChildren().add(loader.load());
        } catch (IOException e) {
            e.printStackTrace();
            setContentPlaceholder("Failed to load Alerts view.");
        }
    }

    private void setContentPlaceholder(String text) {
        contentArea.getChildren().clear();
        Label label = new Label(text);
        label.setStyle("-fx-font-size: 16px;");
        contentArea.getChildren().add(label);
    }
}
