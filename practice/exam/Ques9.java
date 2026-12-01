/*
    Create a Java program that defines an interface for calculating a bill and 
    implements it in two different classes representing different service categories. 
    Demonstrate interface-based method calls and explain the implementation.
*/

package practice.exam;

// Interface
interface Bill {
    void calculateBill();
}

// Electricity service
class Electricity implements Bill {

    double units = 100;
    double rate = 5;

    public void calculateBill() {
        double total = units * rate;
        System.out.println("Electricity Bill: Rs. " + total);
    }
}

// Water service
class Water implements Bill {

    double liters = 500;
    double rate = 0.02;

    public void calculateBill() {
        double total = liters * rate;
        System.out.println("Water Bill: Rs. " + total);
    }
}


public class Ques9 {
    public static void main(String[] args) {

        Bill b;

        b = new Electricity();
        b.calculateBill();

        b = new Water();
        b.calculateBill();
    }
}
