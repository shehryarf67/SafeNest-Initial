package sn.safenest.repo;

import sn.safenest.model.Alert;

import java.util.List;

public interface AlertRepository {

    List<Alert> findAll();

    void save(Alert alert);

    void deleteById(int id);
}
