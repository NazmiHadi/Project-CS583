public class CustomerOrder {
    private Ticket ticket;
    private int ticketQty = 1;

    public CustomerOrder(Ticket ticket){
        this.ticket = ticket;
    }

    //setter
    public void setTicket(Ticket ticket){
        this.ticket = ticket;
    }
    public void setTicketQty(int ticketQty){
        this.ticketQty = ticketQty;
    }
    
    public void decTicket(){
            ticketQty--;
    }
    public void incTicket(){
        ticketQty++;
    }

    //getter
    public Ticket getTicket(){
        return ticket;
    }
    public int getTicketQty(){
        return ticketQty;
    }
    
}
