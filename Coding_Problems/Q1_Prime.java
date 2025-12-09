package Coding_Problems;

import java.util.*;

public class Q1_Prime {
    public static void main(String[] args) {
        int n;
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter Number:");
        n=sc.nextInt();
        boolean isPrime=true;
        if(n==0||n==1)
        {
            isPrime=false;
        }
        else
        {
            for(int i=2;i<=n/2;i++)
            {
                if(n%i==0)
                {
                    isPrime=false;
                    break;
                }
            }
        }
        if(isPrime)
        {
            System.out.println("Number is Prime:"+n);
        }
        else
        {
            System.out.println("Number is NOT Prime:"+n);
        }
    }
}