import java.util.ArrayList;

class Main {
    public static void main(String[] args) {
        ;

        ArrayList<Customer> customers;
        customers = new ArrayList<Customer>();

        ArrayList<Drink> drink;
        drink = new ArrayList<Drink>();

        ArrayList<Server> servers;
        servers = new ArrayList<Server>();
      //  Server someone = servers.get(0);
       // servers.remove();


        Drink drink1 = new Drink ("Unicorn Latte");
        drink1.setDrinkFlavor(" Strawberry flavor");
        drink.add(drink1);

        Drink drink2 = new Drink("Mermaid cappucino");
        drink2.setDrinkFlavor("Rum flavor");
        drink.add(drink2);


        Customer customer1 = new Customer ("Cesia");
        customers.add(customer1);
        customer1.setDrink(drink1);

        Customer customer2 = new Customer(" Elena");
        customer2.sayName();
        //Customer customer = new Customer();
        //customer.customerName ="ALex";
       // customer.sayName();
        Server server1 = new Server("Mr. Hernandez");
//        servers.add()
       servers.add(server1);

        //Customer customer = new Customer();
        //customer.customerName ="ALex";
        // customer.sayName();
        Server server2 = new Server("Mr. Reddy");
//        servers.add()
        servers.add(server2);

       server2.setCustomer(customer1);
       server2.sayName();
       server2.takeOrder();
       customer1.placeOrder();


        server1.setCustomer(customer1);
        server1.prepareOrder();
        customers.add(customer2);
        customer2.setDrink(drink2);

       Server server = new Server("Mr. Hernandez");
       server.setCustomer(customer1);
        customer2.setServer(server);
        customer1.setServer(server);

        Customer custumer = customers.get(0);


        //customer1.sayName();
        //customer1.drinkDrink();

        //drink1.drinkFlavor = "Strawberry";
       // drink1.custumerOrder();

        customer1.setServer(server);


        server.setCustomer(customer1);
        server.takeOrder();
        customer1.placeOrder();
        server.setCustomer(customer1);
        server.prepareOrder();
        //drink1.drinkGiven();
        server1.announceOrder();
        drink1.custumerOrder();
        server1.argueOrder();
        customer1.leaveStore();
        server1.leaveStore();
    }

}
