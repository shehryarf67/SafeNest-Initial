package sn.safenest.repo;

import sn.safenest.model.Alert;
import sn.safenest.model.Alert.Severity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class InMemoryAlertRepository implements AlertRepository {

    private final List<Alert> alerts = new ArrayList<>();

    public InMemoryAlertRepository() {
        // Demo data
        alerts.add(new Alert(
                1,
                "Motion detected in Living Room",
                "Living Room Motion",
                Severity.HIGH,
                false,
                LocalDateTime.now().minusMinutes(5)
        ));

        alerts.add(new Alert(
                2,
                "Front door opened",
                "Front Door Sensor",
                Severity.MEDIUM,
                false,
                LocalDateTime.now().minusMinutes(20)
        ));

        alerts.add(new Alert(
                3,
                "Back door sensor offline",
                "Back Door Sensor",
                Severity.LOW,
                true,
                LocalDateTime.now().minusHours(1)
        ));
    }

    @Override
    public List<Alert> findAll() {
        return Collections.unmodifiableList(alerts);
    }

    @Override
    public void save(Alert alert) {
        for (int i = 0; i < alerts.size(); i++) {
            if (alerts.get(i).getId() == alert.getId()) {
                alerts.set(i, alert);   // replace existing, no add/remove
                return;
            }
        }
        // if not found, it is a new alert
        alerts.add(alert);
    }

    @Override
    public void deleteById(int id) {
        alerts.removeIf(a -> a.getId() == id);
    }
}
