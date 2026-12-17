import java.util.Scanner;
import java.nio.file.Paths;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        //UserFileManager users = new UserFileManager("../input_file/users.txt");        
        //users.printUsers();
        
        UI ui = new UI();
        ui.showLogin();
    }
}
