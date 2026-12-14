
public class User {
    private String name;
    private String password;
    private String type;
    
    public User(String name, String password, String type) {
        this.name = name;
        this.password = password;
        this.type = type;
    }
    
    public String toString() {
        return "Name: " + this.name 
                + " Type: " + this.type;
    }
}
