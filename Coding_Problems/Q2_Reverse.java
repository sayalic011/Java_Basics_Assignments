package Coding_Problems;
import java.util.Scanner;

public class Reverse {

   public static String stringReverse(String str)
    {
        String reverse="";
        for(int i=str.length()-1;i>=0;i--)
        {
            reverse+=str.charAt(i);
        }
        return reverse;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter String:");
        String input=sc.nextLine();
        String result=stringReverse(input);
        System.out.println("Reverse String:"+result );

    }
    
}
