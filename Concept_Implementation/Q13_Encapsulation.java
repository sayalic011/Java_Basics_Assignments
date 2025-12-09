package Concept_Implementation;

import java.util.Scanner;

class BookInfo {
    private String title;

    public void setTitle(String title) {
        this.title = title;
    }

    public String getTitle() 
    {
        return title;
    }
}

public class bookData {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter title:");
        String title = sc.nextLine();

        BookInfo b1 = new BookInfo();
        b1.setTitle(title);

        System.out.print("Book Title: ");
        System.out.println(b1.getTitle());  
    }
}
