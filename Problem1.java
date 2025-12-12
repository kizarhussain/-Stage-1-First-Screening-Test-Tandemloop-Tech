/*
Problem-1: Create a small calculator which performs operations such as Addition, Subtraction, Multiplication and Division using class.
  Calculator inputs :> ‘a’, ‘b’ and ‘type of operation’
  Datatype :> ‘a’ = double, ‘b’ = double, ‘type of operation’ = string
*/

import java.util.Scanner;

class Problem1 {
    public void calculator() {
        System.out.print("Enter the number of A : ");
        Scanner sc1 = new Scanner(System.in);
        double a = sc1.nextDouble();

        System.out.print("Enter the number of B : ");
        Scanner sc2 = new Scanner(System.in);
        double b = sc2.nextDouble();

        System.out.print(
                "Enter the Type of Operation from the listed \n add, sub, mul, div : ");
        Scanner sc3 = new Scanner(System.in);
        String ops = sc3.nextLine();

        if (ops.equalsIgnoreCase("add"))
            System.out.println(a + b);
        else if (ops.equalsIgnoreCase("sub"))
            System.out.println(a - b);
        else if (ops.equalsIgnoreCase("mul"))
            System.out.println(a * b);
        else if (ops.equalsIgnoreCase("div"))
            System.out.println(a / b);
        else
            System.out.println("Invalid Operation :(");

        sc1.close();
        sc2.close();
        sc3.close();
    }

}