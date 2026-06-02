public class Main {

    public static void main(String[] args) {

        // Database Login
        DBConnection.init();

        // Stop program if connection failed
        if (DBConnection.getConnection() == null) {
            System.out.println("Program stopped due to DB connection error.");
            return;
        }

        // MVC Objects
        StudentView view = new StudentView();
        StudentDAO dao = new StudentDAO();
        StudentController controller = new StudentController(view, dao);

        // Start application
        controller.start();
    }
}