public abstract class Ticket extends BaseFunctionality implements TicketInterface{

    public void bookTicket(int distance){
        System.out.println("Ticket Booked");
        System.out.println("Total Fare");
        int store = this.getFare() * distance;
        System.out.println(store);
    }
    public void cancelTicket(){
        System.out.println("Ticket Cancelled");
    }
}