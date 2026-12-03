/*
 * Java Inheritance - Hybrid Inheritance
 * Problem: Media Player System
 * Create a Device superclass, a Playable interface, and a MusicPlayer class that
 * extends Device and implements Playable. Demonstrates hybrid inheritance.
 *
 * Author: Dheeraj Buchha
 * Date: 03-10-2026
 */

interface Playable {
    void play(); // play behavior
}

class Device {
    String brand;

    Device(String brand) {
        this.brand = brand;
    }

    void showBrand() {
        System.out.println("Brand: " + brand);
    }
}

class MusicPlayer extends Device implements Playable {
    String storage;

    MusicPlayer(String brand, String storage) {
        super(brand);
        this.storage = storage;
    }

    // Implement play behavior
    public void play() {
        System.out.println("Playing music from " + storage + " storage.");
    }
}

public class MediaPlayerDevice {
    public static void main(String[] args) {
        MusicPlayer player = new MusicPlayer("Sony", "64GB");
        player.showBrand();
        player.play();
    }
}
