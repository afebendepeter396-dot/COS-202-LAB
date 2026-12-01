//AFEBENDE SYDNEY UNIMASHI
//CIS/CSC/24/063
//Department: COMPUTER SCIENCE

public class CircleCalculator {
    public static void main(String[] args) {
        double radius = 7.5;

        double area = Math.PI * Math.pow(radius, 2);
        double circumference = 2 * Math.PI * radius;

        System.out.println("radius: " + radius);
        System.out.println("Area: " + area);
        System.out.println("Circumference: " + circumference);
    }
}