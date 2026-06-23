package com.example;
public class App {

    public static void main(String[] args) {

        System.out.println("Hello, Maven");
        

        int a = 2;
        int b = 3;

        System.out.println("result:" + sum(a, b));
    }

    public static int sum(int x, int y) {
        return x + y;
    }
}
