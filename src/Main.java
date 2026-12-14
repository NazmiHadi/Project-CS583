

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        UserFileManager users = new UserFileManager("../input_file/users.txt");        
        users.printUsers();
        
        ArrayList<User> user = users.getUsers();
    }
}
