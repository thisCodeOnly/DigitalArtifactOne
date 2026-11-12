import java.util.ArrayList;

public class User {
    
    static ArrayList<User> users = new ArrayList<User>(); //create an array list to hold the users
    //acceesible variables from job class
    int userID = 0; //user ID in system - user ID
    String firstName = "First name"; //first name of the person requesting the job
    String lastName = "Last name"; //last name of the person requesting the job
    String email = "email"; //email of the person requesting the job
    String password = "password"; //password of the person requesting the job
    int phoneExtension = 3554; //phone extension of the person requesting the job

    // constructor for User class - this will be used to create a new user when the user registers.
    // The user ID will be generated automatically when the user registers.  
    // The first name will be entered by the user when they register.  
    // The last name will be entered by the user when they register. 
    // The user will be able to update their details when they log in.

    public User(int userID, String email, String firstName, String lastName, String password, int phoneExtension) {
        this.lastName = lastName;
        this.firstName = firstName;
        this.userID = userID;   
        this.email = email;
        this.password = password;
        this.phoneExtension = phoneExtension;
    }




}
