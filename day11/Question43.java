//Write a program to write function to check prime.
package day11;

import java.util.Scanner;

public class Question43 {

      public static boolean checkprime(int j)
      {
            boolean flag = true;
            for(int i = 2; i < j; i++)
            {
                  if(j % i == 0)
                        flag = false;
            }
            if(flag == false || j == 1)
                  return false;
            else
                  return true;

      }
      public static void main(String[] args)
      {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter a number: ");
            int x = sc.nextInt();
            System.out.print(checkprime(x));
      }
      
}
