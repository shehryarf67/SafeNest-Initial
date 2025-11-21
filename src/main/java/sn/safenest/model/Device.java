package sn.safenest.model;

public class Device {

    public enum Status {
        ONLINE,
        OFFLINE
    }

    private final int id;
    private String name;
    private String type;       // e.g. "Door Sensor", "Camera"
    private String location;   // e.g. "Living Room"
    private Status status;

    public Device(int id, String name, String type, String location, Status status) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.location = location;
        this.status = status;
    }

    public int getId() { return id; }

    public String getName() { return name; }

    public String getType() { return type; }

    public String getLocation() { return location; }

    public Status getStatus() { return status; }

    public void setName(String name) { this.name = name; }

    public void setType(String type) { this.type = type; }

    public void setLocation(String location) { this.location = location; }

    public void setStatus(Status status) { this.status = status; }
}
