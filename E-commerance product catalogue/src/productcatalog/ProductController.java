package productcatalog;

import java.util.ArrayList;
import java.util.List;

public class ProductController {
    private final List<Product> products = new ArrayList<>();
    private final productView view;

    public ProductController(productView view) {
        this.view = view;
        // Add some initial data for demonstration
        products.add(new Product("ELEC-001", "Laptop", 1200.50, "Electronics"));
        products.add(new Product("BOOK-001", "Java Programming", 49.99, "Books"));
    }

    public void addProduct() {
        Product product = view.createProduct();
        products.add(product);
        System.out.println("✅ Product added successfully!\n");
    }

    public void showProducts() {
        if (products.isEmpty()) {
            System.out.println("\nNo products in the catalog.\n");
        } else {
            view.displayProducts(products);
        }
    }

    public void updateProduct(String id, String newName, double newPrice, String newCategory) {
        for (Product product : products) {
            if (product.getId().equalsIgnoreCase(id)) {
                product.setName(newName);
                product.setPrice(newPrice);
                product.setCategory(newCategory);
                System.out.println("🔄 Product updated successfully!\n");
                return;
            }
        }
        System.out.println("❌ Product with ID " + id + " not found.\n");
    }

    public void deleteProduct(String id) {
        // Use removeIf for a safe way to remove elements during iteration
        boolean removed = products.removeIf(product -> product.getId().equalsIgnoreCase(id));
        if (removed) {
            System.out.println("🗑️ Product deleted successfully!\n");
        } else {
            System.out.println("❌ Product with ID " + id + " not found.\n");
        }
    }
}