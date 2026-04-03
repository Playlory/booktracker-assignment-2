import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BooktrackerService service = new BooktrackerService();
        boolean running = true;

        while (running) {
            printMenu();
            System.out.print("Choose an option: ");
            String input = scanner.nextLine();

            switch (input) {
                case "1":
                    addUser(scanner, service);
                    break;
                case "2":
                    showReadingHabits(scanner, service);
                    break;
                case "3":
                    changeBookTitle(scanner, service);
                    break;
                case "4":
                    deleteReadingHabit(scanner, service);
                    break;
                case "5":
                    service.showMeanAge();
                    break;
                case "6":
                    countUsersForBook(scanner, service);
                    break;
                case "7":
                    service.showTotalPagesRead();
                    break;
                case "8":
                    service.showUsersWhoReadMoreThanOneBook();
                    break;
                case "9":
                    service.ensureNameColumnExists();
                    break;
                case "0":
                    running = false;
                    System.out.println("Program closed.");
                    break;
                default:
                    System.out.println("Invalid option. Try again.");
            }

            System.out.println();
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("=== Booktracker menu ===");
        System.out.println("1. Add a user");
        System.out.println("2. Show all reading habit data for one user");
        System.out.println("3. Change the title of a book");
        System.out.println("4. Delete a row from ReadingHabit");
        System.out.println("5. Show the mean age of users");
        System.out.println("6. Show total users who read pages from a specific book");
        System.out.println("7. Show total pages read by all users");
        System.out.println("8. Show total users who read more than one book");
        System.out.println("9. Add/check Name column in User table");
        System.out.println("0. Exit");
    }

    private static void addUser(Scanner scanner, BooktrackerService service) {
        System.out.print("Enter name: ");
        String name = scanner.nextLine();

        System.out.print("Enter age: ");
        int age = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter gender (m/f/other): ");
        String gender = scanner.nextLine();

        service.addUser(name, age, gender);
    }

    private static void showReadingHabits(Scanner scanner, BooktrackerService service) {
        System.out.print("Enter user ID: ");
        int userId = Integer.parseInt(scanner.nextLine());
        service.showReadingHabitsForUser(userId);
    }

    private static void changeBookTitle(Scanner scanner, BooktrackerService service) {
        System.out.print("Enter current book title: ");
        String oldTitle = scanner.nextLine();

        System.out.print("Enter new book title: ");
        String newTitle = scanner.nextLine();

        service.changeBookTitle(oldTitle, newTitle);
    }

    private static void deleteReadingHabit(Scanner scanner, BooktrackerService service) {
        System.out.print("Enter habit ID to delete: ");
        int habitId = Integer.parseInt(scanner.nextLine());
        service.deleteReadingHabit(habitId);
    }

    private static void countUsersForBook(Scanner scanner, BooktrackerService service) {
        System.out.print("Enter book title: ");
        String bookTitle = scanner.nextLine();
        service.countUsersForBook(bookTitle);
    }
}
