public class RestaurantSystem {
    public String bookTable(String guestName, int persons, String time) {
        String id = "TABLE-" + (int)(Math.random() * 100);
        System.out.println("[Ресторан] Стол на " + persons + " чел. для " + guestName + " в " + time + " (ID: " + id + ")");
        return id;
    }
    public void orderFood(String tableId, String... dishes) {
        System.out.println("[Ресторан] Заказ к столу " + tableId + ": " + String.join(", ", dishes));
    }
    public void cancelTable(String tableId) {
        System.out.println("[Ресторан] Бронь стола отменена: " + tableId);
    }
    public void orderRoomService(String roomId, String... dishes) {
        System.out.println("[Ресторан] Рум-сервис в номер " + roomId + ": " + String.join(", ", dishes));
    }
}