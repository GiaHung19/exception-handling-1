package model;
import exception.DatabaseException;
public class DatabaseConnection implements AutoCloseable{
    private boolean connected =false;
    public void connect (){
        System.out.println("Connected to DB");
        connected =true;
    }
    public void executeQuery(String query){
        if(!connected) throw new DatabaseException("Errors: Not connected to database");
        if(query.contains("DROP")){
            throw new DatabaseException("Query mustn't contain DROP");
        }
        System.out.println("Executing: "+query);
    }

    @Override
    public void close(){
        System.out.println("Resource closed");
        connected=false;
    }
}