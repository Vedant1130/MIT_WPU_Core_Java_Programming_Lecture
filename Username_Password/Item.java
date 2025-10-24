// Write an application that will accept details of items such as item_Code,description,quzntity and price.
// Accept the 5 details of items in an array objects , Fire user define Exception if qu called QuantityException and PriceException
// Otherwise display the different items on console if there is no error.
// if display the top item in display.

package Username_Password;

import java.util.Scanner;

public class Item {
    String description;
    int quantity, price, item_Code;

    Item(String description, int quantity, int price, int item_Code) {
        this.description = description;
        this.quantity = quantity;
        this.price = price;
        this.item_Code = item_Code;
    }

    void display() {
        System.out.printf("\n Item code: %d \n Description: %s \n Quantity: %d \n Price: %d\n",
                item_Code, description, quantity, price);

    }

    static void topItem(Item item[]) {
        // Item topItem = new Item();
        int max = item[0].price;
        Item it = item[0];
        for (int i = 0; i < item.length; i++) {
            if (item[i].price > max) {
                max = item[i].price;
                it = item[i];
            }
        }
        System.out.println("Top Item (Highest Price): ");
        it.display();
    }

    static void topTwotems(Item item[]) {
        Item first = item[0];
        Item second = null;

        for (int i = 0; i < item.length; i++) {
            if (item[i].price > first.price) {
                second = first;
                first = item[i];
            } else if (item[i] != first &&
                    (second == null || item[i].price > second.price)) {
                second = item[i];
            }
        }
        System.out.println("\n--- Top Two Items by Price ---");
        first.display();

        if (second != null) {
            second.display();
        }

    }

    public static void main(String[] args) throws QuantityException, PriceException {
        Scanner sc = new Scanner(System.in);
        int n = 3;
        Item item[] = new Item[n];
        for (int i = 0; i < n; i++) {
            try {
                System.out.println("Enter Item_Code:");
                int item_Code = sc.nextInt();
                System.out.println("Enter the description:");
                String description = sc.next();

                System.out.println("Enter Quantity:");
                int quantity = sc.nextInt();
                System.out.println("Enter price: ");
                int price = sc.nextInt();
                item[i] = new Item(description, quantity, price, item_Code);

                if (item[i].quantity < 0) {
                    throw new QuantityException("Quantity must be positive");
                }
                if (item[i].price < 0) {
                    throw new PriceException("Price must be positive");
                }
            } catch (QuantityException e1) {
                System.out.println("Error: " + e1.getMessage());
            } catch (PriceException e2) {
                System.out.println("Error: " + e2.getMessage());
            }

        }

        for (int i = 0; i < n; i++) {
            item[i].display();
        }

        Item.topItem(item);
        Item.topTwotems(item);

    }
}

class QuantityException extends Exception {
    QuantityException(String message) {
        super(message);
    }
}

class PriceException extends Exception {
    PriceException(String message) {
        super(message);
    }
}
