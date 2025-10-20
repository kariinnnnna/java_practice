public class LuxRoom extends ProRoom {
    public LuxRoom(int roomNumber, int maxPeople, Prices price, boolean isBooked) {
        super(roomNumber, maxPeople, price, isBooked);
    }

    public LuxRoom(int roomNumber, Prices price, boolean isBooked) {
        super(roomNumber, price, isBooked);
    }
}