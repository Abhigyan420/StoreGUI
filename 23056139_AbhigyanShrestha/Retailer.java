public class Retailer extends Store {
    private double VATinclusivePrice;
    private int loyaltyPoints;
    private boolean isPaymentOnline;

    public Retailer(String storeId, String storeName, String location, String openingHour, double totalSales,
                    double VATinclusivePrice, int loyaltyPoints, boolean isPaymentOnline) {
        super(storeId, storeName, location, openingHour, totalSales);
        this.VATinclusivePrice = VATinclusivePrice;
        this.loyaltyPoints = loyaltyPoints;
        this.isPaymentOnline = isPaymentOnline;
    }

    // Getters and Setters
    public double getVATinclusivePrice() {
        return VATinclusivePrice;
    }

    public int getLoyaltyPoints() {
        return loyaltyPoints;
    }

    public boolean isPaymentOnline() {
        return isPaymentOnline;
    }

    @Override
    public String toString() {
        return super.toString() + ", VAT Inclusive Price: " + VATinclusivePrice + ", Loyalty Points: " + loyaltyPoints + 
               ", Payment Online: " + isPaymentOnline;
    }
}