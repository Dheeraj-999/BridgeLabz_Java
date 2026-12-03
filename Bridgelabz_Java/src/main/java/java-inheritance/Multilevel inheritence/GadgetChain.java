/*
 * Java Inheritance - Multilevel Inheritance
 * Problem: Gadget, Mobile, and SmartPhone
 * Create a multilevel chain Gadget -> Mobile -> SmartPhone.
 *
 * Author: Dheeraj Buchha
 * Date: 03-10-2026
 */

class Gadget {
    String brand;

    Gadget(String brand) {
        this.brand = brand;
    }
}

class Mobile extends Gadget {
    int batteryMah;

    Mobile(String brand, int batteryMah) {
        super(brand);
        this.batteryMah = batteryMah;
    }
}

class SmartPhone extends Mobile {
    String os;

    SmartPhone(String brand, int batteryMah, String os) {
        super(brand, batteryMah);
        this.os = os;
    }

    /* Display smartphone details */
    void display() {
        System.out.println("Brand: " + brand);
        System.out.println("Battery: " + batteryMah + " mAh");
        System.out.println("OS: " + os);
    }
}

public class GadgetChain {
    public static void main(String[] args) {
        SmartPhone sp = new SmartPhone("Samsung", 5000, "Android");
        sp.display();
    }
}
