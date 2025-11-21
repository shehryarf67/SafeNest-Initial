package sn.safenest.ui.controller;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import sn.safenest.model.Device;
import sn.safenest.service.DeviceService;
import sn.safenest.service.ServiceRegistry;

public class AddDeviceController {

    @FXML
    private Label titleLabel;

    @FXML
    private TextField nameField;

    @FXML
    private TextField typeField;

    @FXML
    private TextField locationField;

    @FXML
    private ComboBox<String> statusCombo;

    @FXML
    private Label errorLabel;

    private Stage dialogStage;
    private boolean saved = false;
    private Device createdDevice;

    private boolean editMode = false;
    private Device targetDevice;

    private final DeviceService deviceService = ServiceRegistry.getDeviceService();

    @FXML
    private void initialize() {
        statusCombo.getItems().addAll("ONLINE", "OFFLINE");
        statusCombo.getSelectionModel().select("ONLINE");
    }

    public void setDialogStage(Stage stage) {
        this.dialogStage = stage;
    }

    public boolean isSaved() {
        return saved;
    }

    public Device getCreatedDevice() {
        return createdDevice;
    }

    /** For Add Device */
    public void startCreateMode() {
        this.editMode = false;
        this.targetDevice = null;
        if (titleLabel != null) {
            titleLabel.setText("Add New Device");
        }
        nameField.clear();
        typeField.clear();
        locationField.clear();
        statusCombo.getSelectionModel().select("ONLINE");
        errorLabel.setText("");
    }

    /** For Edit Device */
    public void startEditMode(Device device) {
        this.editMode = true;
        this.targetDevice = device;
        if (titleLabel != null) {
            titleLabel.setText("Edit Device");
        }
        nameField.setText(device.getName());
        typeField.setText(device.getType());
        locationField.setText(device.getLocation());
        statusCombo.getSelectionModel().select(device.getStatus().name());
        errorLabel.setText("");
    }

    @FXML
    private void onSave() {
        String name = nameField.getText();
        String type = typeField.getText();
        String location = locationField.getText();
        String statusText = statusCombo.getValue();

        if (name == null || name.isBlank()
                || type == null || type.isBlank()
                || location == null || location.isBlank()) {
            errorLabel.setText("Please fill in all fields.");
            return;
        }

        Device.Status status = Device.Status.valueOf(statusText);

        if (editMode && targetDevice != null) {
            // update existing device
            createdDevice = deviceService.updateDevice(
                    targetDevice.getId(), name, type, location, status);
        } else {
            // add new device
            createdDevice = deviceService.addDevice(
                    name, type, location, status);
        }

        saved = true;

        if (dialogStage != null) {
            dialogStage.close();
        }
    }

    @FXML
    private void onCancel() {
        if (dialogStage != null) {
            dialogStage.close();
        }
    }
}
