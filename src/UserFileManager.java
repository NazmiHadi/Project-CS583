
import java.util.ArrayList;

public class UserFileManager {
    private FileManager fileManager;
    private ArrayList<User> users;
    
    public UserFileManager(String fileName) {
        this.fileManager = new FileManager(fileName);
        this.users = new ArrayList<>();
        
        readUsers();
    }
    
    public void readUsers() {
        //to make sure no duplicates
        users.clear();
        
        ArrayList<String> inputs = fileManager.readFile();
        for (String n : inputs) {
            String[] parts = n.split(";");
            users.add(new User(parts[0], parts[1], parts[2]));
        }
    }
    
    public ArrayList<User> getUsers() {
        return this.users;
    }
    
    public void printUsers(){
        for(User n : users) {
            System.out.println(n);
        }
    }
}
