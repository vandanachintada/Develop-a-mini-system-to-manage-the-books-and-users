import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// ---------- ENTITY CLASSES ----------

// Book entity
class Book {
    private int id;
    private String title;
    private String author;

    public Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
    }

    // Getters & Setters
    public int getId() { return id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    @Override
    public String toString() {
        return "ID: " + id + ", Title: " + title + ", Author: " + author;
    }
}

// User entity
class User {
    private int id;
    private String name;
    private String email;

    public User(int id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    // Getters & Setters
    public int getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Email: " + email;
    }
}

// ---------- MANAGER CLASSES (Encapsulation) ----------

class BookManager {
    private List<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
        System.out.println("✅ Book added successfully!");
    }

    public void viewBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }
        books.forEach(System.out::println);
    }

    public void updateBook(int id, String newTitle, String newAuthor) {
        for (Book b : books) {
            if (b.getId() == id) {
                b.setTitle(newTitle);
                b.setAuthor(newAuthor);
                System.out.println("✅ Book updated successfully!");
                return;
            }
        }
        System.out.println("Book not found.");
    }

    public void deleteBook(int id) {
        books.removeIf(b -> b.getId() == id);
        System.out.println("✅ Book deleted successfully!");
    }
}

class UserManager {
    private List<User> users = new ArrayList<>();

    public void addUser(User user) {
        users.add(user);
        System.out.println("✅ User added successfully!");
    }

    public void viewUsers() {
        if (users.isEmpty()) {
            System.out.println("No users found.");
            return;
        }
        users.forEach(System.out::println);
    }

    public void updateUser(int id, String newName, String newEmail) {
        for (User u : users) {
            if (u.getId() == id) {
                u.setName(newName);
                u.setEmail(newEmail);
                System.out.println("✅ User updated successfully!");
                return;
            }
        }
        System.out.println("User not found.");
    }

    public void deleteUser(int id) {
        users.removeIf(u -> u.getId() == id);
        System.out.println("✅ User deleted successfully!");
    }
}

// ---------- MAIN APP (Abstraction) ----------

public class LibraryApp {
    private static Scanner sc = new Scanner(System.in);
    private static BookManager bookManager = new BookManager();
    private static UserManager userManager = new UserManager();

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n===== Library Management System =====");
            System.out.println("1. Manage Books");
            System.out.println("2. Manage Users");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> manageBooks();
                case 2 -> manageUsers();
                case 3 -> System.out.println("👋 Goodbye!");
                default -> System.out.println("❌ Invalid choice!");
            }
        } while (choice != 3);
    }

    // ---------- Book Menu ----------
    private static void manageBooks() {
        int choice;
        do {
            System.out.println("\n--- Book Management ---");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Update Book");
            System.out.println("4. Delete Book");
            System.out.println("5. Back");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter ID: "); int id = sc.nextInt(); sc.nextLine();
                    System.out.print("Enter Title: "); String title = sc.nextLine();
                    System.out.print("Enter Author: "); String author = sc.nextLine();
                    bookManager.addBook(new Book(id, title, author));
                }
                case 2 -> bookManager.viewBooks();
                case 3 -> {
                    System.out.print("Enter ID: "); int id = sc.nextInt(); sc.nextLine();
                    System.out.print("Enter new Title: "); String title = sc.nextLine();
                    System.out.print("Enter new Author: "); String author = sc.nextLine();
                    bookManager.updateBook(id, title, author);
                }
                case 4 -> {
                    System.out.print("Enter ID: "); int id = sc.nextInt(); sc.nextLine();
                    bookManager.deleteBook(id);
                }
                case 5 -> System.out.println("Back to main menu...");
                default -> System.out.println("❌ Invalid choice!");
            }
        } while (choice != 5);
    }

    // ---------- User Menu ----------
    private static void manageUsers() {
        int choice;
        do {
            System.out.println("\n--- User Management ---");
            System.out.println("1. Add User");
            System.out.println("2. View Users");
            System.out.println("3. Update User");
            System.out.println("4. Delete User");
            System.out.println("5. Back");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter ID: "); int id = sc.nextInt(); sc.nextLine();
                    System.out.print("Enter Name: "); String name = sc.nextLine();
                    System.out.print("Enter Email: "); String email = sc.nextLine();
                    userManager.addUser(new User(id, name, email));
                }
                case 2 -> userManager.viewUsers();
                case 3 -> {
                    System.out.print("Enter ID: "); int id = sc.nextInt(); sc.nextLine();
                    System.out.print("Enter new Name: "); String name = sc.nextLine();
                    System.out.print("Enter new Email: "); String email = sc.nextLine();
                    userManager.updateUser(id, name, email);
                }
                case 4 -> {
                    System.out.print("Enter ID: "); int id = sc.nextInt(); sc.nextLine();
                    userManager.deleteUser(id);
                }
                case 5 -> System.out.println("Back to main menu...");
                default -> System.out.println("❌ Invalid choice!");
            }
        } while (choice != 5);
    }
}
