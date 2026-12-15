//Quick Golden Rules to Remember:
//First Line Rule: Whether you use this() or super(), it must always be the very first line inside the constructor.
//No Loops: Never let constructors call each other in an endless loop (e.g., A calls B, and B calls A), or your program will crash with a StackOverflowError.


class Animal {
    String name;

    public Animal(String name) {
        this.name = name;
    }
}

class Dog extends Animal {
    String breed;

    public Dog(String name, String breed) {
        super(name); // Calls the parent (Animal) constructor first!
        this.breed = breed;
    }
}




class User {
    String name;
    int age;

    // Constructor 1: Fully loaded (2 arguments)
    public User(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Constructor 2: Only name provided (1 argument)
    public User(String name) {
        // Chains to Constructor 1, setting a default age of 18
        this(name, 18);
    }
}