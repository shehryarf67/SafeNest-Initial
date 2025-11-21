package sn.safenest.service;

import sn.safenest.model.Device;
import sn.safenest.repo.DeviceRepository;

import java.util.List;

public class DeviceServiceImpl implements DeviceService {

    private final DeviceRepository deviceRepository;

    public DeviceServiceImpl(DeviceRepository deviceRepository) {
        this.deviceRepository = deviceRepository;
    }

    @Override
    public List<Device> getAllDevices() {
        return deviceRepository.findAll();
    }

    @Override
    public long countOnlineDevices() {
        return deviceRepository.findAll().stream()
                .filter(d -> d.getStatus() == Device.Status.ONLINE)
                .count();
    }

    @Override
    public long countOfflineDevices() {
        return deviceRepository.findAll().stream()
                .filter(d -> d.getStatus() == Device.Status.OFFLINE)
                .count();
    }

    @Override
    public Device addDevice(String name, String type, String location, Device.Status status) {
        // simple ID generation: max existing + 1
        int newId = deviceRepository.findAll().stream()
                .mapToInt(Device::getId)
                .max()
                .orElse(0) + 1;

        Device device = new Device(newId, name, type, location, status);
        deviceRepository.save(device);
        return device;
    }

    @Override
    public void removeDevice(int id) {
        deviceRepository.deleteById(id);
    }

    @Override
    public Device updateDevice(int id, String name, String type, String location, Device.Status status) {
        Device device = new Device(id, name, type, location, status);
        deviceRepository.save(device);  // save() replaces existing with same id
        return device;
    }

}
