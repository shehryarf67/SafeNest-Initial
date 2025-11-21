package sn.safenest.repo;

import sn.safenest.model.Device;
import sn.safenest.model.Device.Status;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class InMemoryDeviceRepository implements DeviceRepository {

    private final List<Device> devices = new ArrayList<>();

    public InMemoryDeviceRepository() {
        devices.add(new Device(1, "Front Door Sensor", "Door Sensor", "Front Door", Status.ONLINE));
        devices.add(new Device(2, "Living Room Motion", "Motion Sensor", "Living Room", Status.ONLINE));
        devices.add(new Device(3, "Back Door Sensor", "Door Sensor", "Back Door", Status.OFFLINE));
    }

    @Override
    public List<Device> findAll() {
        return Collections.unmodifiableList(devices);
    }

    @Override
    public void save(Device device) {
        devices.removeIf(d -> d.getId() == device.getId());
        devices.add(device);
    }

    @Override
    public void deleteById(int id) {
        devices.removeIf(d -> d.getId() == id);
    }
}
