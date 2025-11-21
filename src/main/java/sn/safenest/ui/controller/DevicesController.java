package sn.safenest.ui.controller;

import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.stage.Modality;
import javafx.stage.Stage;
import sn.safenest.model.Device;
import sn.safenest.service.DeviceService;
import sn.safenest.service.ServiceRegistry;

import java.io.IOException;

public class DevicesController {

    @FXML
    private TableView<Device> deviceTable;

    @FXML
    private TableColumn<Device, Number> idColumn;

    @FXML
    private TableColumn<Device, String> nameColumn;

    @FXML
    private TableColumn<Device, String> typeColumn;

    @FXML
    private TableColumn<Device, String> locationColumn;

    @FXML
    private TableColumn<Device, String> statusColumn;

    @FXML
    private Button addButton;

    @FXML
    private Button editButton;

    @FXML
    private Button removeButton;

    @FXML
    private Label infoLabel;

    private final DeviceService deviceService = ServiceRegistry.getDeviceService();
    private final ObservableList<Device> devices = FXCollections.observableArrayList();

    @FXML
    private void initialize() {
        // column bindings
        idColumn.setCellValueFactory(cellData ->
                new ReadOnlyObjectWrapper<Number>(cellData.getValue().getId()));
        nameColumn.setCellValueFactory(cellData ->
                new SimpleStringProperty(cellData.getValue().getName()));
        typeColumn.setCellValueFactory(cellData ->
                new SimpleStringProperty(cellData.getValue().getType()));
        locationColumn.setCellValueFactory(cellData ->
                new SimpleStringProperty(cellData.getValue().getLocation()));
        statusColumn.setCellValueFactory(cellData ->
                new SimpleStringProperty(cellData.getValue().getStatus().name()));

        refreshTable();

        // selection handling
        deviceTable.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, newSel) -> {
            boolean hasSelection = newSel != null;
            editButton.setDisable(!hasSelection);
            removeButton.setDisable(!hasSelection);
        });
        editButton.setDisable(true);
        removeButton.setDisable(true);
    }

    private void refreshTable() {
        devices.setAll(deviceService.getAllDevices());
        deviceTable.setItems(devices);
    }

    @FXML
    private void onAddDevice() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/fxml/AddDeviceDialog.fxml"));
            Parent root = loader.load();

            AddDeviceController controller = loader.getController();

            Stage dialogStage = new Stage();
            dialogStage.setTitle("Add Device");
            dialogStage.initModality(Modality.APPLICATION_MODAL);
            dialogStage.initOwner(deviceTable.getScene().getWindow());
            dialogStage.setScene(new Scene(root));

            controller.setDialogStage(dialogStage);
            controller.startCreateMode();

            dialogStage.showAndWait();

            if (controller.isSaved()) {
                refreshTable();
                Device created = controller.getCreatedDevice();
                infoLabel.setText("Added device: " + created.getName());
            }

        } catch (IOException e) {
            e.printStackTrace();
            infoLabel.setText("Failed to open Add Device dialog.");
        }
    }

    @FXML
    private void onEditDevice() {
        Device selected = deviceTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            infoLabel.setText("No device selected to edit.");
            return;
        }

        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/fxml/AddDeviceDialog.fxml"));
            Parent root = loader.load();

            AddDeviceController controller = loader.getController();

            Stage dialogStage = new Stage();
            dialogStage.setTitle("Edit Device");
            dialogStage.initModality(Modality.APPLICATION_MODAL);
            dialogStage.initOwner(deviceTable.getScene().getWindow());
            dialogStage.setScene(new Scene(root));

            controller.setDialogStage(dialogStage);
            controller.startEditMode(selected);

            dialogStage.showAndWait();

            if (controller.isSaved()) {
                refreshTable();
                infoLabel.setText("Updated device (ID " + selected.getId() + ").");
            }

        } catch (IOException e) {
            e.printStackTrace();
            infoLabel.setText("Failed to open Edit Device dialog.");
        }
    }

    @FXML
    private void onRemoveDevice() {
        Device selected = deviceTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            infoLabel.setText("No device selected to remove.");
            return;
        }

        deviceService.removeDevice(selected.getId());
        refreshTable();
        infoLabel.setText("Removed device (ID " + selected.getId() + ").");
    }
}
