interface Database { void save(String data);
    }
class MySQLDatabase implements Database {
    public void save(String data){System.out.println("Saving to MySQL: "+data);} }
class MongoDBDatabase implements Database {
    public void save(String data){System.out.println("Saving to MongoDB: "+data);} }
class OrderProcessor { private final Database database;
    OrderProcessor(Database database){this.database=database;} public void processOrder(String order){database.save(order);} }

public class Main {
    public static void main(String[] args) {
        new OrderProcessor(new MySQLDatabase()).processOrder("Données à sauvegarder");
        new OrderProcessor(new MongoDBDatabase()).processOrder("Données à sauvegarder");
    }
}
