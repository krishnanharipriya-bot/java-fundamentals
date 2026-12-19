// Parent class
class Animal {

    void eat() {
        System.out.println("Animal is eating");
    }
}

// Child class
class Dog extends Animal {

    void bark() {
        System.out.println("Dog is barking");
    }
}

// Main class
public class Inheritance {

    public static void main(String[] args) {

        Dog dog = new Dog();

        // Inherited method
        dog.eat();

        // Child class method
        dog.bark();
    }
}
