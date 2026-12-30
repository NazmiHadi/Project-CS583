import java.util.ArrayList;

public class UserFileManager {
    private FileManager fileManager;
    private UserList users;
    
    public UserFileManager(String fileName) {
        this.fileManager = new FileManager();
        this.users = new UserList();
        
        readUsers(fileName);
    }
    
    public void readUsers(String fileName) {
        //to make sure no duplicates
        users.clear();
        
        List inputs = fileManager.readFile(fileName);
        for (int i = 0; i < inputs.length(); i++) {
            String[] parts = inputs.get(i).split(";");
            users.add(new User(parts[0], parts[1]));
        }
    }
    
    public UserList getUsers() {
        return this.users;
    }
    
    public void printUsers(){
        for (int i = 0; i < users.length(); i++) {
            System.out.println(users.get(i));
        }
    }
    
    public void addUser(String fileName, String username, String password) {
        String input = username + ";" + password;
        fileManager.writeFile(fileName, input);
        readUsers(fileName);
    }
}
