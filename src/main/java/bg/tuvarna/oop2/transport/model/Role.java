package bg.tuvarna.oop2.transport.model;

public enum Role {
    ADMIN("Administrator"),
    TRANSPORT_COMPANY("Transport Company"),
    DISTRIBUTOR("Distributor"),
    CASHIER("Cashier");

    private final String displayName;

    Role(String displayName) {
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
