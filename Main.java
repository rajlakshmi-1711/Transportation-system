public class Main {
    public static void main(String[] args) {

        //create class
        TravellerInterface traveller = new Traveller();
        traveller.setTransportType("Bus");
        traveller.setDistance(4);

        BusTicketInterface busticket=new BusTicket();
        busticket.setTicketId(1234);
        busticket.setFare(10);
        System.out.println("Traveller 1:Bus");
        busticket.bookTicket(traveller.getDistance());
        busticket.cancelTicket();
        busticket.selectWindowSeat();

        TrainTicketInterface trainticket=new TrainTicket();
        trainticket.setTicketId(4321);
        trainticket.setFare(100);
        System.out.println("Traveller 2:train");
        trainticket.bookTicket(traveller.getDistance());
        trainticket.cancelTicket();
        trainticket.bookSleeper();
    }
}
