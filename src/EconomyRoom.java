public class EconomyRoom extends Room {
    public EconomyRoom(int roomNumber, int maxPeople, Prices price, boolean isBooked) {
        super(roomNumber, maxPeople, price, isBooked);
    }
    public EconomyRoom(int roomNumber, boolean isBooked) {
        super(roomNumber, Prices.ECONOMY, isBooked);
    }
}