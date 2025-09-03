package Lesson2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        System.out.println("Enter latte number: ");
        int latteNum = scan.nextInt();
        System.out.println("Enter latte price: ");
        double lattePri = scan.nextDouble();
        System.out.println("Enter tip: ");
        double tip = scan.nextDouble();
        double total = latteNum * lattePri + tip;
        System.out.println("Total price: " + total);

        //int y = 5.5 will error
        //double x = 5 is fine bc 5.0 is allowed

        System.out.println("Experiment 1: Integer Division");
        System.out.println("How many cookies? ");
        int cookies = scan.nextInt();
        System.out.println("How many kids? ");
        int kids = scan.nextInt();
        double CperK = (double) cookies / kids;
        System.out.println("Each kid gets: " + CperK + " cookies");
        //to show decimals, use double instead of int



        System.out.println("Experiment 2: Bonus points");
        System.out.println();
        int loyP = 10;
        System.out.println("Points: " + loyP);
        loyP += 5; //adds 5 and saves it to loyP
        System.out.println("After bonus: " + loyP);
        loyP *= 2; //times 2 and saves it
        System.out.println("After promo: " + loyP);


        int a = 5;
        int b = 5;
        int c = ++a; //prefix
        int d = b++; //postfix
        System.out.println("c = " + c + ", a = " + a);
        System.out.println("d = " + d + ", b = " + b);
        //++a adds first then saves
        //b++ saves first then adds
        //++ means add 1, --means minus 1


        double iP = 3.99;
        int quantity = 2;
        double subtotal = iP + quantity;
        double rP = subtotal;
        System.out.println("Rounded total: " + rP);
        //same type or else error
        //(int)subtotal unifies the types



        /*
        Reflection Questions
        1. When store a double in int, the decimal will be cut
        2. because when 5/2 is using integer instead of double
        3. when double is stored into int, the decimal will be cut
        4. Maybe when applying both to the same variable
        5. The difference between double and int
         */

        boolean isM = true;
        Scanner sc = new Scanner(System.in);
        double total2 = sc.nextDouble();
        double finalT = total2;
        if (isM){
            finalT *= 0.9; //10% off
        }
        System.out.println("Final (with discount): " + finalT);

    }
}
