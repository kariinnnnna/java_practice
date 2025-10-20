public class LuxRoomServiceImpl<T extends LuxRoom>
        extends RoomServiceImpl<T>
        implements LuxRoomService<T> {
    @Override
    public void foodDelivery(T room, String order) {
        if (!room.isBooked()) {
            System.out.println("Комната №" + room.getRoomNumber() +
                    " не занята. Доставка возможна только для заселённых люксов.");
            return;
        }
        System.out.println("Доставка в " + room.getClass().getSimpleName() +
                " №" + room.getRoomNumber() + ": " + order);
    }
}
