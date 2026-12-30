import java.nio.file.Paths;
import java.util.Scanner;

public class FileManager {
    private List inputs;
    String fileName;
    
    
    public FileManager(String fileName) {
        this.inputs = new List();
        this.fileName = fileName;
    }
    
    public List readFile(){
        //to make sure no duplicates
        inputs.clear();
        
        try (Scanner scanner = new Scanner(Paths.get(fileName))) {
            while(scanner.hasNextLine()) {
                this.inputs.add(scanner.nextLine());
            }
            
        } catch (Exception e) {
            System.out.println("Error reading file");
        }
        return this.inputs;
    }
}
