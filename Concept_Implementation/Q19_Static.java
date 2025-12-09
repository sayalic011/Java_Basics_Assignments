package Concept_Implementation;

class Increment
{
    static int count=0;
     Increment()
     {
        count++;
        System.out.println("Total Object Created:"+count);
     }
}
public class Counter {
    public static void main(String[] args) {
       Increment t1=new Increment();
       Increment t2=new Increment();

    }
    
}
