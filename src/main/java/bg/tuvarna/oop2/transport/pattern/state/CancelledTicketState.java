package bg.tuvarna.oop2.transport.pattern.state;

import bg.tuvarna.oop2.transport.model.Ticket;
import bg.tuvarna.oop2.transport.model.TicketStatus;

public class CancelledTicketState implements TicketState {
    @Override
    public void book(Ticket ticket) {
        throw new IllegalStateException("Cannot book a cancelled ticket.");
    }

    @Override
    public void buy(Ticket ticket) {
        throw new IllegalStateException("Cannot buy a cancelled ticket.");
    }

    @Override
    public void cancel(Ticket ticket) {
        throw new IllegalStateException("Ticket is already cancelled.");
    }

    @Override
    public TicketStatus getStatus() {
        return TicketStatus.CANCELLED;
    }
}
