import java.io.File;
import java.io.PrintWriter;
import java.io.FileWriter;
import java.util.Scanner;

public class FileManager {
    private List inputs;
    
    public FileManager() {
        this.inputs = new List();
    }
    
    public List readFile(String fileName){
        //to make sure no duplicates
        inputs.clear();
        
        try (Scanner scanner = new Scanner(new File(fileName))) {
            while(scanner.hasNextLine()) {
                this.inputs.add(scanner.nextLine());
            }
            
        } catch (Exception e) {
            System.out.println("Error reading file");
        }
        return this.inputs;
    }
    
    public void writeFile(String fileName, String input) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName, true))) {
            writer.println(input);
        } catch (Exception e) {
            System.out.println("Error printing to file");
        }
}
}
