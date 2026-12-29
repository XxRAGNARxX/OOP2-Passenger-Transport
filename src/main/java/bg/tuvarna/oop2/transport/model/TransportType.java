package bg.tuvarna.oop2.transport.model;

public enum TransportType {
    BUS("Автобус"),
    TRAIN("Влак"),
    AIRPLANE("Самолет"),
    SHIP("Кораб");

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
