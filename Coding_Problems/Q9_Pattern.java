package Coding_Problems;

import java.util.Scanner;

public class Q9_Pattern {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int i,j,rows;
        System.out.println("Enter the Number of rows:");
        rows=sc.nextInt();
        for(i=1;i<=rows;i++)
        {
            for(j=1;j<=i;j++)
            {
                System.out.print("*");
            }
            System.out.println();
        }

    }

    
}
