public class Ticket {
    private String ticketName;
    private double ticketPrice;

    public Ticket(String ticketName, double ticketPrice){
            this.ticketName = ticketName;
            this.ticketPrice = ticketPrice;
    }

    public String getTicketName(){
        return ticketName;
    }
    public double getTicketPrice(){
        return ticketPrice;
    }
}
