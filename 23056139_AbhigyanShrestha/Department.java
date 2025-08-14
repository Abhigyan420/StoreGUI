public class Department extends Store {
    private double totalDiscount;
    private String productName;
    private double markedPrice;
    private boolean isInSales;

    public Department(String storeId, String storeName, String location, String openingHour, double totalSales,
                      double totalDiscount, String productName, double markedPrice, boolean isInSales) {
        super(storeId, storeName, location, openingHour, totalSales);
        this.totalDiscount = totalDiscount;
        this.productName = productName;
        this.markedPrice = markedPrice;
        this.isInSales = isInSales;
    }

    // Getters and Setters
    public double getTotalDiscount() {
        return totalDiscount;
    }

    public String getProductName() {
        return productName;
    }

    public double getMarkedPrice() {
        return markedPrice;
    }

    public boolean isInSales() {
        return isInSales;
    }

    @Override
    public String toString() {
        return super.toString() + ", Total Discount: " + totalDiscount + "%, Product Name: " + productName + 
               ", Marked Price: " + markedPrice + ", In Sales: " + isInSales;
    }
}