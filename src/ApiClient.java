// Спільний інтерфейс: і звичайний клієнт, і обгортка мають однаковий метод
public interface ApiClient {
    void sendRequest(String endpoint, String apiKey);
}