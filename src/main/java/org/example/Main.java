package org.example;

import java.util.HashMap;
import java.util.Map;

public class Main {
    private static Map<Integer, Long> memo = new HashMap<>();

    public static void main(String[] args) {

//        System.out.println("Fibonacci "+ fibonacciDP(10));
//        System.out.println("Fibonacci "+ fibonacciDP(11));
//        System.out.println("Fibonacci "+ fibonacciDP(10));
//        System.out.println("мапи: " + memo);
//        System.out.println(fibonacciRecursion(6));
//        System.out.println(fibonacciIterative(6));
    }
    public static long fibonacciDP(int n){
        if (n <= 1) {
            return n;
        }

        if (memo.containsKey(n)) {
            return memo.get(n);
        }

        long fib = fibonacciDP(n - 1) + fibonacciDP(n - 2);
        memo.put(n, fib);
        return fib;
    }

    public static long fibonacciRecursion(int n){
        if (n <= 1) {
            return n;
        }
        return fibonacciRecursion(n - 1) + fibonacciRecursion(n - 2);
    }
    public static long fibonacciIterative(int n) {
        if (n <= 1){
            return n;
        }
        long prev = 0;
        long current = 1;
         for (int i = 2; i <= n; i++) {
             long nex = prev + current;
             prev = current;
             current = nex;
         }
         return current;
    }
}