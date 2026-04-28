package features.auth;

public class Login {
    private static String username;
    protected static String password;

    public Login(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public  boolean authenticate() {
        // Placeholder for authentication logic
        // In a real application, this would check the username and password against a database
        if ("admin".equals(username) && "password".equals(password)){
            return true;
        }else if ("company".equals(username) && "password".equals(password)){
            return true;
        }else if ("mills".equals(username) && "password".equals(password)){
            return true;
        }
        return false;
    }
}
