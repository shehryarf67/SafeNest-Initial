package sn.safenest.service;

import sn.safenest.model.Device;

import java.util.List;

public interface DeviceService {

    List<Device> getAllDevices();

    long countOnlineDevices();

    long countOfflineDevices();

    Device addDevice(String name, String type, String location, Device.Status status);

    void removeDevice(int id);

    // NEW: update existing device
    Device updateDevice(int id, String name, String type, String location, Device.Status status);
}
