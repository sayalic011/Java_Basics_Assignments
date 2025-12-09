package Concept_Implementation;

import java.util.*;

public class Arithematic_exception {
    public static void main(String[] args) {
        try
        {
            Scanner sc= new Scanner(System.in);
            System.out.print("Enter a First Number:");
            int a= sc.nextInt();
            System.out.print("Enter a Secod Number:");
            int b=sc.nextInt();
            int div=a/b;
            System.out.print("Division:"+div);
        }
        catch(ArithmeticException ex)
        {
            System.out.println("Cannot Divide By Zero");
        }
    }
    
}
