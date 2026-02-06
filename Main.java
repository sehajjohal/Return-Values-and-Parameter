class PriceCalculator {
    public static double calculateTotalPrice(double price, int quantity) {
        return price * quantity;
    }

    public static void main(String[] args) {
        System.out.println(calculateTotalPrice(4.99, 3));
    }
}
