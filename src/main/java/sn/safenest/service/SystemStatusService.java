package sn.safenest.service;

public interface SystemStatusService {

    boolean isArmed();

    void armSystem();

    void disarmSystem();

    String getStatusText();   // e.g. "Armed" or "Disarmed"
}
