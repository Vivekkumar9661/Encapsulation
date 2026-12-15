
public class Rectangle {

    private double length;
    private double breadth;

    Rectangle() {

    }

    public Rectangle(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        if (length > 0) {
            this.length = length;
        } else {
            System.out.println("Invalid number");
        }
    }

    public double getBreadth() {
        return breadth;
    }

    public void setBreadth(double breadth) {
        if (breadth > 0) {
            this.breadth = breadth;
        } else {
            System.out.println("Invalid number");
        }
    }

    public void calculateArea() {
        double area = length * breadth;
        System.out.println("Area :- " + area);
    }

    public void calculatePerimeter() {
        double perimeter = 2 * (length + breadth);
        System.out.println("Perimeter" + perimeter);
    }

    public static void main(String[] args) {
        Rectangle r1 = new Rectangle();
        r1.setLength(10);
        r1.setBreadth(5);

        System.out.println("Lenght :- " + r1.getLength());
        System.out.println("Breadth :- " + r1.getBreadth());

        r1.calculateArea();
        r1.calculatePerimeter();
    }
}
