//Write a program to write function to find sum of two numbers.
package day11;

import java.util.Scanner;
public class Question41 {

      public static int sum(int x, int y)
      {
            return x + y;
      }
      public static void main(String[] args)
      {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter first number: ");
            int x = sc.nextInt();
            System.out.print("Enter second number: ");
            int y = sc.nextInt();
            System.out.print(sum(x,y));  
      }
      
}
