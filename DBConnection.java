import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Scanner;

public class DBConnection {

    private static Connection con;

    public static void init() {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== DATABASE LOGIN =====");

        System.out.print("Enter MySQL Username: ");
        String user = sc.nextLine();

        System.out.print("Enter MySQL Password: ");
        String password = sc.nextLine();

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/college_db",
                user,
                password
            );

            System.out.println("Database Connected Successfully!");

        } catch (Exception e) {

            System.out.println("Connection Failed: " + e.getMessage());
        }
    }

    public static Connection getConnection() {
        return con;
    }
}