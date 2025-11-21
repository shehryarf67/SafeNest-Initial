package sn.safenest.ui.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import sn.safenest.model.Device;
import sn.safenest.service.DeviceService;
import sn.safenest.service.ServiceRegistry;
import sn.safenest.service.SystemStatusService;

public class DashboardController {

    @FXML
    private Label systemStatusLabel;

    @FXML
    private Label deviceCountLabel;

    @FXML
    private Label onlineCountLabel;

    @FXML
    private Label offlineCountLabel;

    @FXML
    private Label activeAlertsLabel;

    @FXML
    private Label recentAlertLabel;

    @FXML
    private TableView<?> recentEventsTable;

    @FXML
    private TableColumn<?, ?> timeColumn;

    @FXML
    private TableColumn<?, ?> typeColumn;

    @FXML
    private TableColumn<?, ?> sourceColumn;

    @FXML
    private TableColumn<?, ?> detailColumn;

    private final DeviceService deviceService = ServiceRegistry.getDeviceService();
    private final SystemStatusService systemStatusService = ServiceRegistry.getSystemStatusService();

    @FXML
    private void initialize() {
        // System status from service (not hard-coded)
        updateSystemStatusLabel();

        // Device stats
        long total = deviceService.getAllDevices().size();
        long online = deviceService.countOnlineDevices();
        long offline = deviceService.countOfflineDevices();

        deviceCountLabel.setText("Total devices: " + total);
        onlineCountLabel.setText("Online: " + online);
        offlineCountLabel.setText("Offline: " + offline);

        // Alerts summary (still dummy)
        activeAlertsLabel.setText("Active alerts: 1");
        recentAlertLabel.setText("Last alert: Motion detected in Living Room");

        // Later: populate recentEventsTable with real events
    }

    private void updateSystemStatusLabel() {
        systemStatusLabel.setText(systemStatusService.getStatusText());
    }

    @FXML
    private void onArmSystem() {
        systemStatusService.armSystem();
        updateSystemStatusLabel();
    }

    @FXML
    private void onDisarmSystem() {
        systemStatusService.disarmSystem();
        updateSystemStatusLabel();
    }
}
