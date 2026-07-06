package GSON.User;

public class UserUpdate {

    private String email;
    private String name;

    public UserUpdate(String email, String name) {
        this.email = email;
        this.name = name;
    }

    public UserUpdate() {}

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

}
