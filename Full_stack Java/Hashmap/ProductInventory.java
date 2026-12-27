package Hashmap;

import java.util.HashMap;

public class ProductInventory {
    public static void main(String[] args) {

        HashMap<Integer, String> product = new HashMap<>();

        // Add products
        product.put(101, "Laptop");
        product.put(102, "Mobile");
        product.put(103, "Keyboard");
        product.put(104, "Mouse");

        // Display products
        System.out.println("Product Inventory: " + product);

        // Search product
        int id = 102;

        if (product.containsKey(id)) {
            System.out.println("Product: " + product.get(id));
        } else {
            System.out.println("Product Not Found");
        }

        // Update product
        product.put(102, "Samsung Mobile");

        System.out.println("After Update: " + product);

        // Remove product
        product.remove(104);

        System.out.println("After Delete: " + product);

        // Total products
        System.out.println("Total Products: " + product.size());
    }
}