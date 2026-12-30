
public class UI {
    private ExampleLoginUI loginUI;
    private ExampleHomepageUI homepageUI;
    
    private String userFilePath = "../input_file/users.txt";
    
    public UI(){
        this.loginUI = new ExampleLoginUI(this, userFilePath);
    }
    
    public void showLogin() {
        this.loginUI.setVisible(true);
    }
    
    public void showHomepage() {
        this.loginUI.setVisible(false);
        
        this.homepageUI = new ExampleHomepageUI(this);
        this.homepageUI.setVisible(true);
    }
}
