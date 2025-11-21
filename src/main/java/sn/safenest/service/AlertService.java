package sn.safenest.service;

import sn.safenest.model.Alert;

import java.util.List;

public interface AlertService {

    List<Alert> getAllAlerts();

    List<Alert> getActiveAlerts();   // not acknowledged

    void acknowledgeAlert(int id);

    void acknowledgeAll();
}
