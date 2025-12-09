package Concept_Implementation;

import java.util.HashMap;
import java.util.Map;

public class Collection_HashMap {
    public static void main(String[] args) {
        Map<String,String> capitals=new HashMap<>();
        capitals.put("India","New Delhi");
        capitals.put("Japan", "Tokyo");
        capitals.put("Canda", "Ottawa");
        //System.out.println(capitals);

        for(Map.Entry<String,String>entry:capitals.entrySet())
        {
            System.out.println(entry.getKey()+":"+entry.getValue());
        }
    }
    
}
