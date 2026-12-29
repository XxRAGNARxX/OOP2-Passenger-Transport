package bg.tuvarna.oop2.transport.model;

public enum TripType {
    ONE_WAY("One-Way"),
    ROUND_TRIP("Round Trip"),
    EXCURSION("Excursion"),
    EXPRESS("Express");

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
