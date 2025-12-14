package Models;
/**
 *
 * @author 𝕐𝕠𝕦𝕤𝕤𝕚𝕗 𝔸𝕕𝕝𝕪
 */
public class Admin {
    private int userId;
    private String username;
    private String password;
    private String email;
    private String role;
    private boolean active;

    public Admin() {
    }

    public Admin(int userId, String username, String password, String email, String role, boolean active) {
        this.userId = userId;
        this.username = username;
        this.password = password;
        this.email = email;
        this.role = role;
        this.active = active;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public int getUserId() {
        return userId;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getEmail() {
        return email;
    }

    public String getRole() {
        return role;
    }

    public boolean isActive() {
        return active;
    }
  @Override
public String toString() {
    return userId + "," +
           username + "," +
           password + "," +
           email + "," +
           role + "," +
           active;
}

public static Admin fromFileString(String line) {
    String[] data = line.split(",");

    return new Admin(
            Integer.parseInt(data[0]),
            data[1],
            data[2],
            data[3],
            data[4],
            Boolean.parseBoolean(data[5])
    );
}
  
}
