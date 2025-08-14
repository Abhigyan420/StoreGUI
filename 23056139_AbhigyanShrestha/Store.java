public class Store {
    private String storeId;
    private String storeName;
    private String location;
    private String openingHour;
    private double totalSales;

    public Store(String storeId, String storeName, String location, String openingHour, double totalSales) {
        this.storeId = storeId;
        this.storeName = storeName;
        this.location = location;
        this.openingHour = openingHour;
        this.totalSales = totalSales;
    }

    // Getters and Setters
    public String getStoreId() {
        return storeId;
    }

    public String getStoreName() {
        return storeName;
    }

    public String getLocation() {
        return location;
    }

    public String getOpeningHour() {
        return openingHour;
    }

    public double getTotalSales() {
        return totalSales;
    }

    @Override
    public String toString() {
        return "Store ID: " + storeId + ", Store Name: " + storeName + ", Location: " + location + 
               ", Opening Hour: " + openingHour + ", Total Sales: " + totalSales;
    }
}