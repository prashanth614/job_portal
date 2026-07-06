public class Purchase {
  private Customer customer;
    private car car;

    public Purchase(Customer customer, car car) {
        this.customer = customer;
        this.car = car;
    }

    public void displayPurchase() {

        System.out.println("Customer ID   : " + customer.getCustomerId());
        System.out.println("Customer Name : " + customer.getCustomerName());
        System.out.println("Phone         : " + customer.getPhone());

        System.out.println();

        System.out.println("Purchased Car");
        System.out.println("-------------");

        car.displayCar();
    }
}
