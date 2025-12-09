package Coding_Problems;
import java.util.Scanner;

public class binarySearch {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the Size of Array:");
        int size=sc.nextInt();
        int arr[]=new int[size];
        System.out.println("Enter Array Elements in Sorted Order:");
        for(int i=0;i<size;i++)
        {
           arr[i]=sc.nextInt();
        }
        System.out.println("Enter the Element You Want to Search:");
        int num=sc.nextInt();
        Boolean isFind=false;
        for(int i=0;i<size;i++)
        {
            if(arr[i]==num)
            {
                isFind=true;
                System.out.println("Number Found at index "+i);
                break;
            }
           
        }
        if(isFind==false)
        {
            System.out.println("Number Not Present");
        }
        
    }
    
}
