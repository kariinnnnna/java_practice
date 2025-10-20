public class RoomServiceImpl<T extends Room> implements RoomService<T> {
    @Override
    public void clean(T room) {
        System.out.println("Комната №" + room.getRoomNumber() + " убрана и готова к заселению.");
    }

    @Override
    public void reserve(T room) {
        if (room.isBooked()) {
            throw new RoomAlreadyBookedException(
                    "Ошибка: комната №" + room.getRoomNumber() + " уже забронирована!"
            );
        }
        room.setBooked(true);
        System.out.println("Комната №" + room.getRoomNumber() + " успешно забронирована.");
    }
    @Override
    public void free(T room) {
        if (!room.isBooked()) {
            System.out.println("Комната №" + room.getRoomNumber() + " уже свободна.");
        } else {
            room.setBooked(false);
            System.out.println("Комната №" + room.getRoomNumber() + " теперь свободна.");
        }
    }
}
