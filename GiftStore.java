package gift;

import java.util.ArrayList;

public class GiftStore {
    private ArrayList<Gift> gifts = new ArrayList<>();

    
    public void addGift(Gift gift) {
        gifts.add(gift);
        System.out.println("Gift added successfully!");
    }

    
    public void deleteGift(int id) {
        for (Gift g : gifts) {
            if (g.getId() == id) {
                gifts.remove(g);
                System.out.println("Gift deleted successfully!");
                return;
            }
        }
        System.out.println("Gift not found!");
    }

  
    public void updatePrice(int id, double newPrice) {
        for (Gift g : gifts) {
            if (g.getId() == id) {
                g.setPrice(newPrice);
                System.out.println("Price updated!");
                return;
            }
        }
        System.out.println("Gift not found!");
    }

   
    public void listGifts() {
        if (gifts.isEmpty()) {
            System.out.println("No gifts available!");
            return;
        }
        for (Gift g : gifts) {
            g.display();
        }
    }

   
    public void searchGift(String name) {
        for (Gift g : gifts) {
            if (g.getName().equalsIgnoreCase(name)) {
                g.display();
                return;
            }
        }
        System.out.println("Gift not found!");
    }

   
    public void cheapestGift() {
        if (gifts.isEmpty()) {
            System.out.println("No gifts available!");
            return;
        }

        Gift cheapest = gifts.get(0);
        for (Gift g : gifts) {
            if (g.getPrice() < cheapest.getPrice()) {
                cheapest = g;
            }
        }
        System.out.print("Cheapest Gift: ");
        cheapest.display();
    }

    
    public void billSimulation(int id, int quantity) {
        for (Gift g : gifts) {
            if (g.getId() == id) {
                double total = g.getPrice() * quantity;
                System.out.println("----- BILL -----");
                System.out.println("Gift: " + g.getName());
                System.out.println("Quantity: " + quantity);
                System.out.println("Total Amount: ₹" + total);
                return;
            }
        }
        System.out.println("Gift not found!");
    }
}
