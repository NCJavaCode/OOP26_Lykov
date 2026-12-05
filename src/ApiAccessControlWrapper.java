import java.util.ArrayList;
import java.util.List;

// Обгортка: спочатку перевіряє ключ, і тільки потім викликає реальний ApiClient
public class ApiAccessControlWrapper implements ApiClient {
    private ApiClient innerClient; // об'єкт, який ми огортаємо
    private List<String> allowedKeys; // дозволені ключі

    public ApiAccessControlWrapper(ApiClient innerClient) {
        this.innerClient = innerClient;
        this.allowedKeys = new ArrayList<>();
        // Додамо кілька ключів одразу, щоб можна було протестити
        allowedKeys.add("cinema-admin-123");
        allowedKeys.add("boxoffice-key");
    }

    // Метод, якщо треба додати новий ключ пізніше
    public void addKey(String key) {
        allowedKeys.add(key);
    }

    @Override
    public void sendRequest(String endpoint, String apiKey) {
        // Якщо ключ є і він у списку дозволених — пускаємо далі
        if (apiKey != null && allowedKeys.contains(apiKey)) {
            System.out.println("Ключ ок, пускаємо далі.");
            innerClient.sendRequest(endpoint, apiKey);
        } else {
            System.out.println("Доступ заборонено! Поганий ключ для " + endpoint);
        }
    }
}