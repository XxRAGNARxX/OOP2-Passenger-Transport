package bg.tuvarna.oop2.transport.model;

public enum AllocationStatus {
    PENDING("Чакаща"),
    APPROVED("Потвърдена"),
    REJECTED("Отхвърлена");

    private final String displayName;

    AllocationStatus(String displayName) {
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
