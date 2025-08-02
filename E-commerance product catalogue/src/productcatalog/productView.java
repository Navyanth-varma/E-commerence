package productcatalog;

import java.util.List;
import java.util.Scanner;

public class productView {
    private final Scanner scanner = new Scanner(System.in);
    public void displayProducts(List<Product> products) {
        System.out.println("\n-------- Product Catalog --------");
        for (Product product : products) {
            System.out.println("ID: " + product.getId());
            System.out.println("Name: " + product.getName());
            System.out.printf("Price: $%.2f\n", product.getPrice());
            System.out.println("Category: " + product.getCategory());
            System.out.println("-----------------------------");
        }
    }

    public Product createProduct() {
        Product product = new Product();
        System.out.println("------- Enter New Product Details -------");
        System.out.print("Enter Product ID (SKU): ");
        product.setId(scanner.nextLine());
        System.out.print("Enter Product Name: ");
        product.setName(scanner.nextLine());
        System.out.print("Enter Product Category: ");
        product.setCategory(scanner.nextLine());
        System.out.print("Enter Product Price: ");
        product.setPrice(scanner.nextDouble());
        scanner.nextLine(); 
        return product;
    }
}