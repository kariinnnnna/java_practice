import java.util.Random;
public abstract class Room {
    private final int roomNumber;
    private final int maxPeople;
    private int pricePerNight;
    private boolean isBooked;
    public Room(int roomNumber, int maxPeople, Prices price, boolean isBooked) {
        this.roomNumber = roomNumber;
        this.maxPeople = maxPeople;
        this.pricePerNight = price.getPrice();
        this.isBooked = isBooked;
    }
    public Room(int roomNumber, Prices price, boolean isBooked) {
        Random random = new Random();
        this.roomNumber = roomNumber;
        this.maxPeople = 1 + random.nextInt(5);
        this.pricePerNight = price.getPrice();
        this.isBooked = isBooked;
    }
    public int getRoomNumber() { return roomNumber; }
    public int getMaxPeople() { return maxPeople; }
    public int getPricePerNight() { return pricePerNight; }
    public void setPricePerNight(Prices price) { this.pricePerNight = price.getPrice(); }
    public boolean isBooked() { return isBooked; }
    public void setBooked(boolean booked) { isBooked = booked; }
    @Override
    public String toString() {
        return getClass().getSimpleName() + "{" +
                "roomNumber=" + roomNumber +
                ", maxPeople=" + maxPeople +
                ", pricePerNight=" + pricePerNight +
                ", isBooked=" + isBooked +
                '}';
    }
}
