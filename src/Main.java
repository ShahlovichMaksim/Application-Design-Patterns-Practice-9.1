public class Main {
    public static void main(String[] args) {
        HotelFacade hotel = new HotelFacade();

        // 1. Заезд с рум-сервисом
        String roomId = hotel.checkIn("Лев Лещенко", "Люкс", "Стейк", "Вино", "Десерт");

        // 2. Мероприятие
        hotel.organizeEvent("Собрание влиятельных людей", " ",
                5, "Стандарт",
                "Проектор", "Микрофоны", "Колонки");

        // 3. Стол с такси
        String tableId = hotel.bookTableWithTaxi("Артик Асти", 2, "19:00", "Аэропорт");

        // 4. Уборка по запросу
        hotel.requestCleaning(roomId);

        // 5. Выезд
        hotel.checkOut(roomId, "ROOM-777");

        // 6. Отмена стола
        hotel.cancelTableBooking(tableId);
    }
}