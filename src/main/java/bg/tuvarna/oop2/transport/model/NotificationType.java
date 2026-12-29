package bg.tuvarna.oop2.transport.model;

public enum NotificationType {
    NEW_TRIP_REQUEST("New Trip Request"),
    PERIODIC_SALES_REPORT("Periodic Ticket Sales Report"),
    CANCELLED_TRIP("Cancelled Trip"),
    UPCOMING_UNSOLD_TICKETS("Upcoming Trip with Unsold Tickets");

    private final String displayName;

    NotificationType(String displayName) {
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
