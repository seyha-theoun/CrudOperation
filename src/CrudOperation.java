import java.sql.*;
import java.util.Scanner;

public class CrudOperation {


    private static final String url = "jdbc:postgresql://localhost:5432/test_db";
    private static final String user = "postgres";
    private static final String password = "1234";

    private static  final Scanner scanner = new Scanner(System.in);

    public static boolean exitById(int id) throws SQLException {
        Connection connection = DriverManager.getConnection(url, user, password);
        String sql = "SELECT * FROM users WHERE id = ?";
        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        preparedStatement.setInt(1, id);
        ResultSet resultSet = preparedStatement.executeQuery();
        boolean exists = resultSet.next();
        resultSet.close();
        preparedStatement.close();
        connection.close();
        return exists;
    }
    public void createUser() throws SQLException {
        Connection conn = DriverManager.getConnection(url, user, password);

        System.out.print("Enter user id: ");
        int id = Integer.parseInt(scanner.nextLine());
        System.out.print("Enter user name: ");
        String name = scanner.nextLine();
        System.out.print("Enter user age: ");
        int age = Integer.parseInt(scanner.nextLine());

        User user = new User(id, name, age);
        String sql = """
                insert into users
                values (?, ?, ?)
                """;
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, user.getId());
        ps.setString(2, user.getName());
        ps.setInt(3, user.getAge());

        int rowsAffected = ps.executeUpdate();
        if (rowsAffected > 0) {
            System.out.println("Inserted successful");
        } else {
            System.out.println("Failed to insert");
        }

        conn.close();
        ps.close();
    }

    public void readUser() throws SQLException {
        Connection connection = DriverManager.getConnection(url, user, password);
        System.out.println("📋 Show all users:");

        String sql = "SELECT * FROM users";
        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        ResultSet resultSet = preparedStatement.executeQuery();

        boolean hasUser = false;
        while (resultSet.next()) {
            hasUser = true;
            User user = new User(
                    resultSet.getInt("id"),
                    resultSet.getString("name"),
                    resultSet.getInt("age")
            );
            System.out.println("➡️  User found: " + user);
        }

        if (!hasUser) {
            System.out.println("❌ No users found.");
        }
        resultSet.close();
        preparedStatement.close();
        connection.close();
    }


    public void updateUser() throws SQLException {
        Connection connection = DriverManager.getConnection(url, user, password);
        System.out.print("Enter the id of the user to update: ");
        int id = Integer.parseInt(scanner.nextLine());
        System.out.print("Enter the new name: ");
        String name = scanner.nextLine();
        System.out.print("Enter the new age: ");
        int age = Integer.parseInt(scanner.nextLine());
        String sql = "UPDATE users SET name = ?, age = ? WHERE id = ?";
        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        preparedStatement.setString(1, name);
        preparedStatement.setInt(2, age);
        preparedStatement.setInt(3, id);
        int rowsAffected = preparedStatement.executeUpdate();
        if (rowsAffected > 0) {
            System.out.println("User updated successfully.");
        } else {
            System.out.println("User not found with ID: " + id);
        }

    }

    public void deleteUser() throws SQLException{
        Connection connection = DriverManager.getConnection(url, user, password);
        System.out.print("Enter the id of the user to delete: ");
        int id = Integer.parseInt(scanner.nextLine());
        String sql = "DELETE FROM users WHERE id = ?";
        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        preparedStatement.setInt(1, id);
        int rowsAffected = preparedStatement.executeUpdate();
        if (rowsAffected > 0) {
            System.out.println("User deleted successfully.");
        } else {
            System.out.println("User not found with ID: " + id);
        }
    }
}
