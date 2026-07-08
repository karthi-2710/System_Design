package sdp;

public class Main{
    public static void main(String[] args){
        System.out.println("hello");
//        new DBConnection("Connection 1");
//        new DBConnection("Connection 2");
        DBConnection.getConnection("Connection 1");
        DBConnection.getConnection("Connection 2");

    }
}