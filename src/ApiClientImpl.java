// Базовий клас, який просто виконує запит без перевірок
public class ApiClientImpl implements ApiClient {

    @Override
    public void sendRequest(String endpoint, String apiKey) {
        System.out.println("Запит пішов на: " + endpoint);
    }
}
