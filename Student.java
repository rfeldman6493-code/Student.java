public class Student {

    // Fields
    private String name;
    private int age;
    private double gpa;
    private String major;
    private int gradYear;

    // Default constructor
    public Student() {
        name = "Unknown";
        age = 0;
        gpa = 0.0;
        major = "Undeclared";
        gradYear = 0;
    }

    // Constructor with parameters
    public Student(String name, int age, double gpa, String major, int gradYear) {
        this.name = name;
        this.age = age;
        this.gpa = gpa;
        this.major = major;
        this.gradYear = gradYear;
    }

    // Accessors (getters)
    public String getName() { return name; }
    public int getAge() { return age; }
    public double getGpa() { return gpa; }
    public String getMajor() { return major; }
    public int getGradYear() { return gradYear; }

    // Mutators (setters)
    public void setName(String name) { this.name = name; }
    public void setAge(int age) { this.age = age; }
    public void setGpa(double gpa) { this.gpa = gpa; }
    public void setMajor(String major) { this.major = major; }
    public void setGradYear(int gradYear) { this.gradYear = gradYear; }

    // Extra instance method
    public boolean isHonors() {
        return gpa >= 3.5;
    }

    // toString method
    public String toString() {
        return "Student[name=" + name + ", age=" + age +
               ", gpa=" + gpa + ", major=" + major +
               ", gradYear=" + gradYear + "]";
    }
}
