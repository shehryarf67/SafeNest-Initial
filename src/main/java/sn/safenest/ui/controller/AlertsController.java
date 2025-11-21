package sn.safenest.ui.controller;

import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import sn.safenest.model.Alert;
import sn.safenest.service.AlertService;
import sn.safenest.service.ServiceRegistry;

import java.time.format.DateTimeFormatter;

public class AlertsController {

    @FXML
    private TableView<Alert> alertsTable;

    @FXML
    private TableColumn<Alert, String> timeColumn;

    @FXML
    private TableColumn<Alert, String> sourceColumn;

    @FXML
    private TableColumn<Alert, String> messageColumn;

    @FXML
    private TableColumn<Alert, String> severityColumn;

    @FXML
    private TableColumn<Alert, String> statusColumn;

    @FXML
    private Button ackSelectedButton;

    @FXML
    private Button ackAllButton;

    @FXML
    private Label infoLabel;

    private final AlertService alertService = ServiceRegistry.getAlertService();
    private final ObservableList<Alert> alerts = FXCollections.observableArrayList();

    private final DateTimeFormatter timeFormatter =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    @FXML
    private void initialize() {
        timeColumn.setCellValueFactory(cellData ->
                new ReadOnlyObjectWrapper<>(
                        cellData.getValue().getTimestamp().format(timeFormatter)));

        sourceColumn.setCellValueFactory(cellData ->
                new SimpleStringProperty(cellData.getValue().getSource()));

        messageColumn.setCellValueFactory(cellData ->
                new SimpleStringProperty(cellData.getValue().getMessage()));

        severityColumn.setCellValueFactory(cellData ->
                new SimpleStringProperty(cellData.getValue().getSeverity().name()));

        statusColumn.setCellValueFactory(cellData ->
                new SimpleStringProperty(
                        cellData.getValue().isAcknowledged() ? "ACKNOWLEDGED" : "ACTIVE"));

        refreshTable();

        alertsTable.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, newSel) -> {
            ackSelectedButton.setDisable(newSel == null || newSel.isAcknowledged());
        });

        ackSelectedButton.setDisable(true);
    }

    private void refreshTable() {
        // you can switch between all alerts vs active only:
        alerts.setAll(alertService.getAllAlerts());
        alertsTable.setItems(alerts);
    }

    @FXML
    private void onAcknowledgeSelected() {
        Alert selected = alertsTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            infoLabel.setText("No alert selected.");
            return;
        }

        alertService.acknowledgeAlert(selected.getId());
        refreshTable();
        infoLabel.setText("Acknowledged alert ID " + selected.getId() + ".");
    }

    @FXML
    private void onAcknowledgeAll() {
        alertService.acknowledgeAll();
        refreshTable();
        infoLabel.setText("All active alerts acknowledged.");
    }
}
