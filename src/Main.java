public class Main {
    public static void main(String[] args) {
        RoomService<EconomyRoom> economyService = new RoomServiceImpl<>();
        RoomService<StandardRoom> standardService = new RoomServiceImpl<>();
        RoomService<LuxRoom>      baseLuxService  = new RoomServiceImpl<>();

        EconomyRoom eco = new EconomyRoom(52, false);
        StandardRoom std = new StandardRoom(38, 5, Prices.STANDARD, false);
        LuxRoom lux = new LuxRoom(15, Prices.LUX, false);
        UltraLuxRoom ultra = new UltraLuxRoom(3, 2, Prices.ULTRALUX, false);

        economyService.clean(eco);
        economyService.reserve(eco);
        standardService.reserve(std);
        baseLuxService.reserve(lux);

        LuxRoomService<LuxRoom> luxOnlyService = new LuxRoomServiceImpl<>();
        LuxRoomService<UltraLuxRoom> ultraOnlyService = new LuxRoomServiceImpl<>();

        baseLuxService.reserve(ultra);
        luxOnlyService.foodDelivery(lux, "Сет ‘Премиум’: стейк + десерт");
        ultraOnlyService.foodDelivery(ultra, "Фрукты, шампанское");

        // если раскомментировать, то будут ошибки :(
        // LuxRoomService<StandardRoom> wrong = new LuxRoomServiceImpl<>();
        // wrong.foodDelivery(std, "Не должно компилироваться");
        try {
            economyService.reserve(eco);
        } catch (RoomAlreadyBookedException e) {
            System.out.println(e.getMessage());
        }

        economyService.free(eco);

        System.out.println(eco);
        System.out.println(std);
        System.out.println(lux);
        System.out.println(ultra);
    }
}
