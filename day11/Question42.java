//Write a program to write function to find maximum
package day11;

import java.util.Scanner;

public class Question42 {

      public static int maximum(int x, int y)
      {
            if(x > y)
                  return x;
            return y;
      }
      public static void main(String[] args)
      {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter first number: ");
            int x = sc.nextInt();
            System.out.print("Enter second number: ");
            int y = sc.nextInt();
            System.out.print(maximum(x,y));
      }
      
}
