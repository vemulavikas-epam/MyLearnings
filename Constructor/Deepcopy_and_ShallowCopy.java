// 1. The nested class representing an Address
class Address {
    String city;

    public Address(String city) {
        this.city = city;
    }

    // Copy constructor for Address (used in Deep Copy)
    public Address(Address other) {
        this.city = other.city;
    }
}

// 2. The Main class containing students
class Student {
    String name;
    Address address; // Nested object reference

    // Standard constructor
    public Student(String name, Address address) {
        this.name = name;
        this.address = address;
    }

    // A) SHALLOW COPY CONSTRUCTOR
    // Copies the reference address directly -> both share the same Address object
    public Student(Student other, boolean isShallow) {
        this.name = other.name;
        this.address = other.address; // SHARED REFERENCE (Shallow)
    }

    // B) DEEP COPY CONSTRUCTOR
    // Creates a brand-new Address object -> complete independence
    public Student(Student other) {
        this.name = other.name;
        this.address = new Address(other.address.city); // NEW OBJECT CREATED (Deep)
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("--- DEMONSTRATING SHALLOW COPY ---");
        Address sharedAddress = new Address("New York");
        Student student1 = new Student("Alice", sharedAddress);

        // Creating student2 using the Shallow Copy constructor
        Student student2 = new Student(student1, true);

        System.out.println("Before modification:");
        System.out.println("Student 1 city: " + student1.address.city); // New York
        System.out.println("Student 2 city: " + student2.address.city); // New York

        // Modify student2's city
        student2.address.city = "London";

        System.out.println("\nAfter modifying Student 2's city (Shallow Copy):");
        System.out.println("Student 1 city: " + student1.address.city); // ⚠️ Changed to London! (Side effect)
        System.out.println("Student 2 city: " + student2.address.city); // London


        System.out.println("\n------------------------------------------------\n");


        System.out.println("--- DEMONSTRATING DEEP COPY ---");
        Address originalAddress = new Address("Paris");
        Student student3 = new Student("Bob", originalAddress);

        // Creating student4 using the Deep Copy constructor
        Student student4 = new Student(student3);

        System.out.println("Before modification:");
        System.out.println("Student 3 city: " + student3.address.city); // Paris
        System.out.println("Student 4 city: " + student4.address.city); // Paris

        // Modify student4's city
        student4.address.city = "Tokyo";

        System.out.println("\nAfter modifying Student 4's city (Deep Copy):");
        System.out.println("Student 3 city: " + student3.address.city); // ✅ Stays Paris! (Safe & Independent)
        System.out.println("Student 4 city: " + student4.address.city); // Tokyo
    }
}