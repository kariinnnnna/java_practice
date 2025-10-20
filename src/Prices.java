public enum Prices {
    ECONOMY(2000),
    STANDARD(2500),
    LUX(7000),
    ULTRALUX(12000);
    private final int price;
    Prices(int price) { this.price = price; }
    public int getPrice() { return price; }
}
