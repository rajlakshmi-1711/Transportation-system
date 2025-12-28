public class Traveller extends BaseFunctionality implements TravellerInterface{
    private String transportType;
    private int distance;


    public String getTransportType() {
        return transportType;
    }

    public void setTransportType(String transportType) {
        this.transportType = transportType;
    }

    public int getDistance() {
        return distance;
    }

    public void setDistance(int distance) {
        this.distance = distance;
    }
}