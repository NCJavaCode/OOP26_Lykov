public class CinemaManager {
    private static CinemaManager instance;
    private String managerName;

    private CinemaManager(String managerName) {
        this.managerName = managerName;
    }

    public static CinemaManager getInstance(String managerName) {
        if (instance == null) {
            instance = new CinemaManager(managerName);
        }
        return instance;
    }

    public String getManagerName() {
        return managerName;
    }
}