package Coding_Problems;

import java.util.Scanner;

public class vowelsCount {
    public static void main(String[] args) {
        
    int count=0;
    System.out.println("Enter String:");
    Scanner sc=new Scanner(System.in);
    String str=sc.nextLine();
    String str1=str.toLowerCase();
   
    for(int i=0;i<str.length();i++)
    {
       char ch=str1.charAt(i);
       if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')
       {
          count++;
       }
    }
    System.out.println("Number of Vowels in String:"+ count);
}
    
}
