public class CleaningService {
    public void scheduleCleaning(String roomId, String time) {
        System.out.println("[Уборка] Уборка номера " + roomId + " запланирована на " + time);
    }
    public void cleanNow(String roomId) {
        System.out.println("[Уборка] Экстренная уборка номера: " + roomId);
    }
    public void cleanAfterCheckout(String roomId) {
        System.out.println("[Уборка] Уборка после выезда в номере: " + roomId);
    }
}