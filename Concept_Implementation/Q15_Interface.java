package Concept_Implementation;

interface Drivable
{
    void startEngine();
    void stopEngine();
}
class Car implements Drivable
{
    public void startEngine()
    {
        System.out.println("Engine Started");

    }
    public void stopEngine()
    {
        System.out.println("Engine Stopped");
    }
}
public class Vehicle {
    public static void main(String[] args) {
        Drivable d1=new Car();
        d1.startEngine();;
        d1.stopEngine();
    }
}
