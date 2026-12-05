public class CinemaWrapperTest {
    public static void main(String[] args) {
        // Можна навіть підтягнути твій Singleton-менеджер, щоб показати, що все в одному проєкті
        CinemaManager manager = CinemaManager.getInstance("Ликов Іван");
        System.out.println("Менеджер зміни: " + manager.getManagerName());

        // Звичайний клієнт без перевірки
        ApiClient plainClient = new ApiClientImpl();

        // Огортаємо його в обгортку з перевіркою доступу
        ApiClient guardedClient = new ApiAccessControlWrapper(plainClient);

        System.out.println("--- Правильний ключ ---");
        guardedClient.sendRequest("/api/sessions/create", "cinema-admin-123");

        System.out.println("--- Неправильний ключ ---");
        guardedClient.sendRequest("/api/sessions/delete", "wrong-key");

        System.out.println("--- Пустий ключ ---");
        guardedClient.sendRequest("/api/reports", null);
    }
}