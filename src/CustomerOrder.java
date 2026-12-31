public class CustomerOrder {
    private String selectedTicket;
    private int ticketQty;

    public CustomerOrder(String selectedTicket, int ticketQty){
        this.selectedTicket = selectedTicket;
        this.ticketQty = ticketQty;
    }

    //setter
    public void setSelectedTicket(String selectedTicket){
        this.selectedTicket = selectedTicket;
    }
    public void setTicketQty(int ticketQty){
        this.ticketQty = ticketQty;
    }

    //getter
    public String getSelectedTicket(){
        return selectedTicket;
    }
    public int getTicketQty(){
        return ticketQty;
    }
    
}
