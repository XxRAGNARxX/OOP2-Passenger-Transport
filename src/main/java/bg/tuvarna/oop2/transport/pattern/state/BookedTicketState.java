package bg.tuvarna.oop2.transport.pattern.state;

import bg.tuvarna.oop2.transport.model.Ticket;
import bg.tuvarna.oop2.transport.model.TicketStatus;

public class BookedTicketState implements TicketState {
    @Override
    public void book(Ticket ticket) {
        throw new IllegalStateException("Ticket is already booked.");
    }

    @Override
    public void buy(Ticket ticket) {
        ticket.setTicketState(new SoldTicketState());
    }

    @Override
    public void cancel(Ticket ticket) {
        ticket.setTicketState(new CancelledTicketState());
    }

    @Override
    public TicketStatus getStatus() {
        return TicketStatus.BOOKED;
    }
}
