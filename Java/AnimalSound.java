// Code to demonstrate method overriding in Java
class Animal{
    public void makeSound(){
        System.out.println("Animal Sound");
    }
}

class Cat extends Animal{
    public void makeSound(){
        System.out.println("Bark!");
    }
}

public class AnimalSound{
    public static void main(String[] args){
        Cat myCat = new Cat();
        Animal myAnimal = new Animal();
        myCat.makeSound();
        myAnimal.makeSound();
    }
}