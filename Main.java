// Roll Number: 202512499
public class Main {
    public static void main(String[] args) {
        Shape s = new Circle(5.0);
        System.out.println("Circle Area: " + s.area());
        System.out.println("Scaled Area (x2): " + s.area(2.0));
    }
}
