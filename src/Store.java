import java.util.ArrayList;
import java.util.Scanner;

public class Store {
    private final Scanner sc = new Scanner(System.in);
    public ArrayList<Product> productArrayList = new ArrayList<Product>();
    public int getHowMany() {
        while (true) {
            System.out.print("How many items do you want to store in a cart? ");
            if (!sc.hasNextInt()) {
                System.out.println("Invalid input");
                sc.next();
                continue;
            }
            return sc.nextInt();
        }
    }

    public void storeItems(int x) {
        int i;
        for (i = 0; i < x; i++) {
            Product product = new Product();
            while (true) {
                System.out.printf("Enter the name of the product %d: ", i+1);
                if (!sc.hasNext()) {
                    System.out.println("Invalid input");
                    sc.next();
                    continue;
                }
                product.setName(sc.next());
                break;
            }
            while (true) {
                System.out.printf("Enter the quantity of the product %d: ", i+1);
                if (!sc.hasNextInt()) {
                    System.out.println("Invalid input");
                    sc.next();
                    continue;
                }
                product.setQuantity(sc.nextInt());
                break;
            }
            while (true) {
                System.out.printf("Enter the price of the product %d: ", i+1);
                if (!sc.hasNextDouble()) {
                    System.out.println("Invalid input");
                    sc.next();
                    continue;
                }
                product.setPrice(sc.nextDouble());
                break;
            }
            productArrayList.add(product);
        }
    }

    public double calculateTotal() {
        double total = 0;
        int i;
        for (i = 0; i < productArrayList.size(); i++) {
            total += productArrayList.get(i).getPrice() * productArrayList.get(i).getQuantity();
        }
        return total;
    }
}
