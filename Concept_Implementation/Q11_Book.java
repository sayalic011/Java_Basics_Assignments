package Concept_Implementation;

import java.util.Scanner;

class Info {
    String title,author;
    
    Info(String title,String author)
    {
        this.title=title;
        this.author=author;

    }
    public void displayInfo()
    {
        System.out.println("Title of Book:"+title);
        System.out.println("Author of Book:"+author);
    }
}

public class Book {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the Title of Book:");
        // System.out.println();
       
        String title=sc.nextLine();
        System.out.print("Enter the Author of Book:");
        String author=sc.nextLine();
        Info b1= new Info(title, author);
        b1.displayInfo();

    }

    
}