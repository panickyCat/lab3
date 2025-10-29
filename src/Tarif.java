public class Tarif {
    private Destination destination;
    private double price;
    private Strategy strategy;

    public Tarif(Destination destination, double price, int discount) {
        this.destination = destination;
        this.price = price;
        this.strategy = new DiscountPriceStrategy(discount);
    }

    public Tarif(Destination destination, double price) {
        this.destination = destination;
        this.price = price;
        this.strategy = new FixedPriceStrategy();
    }

    public Destination getDestination() {
        return destination;
    }

    public double getPrice() {
        return strategy.getPrice(price);
    }

}
