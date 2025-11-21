package sn.safenest.model;

public class User {

    private final int id;
    private String email;
    private String password;  // later we can rename to passwordHash
    private String role;      // "ADMIN" or "HOMEOWNER"

    public User(int id, String email, String password, String role) {
        this.id = id;
        this.email = email;
        this.password = password;
        this.role = role;
    }

    public int getId() { return id; }

    public String getEmail() { return email; }

    public String getPassword() { return password; }

    public String getRole() { return role; }

    public void setEmail(String email) { this.email = email; }

    public void setPassword(String password) { this.password = password; }

    public void setRole(String role) { this.role = role; }
}
