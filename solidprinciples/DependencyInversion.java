// Depend on abstractions (interfaces), not on concrete details.
//  BAD: RegistrationService is tightly coupled to MySQLDatabase
class MySQLDatabase {
    public void save(String data) { System.out.println("Saved to MySQL"); }
}
class RegistrationService {
    private MySQLDatabase db = new MySQLDatabase(); // Tight coupling!
    public void register(String user) { db.save(user); }
}

//  GOOD: Both depend on the 'Database' interface
interface Database {
    void save(String data);
}

class MySQLDatabase implements Database {
    public void save(String data) { System.out.println("Saved to MySQL"); }
}

class MongoDatabase implements Database {
    public void save(String data) { System.out.println("Saved to MongoDB"); }
}

class RegistrationService {
    private Database db; // Depends on abstraction, not a specific DB!

    public RegistrationService(Database db) {
        this.db = db; // Dependency Injection
    }

    public void register(String user) {
        db.save(user);
    }
}