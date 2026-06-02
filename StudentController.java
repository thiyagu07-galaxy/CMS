public class StudentController {

    private StudentView view;
    private StudentDAO dao;

    public StudentController(StudentView view, StudentDAO dao) {
        this.view = view;
        this.dao = dao;
    }

    public void start() {

        while (true) {

            int choice = view.menu();

            switch (choice) {

                // ---------------- ADD STUDENT ----------------
                case 1:
                    dao.addStudent(
                        new Student(
                            view.getName(),
                            view.getDept(),
                            view.getAge()
                        )
                    );
                    break;

                // ---------------- VIEW ALL ----------------
                case 2:
                    System.out.println("\n--- STUDENT LIST ---");
                    for (Student s : dao.getAllStudents()) {
                        System.out.println(
                            s.getId() + " | " +
                            s.getName() + " | " +
                            s.getDept() + " | " +
                            s.getAge()
                        );
                    }
                    break;

                // ---------------- SEARCH ----------------
                case 3:
                    Student found = dao.getById(view.getId());

                    if (found != null) {
                        System.out.println("\nFOUND STUDENT:");
                        System.out.println(
                            found.getId() + " " +
                            found.getName() + " " +
                            found.getDept() + " " +
                            found.getAge()
                        );
                    } else {
                        System.out.println("Student Not Found!");
                    }
                    break;

                // ---------------- UPDATE ----------------
                case 4:
                    dao.updateStudent(
                        new Student(
                            view.getId(),
                            view.getName(),
                            view.getDept(),
                            view.getAge()
                        )
                    );
                    break;

                // ---------------- DELETE ----------------
                case 5:
                    dao.deleteStudent(view.getId());
                    break;

                // ---------------- EXIT ----------------
                case 0:
                    System.out.println("Exiting System...");
                    return;

                // ---------------- INVALID ----------------
                default:
                    System.out.println("Invalid Choice! Try Again.");
            }
        }
    }
}