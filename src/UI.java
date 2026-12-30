public class UI {
    private LoginUI loginUI;
    private ExampleHomepageUI homepageUI;
    
    public UI(){
        this.loginUI = new LoginUI(this);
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