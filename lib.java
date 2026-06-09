import java.util.ArrayList;
import java.util.Scanner;

public class lib {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> books = new ArrayList<>();

        while (true) {
            System.out.println("\n===== LIBRARY MENU =====");
            System.out.println("1. Add Book");
            System.out.println("2. Search Book");
            System.out.println("3. Display Books");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter book name: ");
                    String book = sc.nextLine();
                    books.add(book);
                    System.out.println("Book added successfully!");
                    break;

                case 2:
                    System.out.print("Enter book name to search: ");
                    String searchBook = sc.nextLine();

                    if (books.contains(searchBook)) {
                        System.out.println("Book found!");
                    } else {
                        System.out.println("Book not found!");
                    }
                    break;

                case 3:
                    System.out.println("\nAvailable Books:");
                    if (books.isEmpty()) {
                        System.out.println("No books in library.");
                    } else {
                        for (String b : books) {
                            System.out.println("- " + b);
                        }
                    }
                    break;

                case 4:
                    System.out.println("Thank you!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}