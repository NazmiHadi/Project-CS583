
import java.util.ArrayList;
import java.nio.file.Paths;
import java.util.Scanner;

public class FileManager {
    private ArrayList<String> inputs;
    String fileName;
    
    
    public FileManager(String fileName) {
        this.inputs = new ArrayList<>();
        this.fileName = fileName;
    }
    
    public ArrayList<String> readFile(){
        //to make sure no duplicates
        inputs.clear();
        
        try (Scanner scanner = new Scanner(Paths.get(fileName))) {
            while(scanner.hasNextLine()) {
                this.inputs.add(scanner.nextLine());
            }
            
        } catch (Exception e) {
            System.out.println(e);
        }
        return this.inputs;
    }
}
