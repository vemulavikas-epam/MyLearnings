// A shallow copy creates a new Student but shares the original Address.
// Use this.address = other.address when both students should share city changes.

public class ShallowCopyExample {
    static class Address {
        String city;

        Address(String city) {
            this.city = city;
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
            this.address = other.address;
        }
    }

    public static void ShallowCopy (String[] args) {
        Student original = new Student("Alice", new Address("New York"));
        Student copy = new Student(original);

        copy.address.city = "London";

        System.out.println("Original: " + original.address.city); // London
        System.out.println("Copy: " + copy.address.city);         // London
    }
}