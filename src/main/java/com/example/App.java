package com.example;

public class App {
    public static void main(String[] args) {
        System.out.println("Java Maven CI/CD Demo Application");
        if (args.length > 0) {
            System.out.println(greet(args[0]));
        } else {
            System.out.println(greet("World"));
        }
        System.out.println("2 + 3 = " + add(2, 3));
    }

    public static String greet(String name) {
        if (name == null || name.trim().isEmpty()) {
            return "Hello, Anonymous!";
        }
        return "Hello, " + name + "!";
    }

    public static int add(int a, int b) {
        return a + b;
    }

    public static boolean isEven(int number) {
        return number % 2 == 0;
    }
}
