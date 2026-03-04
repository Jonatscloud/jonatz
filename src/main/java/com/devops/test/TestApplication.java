package com.devops.test;



public class TestApplication {

public static void main(String[] args) {
        System.out.println("Hello, CI Pipeline!");
        System.out.println("Build and tests are running successfully!");
    }
    
    public static int add(int a, int b) {
        return a + b;
    }
    
    public static int multiply(int a, int b) {
        return a * b;
    }
}
