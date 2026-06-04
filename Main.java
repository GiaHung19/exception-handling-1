import exception.DatabaseException;
import model.DatabaseConnection;
public class Main {
    public static void main(String [] args){
        try(DatabaseConnection db= new DatabaseConnection()){
            db.connect();
            db.executeQuery("DROP table student");
            db.executeQuery("Select * from students");
        } catch(DatabaseException e){  
            System.out.println("Errors"+e.getMessage());
        }
    }
}
