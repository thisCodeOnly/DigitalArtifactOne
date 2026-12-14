package model;
import java.io.Serializable;
import java.util.Scanner;

public class SuperUser extends User implements Serializable {
    
    private static final long serialVersionUID=26182389; //defined serialisation for class

    //private boolean  _isSuperUser; //flag for super user to lock some functions in the system
    private boolean _isAdmin; //flag for admin to lock some functions in the system

    //Constructor for SuperUser class - this will be used to create a new super user when the user registers.
    public SuperUser(int userID, String userName, String email, String firstName, String lastName, String password, int phoneExtension, boolean isAdmin) {
        super(userID, userName, email, firstName, lastName, password, phoneExtension);
        //this._isSuperUser = _isSuperUser;
        this._isAdmin = isAdmin;

    }

    //getters and setters for the super user and admin flags
    
    /*public int getIsSuperUser() {
        return _isSuperUser;
    }

    public void setIsSuperUser(int isSuperUser) {
        this._isSuperUser = isSuperUser;
    }*/

    public boolean getIsAdmin() {
        return _isAdmin;
    }

    public void setIsAdmin(boolean isAdmin) {
        this._isAdmin = isAdmin;
    }

    public String toString() {
        return super.toString() +  ", Is Admin: " + _isAdmin;
    }
    

    // method to find a user based on the username whihc an admin can then edit 
    // username must be known
    public static User findUser(Scanner scanner){
       
    while (true) {
        System.out.println("Please enter the username of the user you want to edit");
        String usernameCheck = scanner.nextLine();

        for (User user : User.getUsersArray()) {
            if (usernameCheck.equalsIgnoreCase(user.getUserName())) {
                return user;
            }
        }

        System.out.println("Username not found. Try again? (Y/N)");
        String retry = scanner.nextLine();
        if (retry.equalsIgnoreCase("n") || retry.equalsIgnoreCase("no")) {
            return null;
        }
        
        }
    }

}
