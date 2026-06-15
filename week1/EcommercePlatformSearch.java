package week1;

import java.util.Arrays;

class Item {
    private int id;
    private String name;
    private String type;

    public Item(int id, String name, String type) {
        this.id = id;
        this.name = name;
        this.type = type;
    }

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return "ID = " + id +
               ", Name = " + name +
               ", Category = " + type;
    }
}

public class EcommercePlatformSearch {

    // Sequential Search
    static Item findProductLinear(Item[] items, int target) {
        for (int i = 0; i < items.length; i++) {
            if (items[i].getId() == target) {
                return items[i];
            }
        }
        return null;
    }

    // Binary Search
    static Item findProductBinary(Item[] items, int target) {
        int low = 0;
        int high = items.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (items[mid].getId() == target) {
                return items[mid];
            }

            if (items[mid].getId() < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return null;
    }

    public static void main(String[] args) {

        Item[] catalog = {
                new Item(501, "Laptop", "Electronics"),
                new Item(503, "Shoes", "Fashion"),
                new Item(505, "Headphones", "Electronics"),
                new Item(502, "Watch", "Accessories"),
                new Item(504, "Book", "Education")
        };

        int requiredId = 504;

        System.out.println("Searching using Linear Search...");
        Item result = findProductLinear(catalog, requiredId);

        if (result != null) {
            System.out.println(result);
        } else {
            System.out.println("Product not available");
        }

        Arrays.sort(catalog, (a, b) -> Integer.compare(a.getId(), b.getId()));

        System.out.println("\nSearching using Binary Search...");
        result = findProductBinary(catalog, requiredId);

        if (result != null) {
            System.out.println(result);
        } else {
            System.out.println("Product not available");
        }
    }
}