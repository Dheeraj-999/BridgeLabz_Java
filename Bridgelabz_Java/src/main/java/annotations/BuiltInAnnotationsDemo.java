package main.java.annotations;

// Author: Dheeraj Buchha
/*
 * Shows how built-in annotations describe overrides and deprecated APIs.
 */
public class BuiltInAnnotationsDemo {
    private static class Parent {
        String label() {
            return "parent";
        }
    }

    private static class Child extends Parent {
        // The compiler checks that this method overrides its parent.
        @Override
        String label() {
            return "child";
        }
    }

    // Deprecation signals that callers should prefer a newer API.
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
