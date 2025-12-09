package Coding_Problems;
import java.util.Scanner;

public class Fibonacii {
    public static int fib(int num)
    {
        
        if(num==1||num==0)
        {
            return num;
        }
        else
        {
            return fib(num-1)+fib(num-2);
        }
    }
    public static void main(String[] args) {
        int n;
        System.out.println("Enter the number upto which you want Fibonacii series:");
        Scanner sc=new Scanner(System.in);
        n=sc.nextInt();
        for(int i=0;i<n;i++)
        {
            System.out.println("Fibonacii Series for "+i+":"+fib(i));
        }
    }
    
}
