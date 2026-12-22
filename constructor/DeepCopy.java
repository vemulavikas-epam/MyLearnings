// A deep copy creates a new Student with its own Address.
// Use new Address(other.address) so changing the copy's city leaves the original unchanged.

public class DeepCopyExample {
    static class Address {
        String city;

        Address(String city) {
            this.city = city;
        }

        Address(Address other) {
            this.city = other.city;
        }
    }

    static class Student {
        String name;
        Address address;

        Student(String name, Address address) {
            this.name = name;
            this.address = address;
        }

        Student(Student other) {
            this.name = other.name;
            this.address = new Address(other.address);
        }
    }

    public static void main(String[] args) {
        Student original = new Student("Alice", new Address("New York"));
        Student copy = new Student(original);

        copy.address.city = "London";

        System.out.println("Original: " + original.address.city); // New York
        System.out.println("Copy: " + copy.address.city);         // London
    }
}