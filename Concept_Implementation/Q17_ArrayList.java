package Concept_Implementation;

import java.util.ArrayList;
import java.util.Iterator;

public class Collection_Array {
    public static void main(String[] args) {
        ArrayList <String>l1= new ArrayList<>();
        l1.add("Sayali");
        l1.add("Sakshi");
        l1.add("Dipali");
        l1.add("Rasika");
        l1.add("Siya");
        //Iterator it=l1.iterator();
        for(String name:l1)
        {
            
                if(name.startsWith("S"))
                {
                    System.out.println(name);
                   
                }
               
            
        }

    }
    
}
