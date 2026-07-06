//Write a program to write function to find factorial.
package day11;

import java.util.Scanner;

public class Question44 {
      public static int fact(int n)
      {
            if(n==1)
            {
                  return 1;
            }
            return n*fact(n-1);
      }
      public static void main(String[] args)
      {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter a number: ");
            int x = sc.nextInt();
            System.out.print(fact(x));
      } 
}
