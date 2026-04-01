public class HotelFacade {
    private final RoomBookingSystem  rooms;
    private final RestaurantSystem   restaurant;
    private final EventManagementSystem events;
    private final CleaningService    cleaning;
    private final TaxiService        taxi;

    public HotelFacade() {
        this.rooms      = new RoomBookingSystem();
        this.restaurant = new RestaurantSystem();
        this.events     = new EventManagementSystem();
        this.cleaning   = new CleaningService();
        this.taxi       = new TaxiService();
    }

    // 1 Полный заезд гостя
    public String checkIn(String guestName, String roomType, String... dishes) {
        System.out.println("\n>> Заезд гостя: " + guestName);
        if (!rooms.checkAvailability(roomType)) {
            System.out.println("[Фасад] Нет доступных номеров типа " + roomType);
            return null;
        }
        String roomId = rooms.bookRoom(roomType, guestName);
        cleaning.scheduleCleaning(roomId, "08:00");
        if (dishes.length > 0)
            restaurant.orderRoomService(roomId, dishes);
        return roomId;
    }

    // 2 Организация мероприятия
    public void organizeEvent(String eventName, String hallName,
                              int roomsNeeded, String roomType,
                              String... equipment) {
        System.out.println("\n>> Организация мероприятия: " + eventName);
        String hallId = events.bookConferenceHall(hallName, eventName);
        events.orderEquipment(hallId, equipment);
        rooms.bookRoomsForGroup(roomType, roomsNeeded, eventName);
    }

    // 3 Бронирование стола с такси
    public String bookTableWithTaxi(String guestName, int persons,
                                    String time, String destination) {
        System.out.println("\n>> Бронирование стола с такси для: " + guestName);
        String tableId = restaurant.bookTable(guestName, persons, time);
        taxi.orderTaxi(guestName, destination);
        return tableId;
    }

    // 4 Полный выезд гостя
    public void checkOut(String roomId, String bookingId) {
        System.out.println("\n>> Выезд из номера: " + roomId);
        rooms.cancelBooking(bookingId);
        cleaning.cleanAfterCheckout(roomId);
    }

    // 5 Уборка по запросу
    public void requestCleaning(String roomId) {
        System.out.println("\n>> Запрос уборки номера: " + roomId);
        cleaning.cleanNow(roomId);
    }

    // 6 Отмена бронирования стола
    public void cancelTableBooking(String tableId) {
        System.out.println("\n>> Отмена стола: " + tableId);
        restaurant.cancelTable(tableId);
    }
}
