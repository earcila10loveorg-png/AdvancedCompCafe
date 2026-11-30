public class Drink {
    private String drinkName;
    private String drinkFlavor;
    private int orderNumber;
    private Customer customer;
    private Server server;

    public Drink(String drinkName) {
        this.drinkName = drinkName;
    }

    void custumerOrder() {
        System.out.println( getDrinkFlavor() + ": Drink me!" );
    }

    void drinkGiven () {
        System.out.println( getDrinkFlavor() + "Drink for" + getCustomer().getCustomerName());
    }

    public String getDrinkName() {
        return drinkName;
    }

    public void setDrinkName(String drinkName) {
        this.drinkName = drinkName;
    }

    public String getDrinkFlavor() {
        return drinkFlavor;
    }

    public void setDrinkFlavor(String drinkFlavor) {
        this.drinkFlavor = drinkFlavor;
    }

    public int getOrderNumber() {
        return orderNumber;
    }

    public void setOrderNumber(int orderNumber) {
        this.orderNumber = orderNumber;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Server getServer() {
        return server;
    }

    public void setServer(Server server) {
        this.server = server;
    }
    // void drinkSpilled() {
       // System.out.println( customer.customerName +  "oh noo the drink"     );
    //}
}
