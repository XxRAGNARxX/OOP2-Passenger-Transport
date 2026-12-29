package bg.tuvarna.oop2.transport.model;

public enum TransportType {
    BUS("Bus"),
    TRAIN("Train"),
    AIRPLANE("Airplane"),
    SHIP("Ship");

    private final String displayName;

    TransportType(String displayName) {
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
