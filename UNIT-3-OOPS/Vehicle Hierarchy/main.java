import java.util.Scanner;
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Select Vehicle Type:");
        System.out.println("1. Car");
        System.out.println("2. Bike");

        int choice = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter Brand:");
        String brand = sc.nextLine();

        System.out.println("Enter Model:");
        String model = sc.nextLine();

        System.out.println("Enter Price:");
        double price = sc.nextDouble();

        Vehicle v = null;

        if (choice == 1) {
            v = new Car(brand, model, price);
        } else if (choice == 2) {
            v = new Bike(brand, model, price);
        }

        System.out.println("\nVehicle Information:");
        v.showDetails();   

        sc.close();
    }
}
