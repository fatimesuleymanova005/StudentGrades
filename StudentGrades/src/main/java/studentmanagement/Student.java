package studentmanagement;

public class Student {
    private int id;
    private String name;
    private int age;
    private int grade;
    private String city;

    public Student() {}

    public Student(String name, int age, int grade, String city) {
        this.name = name;
        this.age = age;
        this.grade = grade;
        this.city = city;
    }

    public Student(int id, String name, int age, int grade, String city) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.grade = grade;
        this.city = city;
    }

    // --- Getters & Setters ---
    public int getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public int getGrade() { return grade; }
    public String getCity() { return city; }

    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setAge(int age) { this.age = age; }
    public void setGrade(int grade) { this.grade = grade; }
    public void setCity(String city) { this.city = city; }

    @Override
    public String toString() {
        return String.format("%-5d %-15s %-5d %-5d %-10s", id, name, age, grade, city);
    }
}
