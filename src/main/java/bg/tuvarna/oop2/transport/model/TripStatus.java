package bg.tuvarna.oop2.transport.model;

public enum TripStatus {
    ACTIVE("Активно"),
    CANCELLED("Отменено"),
    COMPLETED("Приключено");

    private final String displayName;

    TripStatus(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    @Override
    public String toString() {
        return displayName;
    }
}
