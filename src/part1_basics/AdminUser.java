package part1_basics;

public class AdminUser extends User{

    public AdminUser(int userID, String username, int age){
        super(userID, username, age);
    }
    public void deletePost(){
        System.out.println(username +" deleted a post.");
    }

}
