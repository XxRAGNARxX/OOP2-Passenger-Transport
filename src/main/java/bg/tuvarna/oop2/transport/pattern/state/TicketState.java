package bg.tuvarna.oop2.transport.pattern.state;

import bg.tuvarna.oop2.transport.model.Ticket;
import bg.tuvarna.oop2.transport.model.TicketStatus;

public interface TicketState {
    void book(Ticket ticket);
    void buy(Ticket ticket);
    void cancel(Ticket ticket);
    TicketStatus getStatus();
}
