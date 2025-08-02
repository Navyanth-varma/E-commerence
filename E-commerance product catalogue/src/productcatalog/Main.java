package productcatalog;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        productView view = new productView();
        ProductController controller = new ProductController(view);
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n🛒==== E-commerce Product Catalog Menu ====");
            System.out.println("1. Add Product");
            System.out.println("2. View All Products");
            System.out.println("3. Update Product");
            System.out.println("4. Delete Product");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    controller.addProduct();
                    break;
                case 2:
                    controller.showProducts();
                    break;
                case 3:
                    System.out.print("Enter product ID to update: ");
                    String idToUpdate = scanner.nextLine();
                    System.out.print("Enter new name: ");
                    String newName = scanner.nextLine();
                    System.out.print("Enter new category: ");
                    String newCategory = scanner.nextLine();
                    System.out.print("Enter new price: ");
                    double newPrice = scanner.nextDouble();
                    scanner.nextLine(); 
                    controller.updateProduct(idToUpdate, newName, newPrice, newCategory);
                    break;
                case 4:
                    System.out.print("Enter product ID to delete: ");
                    String idToDelete = scanner.nextLine();
                    controller.deleteProduct(idToDelete);
                    break;
                case 5:
                    System.out.println("Exiting the application...");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
}