package Coding_Problems;

import java.util.Scanner;

public class Factorial {
    public static int fact(int n)
    {
        if(n==1 || n==0)
        {
            return n;
        }
        else
        {
            return n*fact(n-1);
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the Number:");
        int n=sc.nextInt();
        System.out.println("Factorial of "+n+":"+fact(n));
        
        
    }
    
}
