// Subclasses must be substitutable for their parent class without breaking behavior.
//  BAD: Penguin inherits Bird but throws an exception on fly()!
class Bird {
    public void fly() { System.out.println("Flying high!"); }
}
class Penguin extends Bird {
    @Override
    public void fly() { throw new UnsupportedOperationException("Can't fly!"); }
}

//  GOOD: Separate behaviors into interfaces so only flying birds implement fly().
abstract class Bird { }

interface Flyable {
    void fly();
}

class Sparrow extends Bird implements Flyable {
    public void fly() { System.out.println("Sparrow flying!"); }
}

class Penguin extends Bird {
    public void swim() { System.out.println("Penguin swimming!"); }
}