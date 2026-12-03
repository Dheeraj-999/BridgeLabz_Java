package main.java.annotations;

// Author: Dheeraj Buchha
public class BuiltInAnnotationsDemo {
    private static class Parent {
        String label() {
            return "parent";
        }
    }

    private static class Child extends Parent {
        @Override
        String label() {
            return "child";
        }
    }

    @Deprecated
    private static void legacyMessage() {
        System.out.println("This method is retained for compatibility.");
    }

    @SuppressWarnings("deprecation")
    public static void main(String[] args) {
        System.out.println(new Child().label());
        legacyMessage();
    }
}
