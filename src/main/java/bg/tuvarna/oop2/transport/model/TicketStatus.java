package bg.tuvarna.oop2.transport.model;

public enum TicketStatus {
    AVAILABLE("Available"),
    BOOKED("Booked"),
    SOLD("Sold"),
    CANCELLED("Cancelled");

    private final String displayName;

    TicketStatus(String displayName) {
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
