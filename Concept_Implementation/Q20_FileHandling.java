package Concept_Implementation;

import java.io.*;

public class Q20_FileHandling {
    public static void main(String[] args) throws IOException {
        String str="This is a test";
        FileWriter fw=new FileWriter("assignment_output.txt");
        BufferedWriter bw= new BufferedWriter(fw);
        for(int i=0;i<str.length();i++)
        {
            bw.write(str.charAt(i));
        }
        bw.close();
        System.out.println("Content written in file");
    }
    
}
