package gift;

import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GiftStore store = new GiftStore();

        while (true) {
            System.out.println("\n--- GIFT STORE MANAGEMENT ---");
            System.out.println("1. Add Gift");
            System.out.println("2. Delete Gift");
            System.out.println("3. Update Price");
            System.out.println("4. List Gifts");
            System.out.println("5. Search Gift");
            System.out.println("6. Cheapest Gift");
            System.out.println("7. Bill Simulation");
            System.out.println("8. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Price: ");
                    double price = sc.nextDouble();
                    store.addGift(new Gift(id, name, price));
                    break;

                case 2:
                    System.out.print("Enter ID: ");
                    store.deleteGift(sc.nextInt());
                    break;

                case 3:
                    System.out.print("Enter ID: ");
                    int uid = sc.nextInt();
                    System.out.print("Enter New Price: ");
                    double newPrice = sc.nextDouble();
                    store.updatePrice(uid, newPrice);
                    break;

                case 4:
                    store.listGifts();
                    break;

                case 5:
                    sc.nextLine();
                    System.out.print("Enter Gift Name: ");
                    store.searchGift(sc.nextLine());
                    break;

                case 6:
                    store.cheapestGift();
                    break;

                case 7:
                    System.out.print("Enter Gift ID: ");
                    int bid = sc.nextInt();
                    System.out.print("Enter Quantity: ");
                    int qty = sc.nextInt();
                    store.billSimulation(bid, qty);
                    break;

                case 8:
                    System.out.println("Thank you!");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
