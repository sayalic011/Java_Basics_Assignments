package Concept_Implementation;

class Animal
{
    public void makeSound()
    {
        System.out.println("Every Animal Has it's Different Sound");
    }
}
class Dog extends Animal
{
    public void makeSound()
    {
        System.out.println("Dog Says Bow Boww");
    }
}
public class Animal_info {
    public static void main(String[] args) {
        Animal a1=new Animal();
        a1.makeSound();
        Animal a2=new Dog();
        a2.makeSound();
        // Dog d1=new Dog();
        // d1.makeSound();

    }
}
