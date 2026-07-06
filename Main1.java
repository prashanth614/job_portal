
import java.util.ArrayList;
import java.util.Scanner;

public class Main1 {

public static void main(String[] args) {

Scanner sc = new Scanner(System.in);

ArrayList<car> cars = new ArrayList<>();
ArrayList<Purchase> purchases = new ArrayList<>();

while (true) {

System.out.println("\n====== CAR SHOWROOM MANAGEMENT ======");
 System.out.println("1 ==> Add Car");
 System.out.println("2 ==> View Cars");
System.out.println("3 ==> Purchase Car");
 System.out.println("4 ==> View Purchased Cars");
 System.out.println("5 ==> Exit");

System.out.print("Enter Choice : ");
 int choice = sc.nextInt();

switch (choice) {

 case 1:

System.out.print("Enter Car ID : ");
int id = sc.nextInt();

 sc.nextLine();

 System.out.print("Enter Brand : ");
 String brand = sc.nextLine();

 System.out.print("Enter Color : ");
 String color = sc.nextLine();

System.out.print("Enter Price : ");

 System.out.print("Enter Model : ");
 String model = sc.nextLine();
 double price = sc.nextDouble();

 cars.add(new car(id, brand, model, color, price));

System.out.println("Car Added Successfully.");
 break;

case 2:

System.out.println("Inside View Cars");
 System.out.println("Cars Size = " + cars.size());

 if (cars.isEmpty()) {
System.out.println("No Cars Available.");
} else {
for (car c : cars) {
 c.displayCar();
 }
 }
 break;

case 3:

 if (cars.isEmpty()) {
 System.out.println("No Cars Available.");
break;
}

 System.out.print("Enter Customer ID : ");
 int cid = sc.nextInt();

 sc.nextLine();

System.out.print("Enter Customer Name : ");
String cname = sc.nextLine();

 System.out.print("Enter Phone Number : ");
String phone = sc.nextLine();

 System.out.print("Enter Car ID to Purchase : ");
 int carId = sc.nextInt();

boolean found = false;

for (int i = 0; i < cars.size(); i++) {

 if (cars.get(i).getCarId() == carId) {

Customer customer = new Customer(cid, cname, phone);

Purchase purchase = new Purchase(customer, cars.get(i));

 purchases.add(purchase);

 cars.remove(i);

 System.out.println("Car Purchased Successfully.");

 found = true;

 break;
}
}

 if (!found) {
System.out.println("Car ID Not Found.");
}

 break;

case 4:

if (purchases.isEmpty()) {

System.out.println("No Purchase Records.");

} else {

 for (Purchase p : purchases) {

 p.displayPurchase();

}
}

break;

case 5:

 System.out.println("Thank You...");
 System.exit(0);

default:

System.out.println("Invalid Choice.");

}

 }
}

}
    
