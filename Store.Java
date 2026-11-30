public class Store extends StockLocation {

    private String address;

    public Store(String id, String name, String address) {
        super(id, name);
        this.address = address;
    }

    public String getAddress() {
        return address;
    }
}
