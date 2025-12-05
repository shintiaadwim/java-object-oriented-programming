public class User {
    private String id;
    private String phone;
    private String username;
    private String password;

    public User() {}

    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public User(String id, String phone, String username, String password) {
        this.id = id;
        this.phone = phone;
        this.username = username;
        this.password = password;
    }

    public boolean loginUsername(String username, String password) {
        return this.username != null && this.password != null &&
               this.username.equals(username) && this.password.equals(password);
    }

    public boolean loginPhone(String phone, String password) {
        return this.phone != null && this.password != null &&
               this.phone.equals(phone) && this.password.equals(password);
    }
}
