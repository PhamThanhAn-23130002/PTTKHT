package Model;

public class CaramelCorn extends TicketDecorator{
    private int quantity;

    public CaramelCorn(Ticket ticket, int quantity) {
        super(ticket);
        this.quantity = quantity;
        this.ticket.type = "Bắp Caramel";
    }

    @Override
    public double cost() {
        double giaBap = 55000.0 * quantity;
        return ticket.cost() + giaBap;
    }

    public void updateQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public String information() {
        return super.information() + String.format(this.type+"(x%d)", quantity);
    }
}
