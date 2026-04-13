package org.example;

public class Main {
    public static void main(String[] args) {

        // Check if a name is passed as argument
        if (args.length > 0) {
            String name = args[0];
            System.out.println("Hello " + name);
        } else {
            System.out.println("Hello User");
        }
    }
}