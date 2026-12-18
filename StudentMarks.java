
public class StudentMarks {

    private String name;
    private int marks1;
    private int marks2;
    private int marks3;

    StudentMarks(String name, int marks1, int marks2, int marks3) {
        this.name = name;
        this.marks1 = marks1;
        this.marks2 = marks2;
        this.marks3 = marks3;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getMarks1() {
        return marks1;
    }

    public void setMarks1(int marks1) {
        if (marks1 > 0 && marks1 <= 100) {
            this.marks1 = marks1;
        } else {
            System.out.println("invalid number");
        }

    }

    public int getMarks2() {
        return marks2;
    }

    public void setMarks2(int marks2) {
        if (marks2 > 0 && marks2 <= 100) {
            this.marks2 = marks2;
        } else {
            System.out.println("invalid number");
        }
    }

    public int getMarks3() {
        return marks3;
    }

    public void setMarks3(int marks3) {
        if (marks3 > 0 && marks3 <= 100) {
            this.marks3 = marks3;
        } else {
            System.out.println("invalid number");
        }
    }

    public int calculateTotal() {
        return marks1 + marks2 + marks3;
    }

    public double calculatePercentage() {
        return calculateTotal() / 3.0;
    }

    public String calculateGrade() {
        double percentage = calculatePercentage();
        if (percentage >= 90) {
            return "A";
        } else if (percentage >= 75) {
            return "B";
        } else if (percentage >= 60) {
            return "c";
        } else if (percentage >= 50) {
            return "D";
        } else {
            return "fail";
        }
    }

    public void displayDetails() {
        System.out.println("name :- " + name);
        System.out.println("marks 1 :- " + marks1);
        System.out.println("marks 2 :- " + marks2);
        System.out.println("marks 3:- " + marks3);
        System.out.println("Total Marks :- " + calculateTotal());
        System.out.println("Total Percentage :- " + calculatePercentage());
        System.out.println("Grade :- " + calculateGrade());

    }

    public static void main(String[] args) {
        StudentMarks s1 = new StudentMarks("Ram", 75, 80, 85);
        s1.displayDetails();
    }

}
