import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Store store = new Store();
        ArrayList<Product> arr = store.productArrayList;

        int nTimes = store.getHowMany();
        store.storeItems(nTimes);

        System.out.println();
        System.out.printf("%-20s %-10s %-10s%n", "Product Name", "Quantity", "Price");
        System.out.println("---------------------------------------------------");

        for (Product product : arr) {
            System.out.printf("%-20s %-10.2f $%-9.2f%n",
                    product.getName(),
                    product.getQuantity(),
                    product.getPrice());
        }

        double total = store.calculateTotal();
        System.out.println("---------------------------------------------------");
        System.out.printf("%-20s %-10s $%-9.2f%n", "TOTAL", "", total);

    }
}