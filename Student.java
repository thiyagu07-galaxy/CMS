public class Student {

    private int id;
    private String name;
    private String dept;
    private int age;

    public Student(String name, String dept, int age) {
        this.name = name;
        this.dept = dept;
        this.age = age;
    }

    public Student(int id, String name, String dept, int age) {
        this.id = id;
        this.name = name;
        this.dept = dept;
        this.age = age;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDept() {
        return dept;
    }

    public int getAge() {
        return age;
    }
}