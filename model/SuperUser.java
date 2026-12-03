package model;
import java.io.Serializable;

public class SuperUser extends User implements Serializable {
    
    private int _isSuperUser; //flag for super user to lock some functions in the system
    private int _isAdmin; //flag for admin to lock some functions in the system

    //Constructor for SuperUser class - this will be used to create a new super user when the user registers.
    public SuperUser(int userID, String userName, String email, String firstName, String lastName, String password, int phoneExtension) {
        super(userID, userName, email, firstName, lastName, password, phoneExtension);
        this._isSuperUser = _isSuperUser;
        this._isAdmin = _isAdmin;

    }

    //getts and setters for the super user and admin flags
    public int getIsSuperUser() {
        return _isSuperUser;
    }

    public void setIsSuperUser(int isSuperUser) {
        this._isSuperUser = isSuperUser;
    }

    public int getIsAdmin() {
        return _isAdmin;
    }

    public void setIsAdmin(int isAdmin) {
        this._isAdmin = isAdmin;
    }

    public String toString() {
        return super.toString() + ", Is Super User: " + _isSuperUser + ", Is Admin: " + _isAdmin;
    }
    

}
