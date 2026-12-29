package bg.tuvarna.oop2.transport.model;

public enum Role {
    ADMIN("Администратор"),
    TRANSPORT_COMPANY("Пътническа компания"),
    DISTRIBUTOR("Разпространител"),
    CASHIER("Касиер");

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
