package sn.safenest.service;

public class SystemStatusServiceImpl implements SystemStatusService {

    private boolean armed = false;   // default: disarmed

    @Override
    public boolean isArmed() {
        return armed;
    }

    @Override
    public void armSystem() {
        this.armed = true;
    }

    @Override
    public void disarmSystem() {
        this.armed = false;
    }

    @Override
    public String getStatusText() {
        return armed ? "Armed" : "Disarmed";
    }
}
