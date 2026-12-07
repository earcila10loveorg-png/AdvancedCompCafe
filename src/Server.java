public class Server extends InStore {
    // Fields
    private String serverName;
    private boolean orderTaken = false;
    private float moneyInRegister;
    private int numberOfOrders;
    private int customerPresent;
    private Customer customer;

    public Server(String serverName) {
        this.serverName = serverName;
    }


    void sayName() {
        System.out.println("Server " + getServerName());
    }
    void takeOrder() {
        setOrderTaken(true);
        System.out.println(getServerName() + " says" + getCustomer().getCustomerName() + ": What would you like to order");
    }
    void prepareOrder() {
        System.out.println(getCustomer().getCustomerName() + "'s Order is being prepared");
    }
    void announceOrder() {
        System.out.println(getCustomer().getCustomerName() + " waits very impatiently");
        System.out.println(getCustomer().getCustomerName() + "'s Order is completed");
    }

    void argueOrder() {
        System.out.println(getCustomer().getCustomerName() + " says: " + getServerName() + " THIS COFFEE IS TERRIBLE! HOW DARE YOU GIVE ME WHOLE MILK!");
        System.out.println(getCustomer().getCustomerName() + " says: " + getServerName() + " How are you going to fix this!");
        System.out.println(getServerName() + " says: " + " You know what! IM QUITTING");


    }

    public void add() {

    }

    public String getServerName() {
        return serverName;
    }

    public void setServerName(String serverName) {
        this.serverName = serverName;
    }

    public boolean isOrderTaken() {
        return orderTaken;
    }

    public void setOrderTaken(boolean orderTaken) {
        this.orderTaken = orderTaken;
    }

    public float getMoneyInRegister() {
        return moneyInRegister;
    }

    public void setMoneyInRegister(float moneyInRegister) {
        this.moneyInRegister = moneyInRegister;
    }

    public int getNumberOfOrders() {
        return numberOfOrders;
    }

    public void setNumberOfOrders(int numberOfOrders) {
        this.numberOfOrders = numberOfOrders;
    }

    public int getCustomerPresent() {
        return customerPresent;
    }

    public void setCustomerPresent(int customerPresent) {
        this.customerPresent = customerPresent;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }


}
