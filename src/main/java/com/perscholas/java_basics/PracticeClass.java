package com.perscholas.java_basics;

public class PracticeClass {
    public static void main(String[] args) {
        //Problem 1
        int number1 = 10;
        int number2 = 5;
        int sum = number1 + number2;
        System.out.println("The sum of two integers: " + sum);

        //Problem 2
        double num = 25.8;
        double num1 =15.5;
        double sum1 = num + num1;
        System.out.println("The sum of two doubles: " + sum1);

        //Problem 3
        int num3 = 21;
        double num4 = 45.7;
        double sum2 = num3 + num4;
        System.out.println("The sum of an integer and a double: " + sum2);

        //Problem 4
        double num5 = 40.0;
        int num6 = 24;
        double div = num5/num6;
        System.out.println("The division of two integers: " + div);
        //I had to change the type of the num5 from int to double as well as the div variable's type

        //Problem 5
        double num7 = 9.99;
        double num8 = 3.33;
        double div2 =  num7/num8;
        System.out.println("The division of two doubles: " + div2);
        int result = (int) div2;
        System.out.println("The division of two doubles cast as an integer: " + result);

        //Problem 6
        int x = 5;
        int y = 6;
        int q = y/x;
        System.out.println("Dividing x and y: " + q);
        double result1 = (double) q;
        System.out.println("Dividing x and y cast as a double: " + result1);

        //Problem 7
        int myVar = 44;
        int value = myVar/4;
        System.out.println("The result of dividing myVar by 4 :" + value);

        //Problem 8
        final double SALES_TAXES = 2.5;
        double coffee = 3.99;
        double greenTea = 1.99;
        double espresso = 5.99;
        double subtotal;

        subtotal = coffee * 3 + greenTea * 2 + espresso * 2;
        double totalSale = SALES_TAXES + subtotal;
        System.out.println("Total: $" + totalSale);
    }
}
