package bg.tuvarna.oop2.transport.model;

public enum TripType {
    ONE_WAY("Еднопосочно"),
    ROUND_TRIP("Двупосочно"),
    EXCURSION("Екскурзия"),
    EXPRESS("Експресно");

    private final String displayName;

    TripType(String displayName) {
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
