/*
 * Java Inheritance - Hybrid Inheritance
 * Problem: Multi-Function Machine
 * Create a Machine superclass, a Scannable interface, and a PrinterScanner class
 * that extends Machine and implements Scannable. Demonstrates hybrid inheritance.
 *
 * Author: Dheeraj Buchha
 * Date: 03-10-2026
 */

interface Scannable {
    void scan(); // scan behavior
}

class Machine {
    String model;

    Machine(String model) {
        this.model = model;
    }

    void print() {
        System.out.println(model + " is printing a document.");
    }
}

class PrinterScanner extends Machine implements Scannable {
    PrinterScanner(String model) {
        super(model);
    }

    // Implement scan behavior
    public void scan() {
        System.out.println(model + " is scanning a document.");
    }
}

public class PrintableScanner {
    public static void main(String[] args) {
        PrinterScanner ps = new PrinterScanner("HP OfficeJet");
        ps.print();
        ps.scan(); // hybrid capability
    }
}
