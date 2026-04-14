import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Scanner;

public class BillsBurgers {
    private record MenuItem(String item, double price) {
        @Override
        public String toString() {
            return String.format("%-20s%7.2f", item, price);
        }
    }

    private static class Menu {
        MenuItem[] items;
        int size, length;

        private Menu(int size) {
            items = new MenuItem[size];
            this.size = size;
            length = 0;
        }

        private void add(MenuItem item) {
            items[length++] = item;
        }

        private int length() {
            return length;
        }

        private MenuItem get(int pos) {
            return items[pos];
        }
    }

    static Scanner kb = new Scanner(System.in);

    static int getChoice(Menu menu) {
        int choice;
        do {
            for (int x = 0; x <= menu.length; x++) {
                if (x == menu.length)
                    System.out.println("\n\t" + (x + 1) + ". Done");
                else
                    System.out.println("\t" + (x + 1) + ". " + menu.get(x).item
                            + " (" + menu.get(x).price + ")");
            }
            System.out.print("Your choice: ");
            choice = kb.nextInt();
        } while (choice < 1 || choice > menu.length + 1);

        return choice;
    }

    static MenuItem[] getOrder(Menu menu) {
        int max = menu.length + 1;
        ArrayList<MenuItem> order = new ArrayList<>();

        int choice = getChoice(menu);
        while (choice != max) {
            order.add(menu.get(choice-1));
            choice = getChoice(menu);
        }

        return order.toArray(new MenuItem[0]);
    }

    static void printBill(MenuItem[] items) {
        double subtotal = 0.0, tax, total;
        System.out.println("Your order is:\n");
        for (int x = 0; x < items.length; x++) {
            System.out.println(items[x]);
            subtotal += items[x].price;
        }
        tax = subtotal * .08;
        total = subtotal + tax;

        System.out.printf("%n%20s%7.2f%n", "Subtotal", subtotal);
        System.out.printf("%20s%7.2f%n", "Tax", tax);
        System.out.printf("%20s%7.2f%n", "Total", total);
    }

    static void main() throws FileNotFoundException {
        Menu menu = new Menu(15);
        Scanner infile = new Scanner(new FileReader("food.txt"));

        while (infile.hasNext()) {
            String line = infile.nextLine();
            String[] parts = line.split("\\|");

            if (parts.length == 2)
                menu.add(new MenuItem(parts[0], Double.parseDouble(parts[1])));
            else {
                System.out.println("RUH ROH! Found " + parts.length + " parts. (\"" + line + "\").");
            }
        }

        infile.close();

        MenuItem[] order = getOrder(menu);
        printBill(order);
    }
}
