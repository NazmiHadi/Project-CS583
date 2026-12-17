public class UI {
    private ExampleLoginUI loginUI;
    
    public UI(){
        this.loginUI = new ExampleLoginUI();
    }
    
    public void showLogin() {
        hideAll();
        this.loginUI.setVisible(true);
    }
    
    public void hideAll() {
        if(this.loginUI != null){
            this.loginUI.setVisible(false);
        }
    }
}