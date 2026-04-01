public class RoomBookingSystem {
    public boolean checkAvailability(String roomType) {
        System.out.println("[Бронирование] Проверка доступности номера: " + roomType);
        return true;
    }
    public String bookRoom(String roomType, String guestName) {
        String id = "ROOM-" + (int)(Math.random() * 1000);
        System.out.println("[Бронирование] Номер " + roomType + " забронирован для " + guestName + " (ID: " + id + ")");
        return id;
    }
    public void cancelBooking(String bookingId) {
        System.out.println("[Бронирование] Бронь отменена: " + bookingId);
    }
    public void bookRoomsForGroup(String roomType, int count, String eventName) {
        System.out.println("[Бронирование] Забронировано " + count + " номеров типа " + roomType + " для: " + eventName);
    }
}