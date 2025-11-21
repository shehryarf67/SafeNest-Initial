package sn.safenest.service;

import sn.safenest.model.Alert;
import sn.safenest.repo.AlertRepository;

import java.util.List;
import java.util.stream.Collectors;

public class AlertServiceImpl implements AlertService {

    private final AlertRepository alertRepository;

    public AlertServiceImpl(AlertRepository alertRepository) {
        this.alertRepository = alertRepository;
    }

    @Override
    public List<Alert> getAllAlerts() {
        return alertRepository.findAll();
    }

    @Override
    public List<Alert> getActiveAlerts() {
        return alertRepository.findAll().stream()
                .filter(a -> !a.isAcknowledged())
                .collect(Collectors.toList());
    }

    @Override
    public void acknowledgeAlert(int id) {
        for (Alert a : alertRepository.findAll()) {
            if (a.getId() == id) {
                a.setAcknowledged(true);
                alertRepository.save(a);
                break;
            }
        }
    }

    @Override
    public void acknowledgeAll() {
        for (Alert a : alertRepository.findAll()) {
            if (!a.isAcknowledged()) {
                a.setAcknowledged(true);
                alertRepository.save(a);
            }
        }
    }
}
