// Don't force clients to depend on methods they don't use.
//  BAD: Fat interface forces Robot to implement eat() and sleep()
interface Worker {
    void work();
    void eat();
    void sleep();
}
class Robot implements Worker {
    public void work() { System.out.println("Working..."); }
    public void eat() { /* Useless code / Exception */ }
    public void sleep() { /* Useless code / Exception */ }
}

//  GOOD: Segregated interfaces
interface Workable { void work(); }
interface Feedable { void eat(); }

class Human implements Workable, Feedable {
    public void work() { System.out.println("Human working"); }
    public void eat() { System.out.println("Human eating"); }
}

class Robot implements Workable {
    public void work() { System.out.println("Robot working"); }
}