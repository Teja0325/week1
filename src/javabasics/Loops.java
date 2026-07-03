package javabasics;

import java.util.Scanner;

public class Loops {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // for loop
        System.out.print("Enter a number for factorial: ");
        int n = sc.nextInt();
        int fact = 1;
        for(int i = 1; i <= n; i++) {
            fact = fact * i;
        }
        System.out.println("Factorial = " + fact);
        
        
        // while loop
        System.out.print("Enter a number for sum: ");
        int m = sc.nextInt();
        int i = 1;
        int sum = 0;
        while(i <= m) {
            sum = sum + i;
            i++;
        }
        System.out.println("Sum = " + sum);
        sc.close();
    }
}