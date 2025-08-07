import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        CrudOperation crudOperation = new CrudOperation();

        try {
        while (true){
            System.out.println("Choose an operation:");
            System.out.println("1. Create User");
            System.out.println("2. Read User");
            System.out.println("3. Update User");
            System.out.println("4. Delete User");
            System.out.println("5. Exit by ID");
            System.out.println("6. Exit");

            Scanner scanner = new Scanner(System.in);
            System.out.print("Enter your choice: ");
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    crudOperation.createUser();
                    break;
                case 2:
                    crudOperation.readUser();
                    break;
                case 3:
                    crudOperation.updateUser();
                    break;
                case 4:
                    crudOperation.deleteUser();
                    break;
                case 5:
                    System.out.print("Enter user ID to exit: ");
                    int userId = Integer.parseInt(scanner.nextLine());
                    crudOperation.exitById(userId);
                    if (crudOperation.exitById(userId)) {
                        System.out.println("User with ID " + userId + " exists.");
                    } else {
                        System.out.println("User with ID " + userId + " does not exist.");
                    }
                    break;
                case 6:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice, please try again.");
            }
        }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}