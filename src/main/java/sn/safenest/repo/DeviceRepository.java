package sn.safenest.repo;

import sn.safenest.model.Device;

import java.util.List;

public interface DeviceRepository {

    List<Device> findAll();

    void save(Device device);

    void deleteById(int id);
}
