/*
* Design a Java program using an abstract class named Shape with an abstract method to calculate area. 
? Extend it through suitable classes such as 
? Circle and
? Rectangle, 
? implement the method, 
? and display their areas.
*/

package practice.exam;

// Abstract class
abstract class Shape {

    abstract void calculateArea();
}

// Circle class
class Circle extends Shape {

    double radius = 5;

    void calculateArea() {
        double area = 3.14 * radius * radius;
        System.out.println("Area of Circle: " + area);
    }
}

// Rectangle class
class Rectangle extends Shape {

    double length = 10;
    double width = 5;

    void calculateArea() {
        double area = length * width;
        System.out.println("Area of Rectangle: " + area);
    }
}


public class Ques8 {
    public static void main(String[] args) {

        Circle c = new Circle();
        Rectangle r = new Rectangle();

        c.calculateArea();
        r.calculateArea();
    }
}
