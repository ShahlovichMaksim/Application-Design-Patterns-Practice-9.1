public class EventManagementSystem {
    public String bookConferenceHall(String hallName, String eventName) {
        String id = "HALL-" + (int)(Math.random() * 100);
        System.out.println("[Мероприятия] Зал " + hallName + " забронирован для: " + eventName + " (ID: " + id + ")");
        return id;
    }
    public void orderEquipment(String hallId, String... equipment) {
        System.out.println("[Мероприятия] Оборудование для " + hallId + ": " + String.join(", ", equipment));
    }
    public void cancelEvent(String hallId) {
        System.out.println("[Мероприятия] Мероприятие отменено: " + hallId);
    }
}