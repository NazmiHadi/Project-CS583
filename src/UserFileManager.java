import java.util.ArrayList;

public class UserFileManager {
    private FileManager fileManager;
    private UserList users;
    
    public UserFileManager(String fileName) {
        this.fileManager = new FileManager(fileName);
        this.users = new UserList();
        
        readUsers();
    }
    
    public void readUsers() {
        //to make sure no duplicates
        users.clear();
        
        List inputs = fileManager.readFile();
        for (int i = 0; i < inputs.length(); i++) {
            String[] parts = inputs.get(i).split(";");
            users.add(new User(parts[0], parts[1], parts[2]));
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
    
    
}
