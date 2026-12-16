package part1_basics;

public class User {

    protected int userID;
    protected String username;
    protected int age;

    public User(int userID, String username, int age){
        this.userID = userID;
        this.age = age;
        this.username = username;
    }
    public void displayrofile(){

        System.out.println("User ID: " + userID);
        System.out.println("Username: " +username);
        System.out.println("Age: " + age);
    }
}
