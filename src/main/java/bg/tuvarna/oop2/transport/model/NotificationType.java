package bg.tuvarna.oop2.transport.model;

public enum NotificationType {
    NEW_TRIP_REQUEST("Новопостъпила заявка за пътуване"),
    PERIODIC_SALES_REPORT("Периодично уведомление за продадени билети"),
    CANCELLED_TRIP("Отменено пътуване"),
    UPCOMING_UNSOLD_TICKETS("Наближаващо пътуване с непродадени билети");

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
