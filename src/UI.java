
public class UI {
    private LoginPage loginUI;
    private ExampleHomepageUI homepageUI;
    private TicketMenu ticketUI;
    
    private String userFilePath = "../input_file/users.txt";
    
    public UI(){
        this.loginUI = new LoginPage(this, userFilePath);
    }
    
    public void showLogin() {
        hideAll();
        
        this.loginUI.setVisible(true);
    }
    
    public void showHomepage() {
        hideAll();
        
        this.homepageUI = new ExampleHomepageUI(this);
        this.homepageUI.setVisible(true);
    }
    
    public void showTicket() {
        hideAll();
        
        this.ticketUI = new TicketMenu();
        this.ticketUI.setVisible(true);
    }
    
    private void hideAll() {
        if (this.loginUI != null) {
            this.loginUI.setVisible(false);
        }
        if (this.homepageUI != null) {
            this.homepageUI.setVisible(false);
        }
        if (this.ticketUI != null) {
            this.ticketUI.setVisible(false);
        }
    }
}
