public class Customer extends InStore{
    // Fields
    private String customerName;
    private boolean hasOrdered;
    private Drink drink;
    private float moneyGiven;
    private String argue;
    private Server server;

    public Customer(String customerName) {
        this.customerName = customerName;
    }
    //int numberOfCustomers;

    // Methods
    void sayName() {
        System.out.println("Customer"  + getCustomerName());
    }
    void placeOrder(){
        System.out.println(getCustomerName() + ": Can I get " + getDrink().getDrinkName() + getDrink().getDrinkFlavor());

    }
   // void pay(){
      //  System.out.println( server.serverName + "here you go" + moneyGiven);
  //  }
    void argue(){
        System.out.println( getServer().getServerName() + getArgue());
    }
   // void wait(){
        //System.out.println( customerName + "This is taking too long"  );
    //}
    void drinkDrink(){
        System.out.println(getServer().getServerName() + "drink for" + getCustomerName());
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public boolean isHasOrdered() {
        return hasOrdered;
    }

    public void setHasOrdered(boolean hasOrdered) {
        this.hasOrdered = hasOrdered;
    }

    public Drink getDrink() {
        return drink;
    }

    public void setDrink(Drink drink) {
        this.drink = drink;
    }

    public float getMoneyGiven() {
        return moneyGiven;
    }

    public void setMoneyGiven(float moneyGiven) {
        this.moneyGiven = moneyGiven;
    }

    public String getArgue() {
        return argue;
    }

    public void setArgue(String argue) {
        this.argue = argue;
    }

    public Server getServer() {
        return server;
    }

    public void setServer(Server server) {
        this.server = server;
    }
}