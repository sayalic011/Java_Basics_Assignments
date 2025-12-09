package Coding_Problems;
import java.util.Scanner;

public class Armstrong {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Number:");
        int num=sc.nextInt();
        int sum=0,temp=num;
        int len=String.valueOf(num).length();
        while(temp!=0)
        {
            int digit=temp%10;
            sum+=Math.pow(digit,len);
            temp/=10;
        }
        if(sum==num)
        {
            System.out.println("Number is ArmStrong Number");
        }
        else
        {
            System.out.println("Number is not ArmStrong Number");
        }
    }
    
}
