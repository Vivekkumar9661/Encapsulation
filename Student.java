
class Student {

    private String name;
    private int rollNumber;
    private int age;

    // No-argument Constructor
    Student() {
    }

    public Student(String name, int rollNumber, int age) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.age = age;
    }

    // NAME
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    //ROLLNUMBER
    public int getrollNumber() {
        return rollNumber;
    }

    public void setrollNumber(int rollNumber) {
        this.rollNumber = rollNumber;
    }

    // AGE
    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public static void main(String[] args) {
        Student s1 = new Student();

        s1.setName("vivek");
        s1.setrollNumber(102);
        s1.setAge(21);

        System.out.println("Name :- " + s1.getName());
        System.out.println("Roll Number :- " + s1.getrollNumber());
        System.out.println("Age :- " + s1.getAge());
    }
}
