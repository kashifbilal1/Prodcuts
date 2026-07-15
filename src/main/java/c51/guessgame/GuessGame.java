/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package c51.guessgame;

import java.security.SecureRandom;
import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author admin
 */


public class GuessGame {
    
    static void input()
    {
        try{
        int a[] = new int[3];
        Scanner cin =  new Scanner(System.in);
        
        System.out.println("Enter a number: ");
        int x = cin.nextInt();
        a[x] = 9;
        System.out.println("X: "+ x);
         
        }
       /* catch(InputMismatchException ex)
        {
            System.out.println("Exception Occured: " + ex.toString());
        }
        catch(ArrayIndexOutOfBoundsException ex)
        {
            System.out.println("Array Exception Occured");
        }*/
       catch (Exception ex)
       {
System.out.println("Exception Occured: " + ex.toString());
        }
       
        
        System.out.println("Function ended ....");
    }
    
    static void showArray(int [] x)
    {
        for (int num:x)
      //  for (int i=0;i<x.length;i++)
        {
            System.out.printf("%-3d",num );
        }
        System.out.println("");
    }

    static void addArray()
    {
        int [] a = new int[10];
        int [] b = new int [10];
        int [] c = new int[10];
        Random rand = new Random();
        
        for (int i=0;i<a.length;i++)
        {
             a[i] = rand.nextInt(10);
             b[i] = rand.nextInt(10);
        }
        
        showArray(a);
        showArray(b);
        addArray(a,b,c);
        showArray(c);
        
      }
    
    public static void main(String[] args) {
        input();
        //addArray();
        /*
        SecureRandom rand = new SecureRandom();
        int bound = 100;
        int tries = 0;
        int guessNumber = rand.nextInt(bound);
        int user = 10; 
        Scanner cin = new Scanner(System.in);
        do{
            System.out.println("Guess the number between 0 and "+(bound - 1));
            user = cin.nextInt();
           
            tries++;
            if (user == guessNumber)
            {
                System.out.println("Congrats ... You guessed the number in tries: !!! "+  tries);
            }
            else if (user<guessNumber)
                System.out.println("Guess a higher number");
            else 
                System.out.println("Guess a lower number");
            
           // codesignal.com
        }while (user!=guessNumber);*/
        
    }

    private static void addArray(int[] x, int[] y, int [] z) {
        for (int i=0;i<x.length;i++)
            z[i] = x[i] + y[i];
        
    }
}
