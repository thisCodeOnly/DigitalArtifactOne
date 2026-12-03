package model;
import java.util.ArrayList;  //import the ArrayList util
import java.util.Scanner;    //import the Scanner util
import java.io.Serializable;  //import the Serializable util
import controller.MenuSystemMethods; //import the MenuSystemMethods class to save the users array to a file - save and load methods are in this class

public class User implements Serializable {
    
    private static ArrayList<User> users = new ArrayList<User>(); //create an array list to hold the users

    // variables from job class
    private int _userID = 0; //user ID in system - user ID
    private String _userName = "User_name"; //user name in system - user name
    private String _firstName = "First name"; //first name of the person requesting the job
    private String _lastName = "Last name"; //last name of the person requesting the job
    private String _email = "email"; //email of the person requesting the job
    private String _password = "password"; //password of the person requesting the job
    private int _phoneExtension = 3554; //phone extension of the person requesting the job

    // constructor for User class - this will be used to create a new user when the user registers.
    // The user ID will be generated automatically when the user registers.  
    // The first name will be entered by the user when they register.  
    // The last name will be entered by the user when they register. 
    // The user will be able to update their details when they log in.

    public User(int userID, String userName, String email, String firstName, String lastName, String password, int phoneExtension) {
        this._lastName = lastName;
        this._firstName = firstName;
        this._userID = userID;
        this._userName = userName;
        this._email = email;
        this._password = password;
        this._phoneExtension = phoneExtension;
    }

    //GETTERS AND Setters
    
    public String getFirstName(){
        
        return _firstName;

    }

    public String getUserName(){
        return _userName;
    }

    public String getLastName(){
        return  _lastName;
    }

    //getter for the user Array

    public void setUsersArray(ArrayList<User> users) {
        User.users = users;
    }

    public static ArrayList<User> getUsersArray() {
        return users;
    }
    
    //methods and functions below this

    public static void registerUser() {
        //method to collect and enter new user details into the users array, will be called from the MenuSystem class
        //  when the user selects option 1
        
        //loadUsersFromFile("users.ser");  //for testing - load users from file if it exists, otherwise create a new users array
        Scanner scanner =new Scanner(System.in); // create new scanner to listen for system input
        //user will enter name, 
        System.out.println("Registering a new user");
        int newUserID=users.size()+1;  //the new user will be added to the end of the users array
        System.out.println("The new user ID is: " + newUserID);
                
        //System.out.println("Enter user name (first initial and lastnamne with no spaces)");
        String newUsername = " "; //scanner.nextLine();
        
        //The next section of code will check the entered username is unique
         
        boolean usernameUnique = false;  // created a variable to set true to end loop

        do { 
            
            System.out.println("Please enter a unique Username...");
            newUsername=scanner.nextLine();
            usernameUnique=false; //set to false to start the loop, will be set to true if username is taken

            for (int i=0; i<users.size(); i++){
            
                if (users.get(i).getUserName().equals(newUsername)){
                    System.out.println("Username taken. Please enter a unique username");
                    usernameUnique=true;
                    break;

                }

            }
        } while (usernameUnique);

        boolean confirmUserDetails = false;

        do { 
            System.out.println("Enter user email");
            String newEmail = scanner.nextLine();
            System.out.println("Enter user first name");
            String newUserFirstName = scanner.nextLine();
            System.out.println("Enter user last name");
            String newUserLastName = scanner.nextLine();
            System.out.println("Enter new password for user");
            String newPassword = scanner.nextLine();
            System.out.println("Enter user phone extension");
            int newPhoneExt = scanner.nextInt();
            scanner.nextLine(); //clear Enter if cached
            
            System.out.println("Email: " + newEmail + ", First name: " + newUserFirstName + ", Last name: " + newUserLastName + ", Phone extension: " + newPhoneExt); 
            System.out.println("Are these details correct? Y/N");
            String confirm =scanner.nextLine().toLowerCase();
            if (confirm.equals ("y") || confirm.equals ("yes")) {
            
                users.add(new User(newUserID, newUsername,newEmail, newUserFirstName, newUserLastName, newPassword, newPhoneExt));
                MenuSystemMethods.saveDataToFile("data/users.ser", users);  //save the users array to a file once details are confirmed by the user
                confirmUserDetails = true; //set to true to exit the loop if details are correct

            } else if (confirm.equals ("n") || confirm.equals ("no")){ 
                    System.out.println("Please re-enter the details");
                    //code to re-enter details
            }
            else {
                    System.out.println("Error - please enter 'Y' or 'N'");
                    System.out.println("Would you like to try again? (Y/N)");
                    String exitCheck = scanner.nextLine().toLowerCase(); 
                    if(exitCheck.equals ("n") || exitCheck.equals ("no")) {
                    confirmUserDetails = true;
                    System.out.println("Leaving the User Registration function... ");
                    }                
                    else{
                        //continue the loop
                    }

                    //ask use to cancel? or continue?
                    
            }
   
        }while (!confirmUserDetails);
    
    }


    // check the user entered password against the password 
    public boolean checkPassword(String pwAttempt){
        
        return _password.equals(pwAttempt);
    }


    //created this to generate the initia; users.ser file so that i could generate login credentials
    //delete users.ser and uncomment the call for this method from the Main Menu code (ln15) to re-initialise the users for the programme
    public static void createFirstUser() {
        
        System.out.println("Registering a new user");
        int newUserID=users.size()+1;  //the new user will be added to the end of the users array
        users.add( new User (newUserID,"admin", "admin@foo.net", "Main","Admin", "pass", 1000));
        users.add(new User (newUserID+1,"iderby", "iderby@bar.net", "Ian","Derby", "banana", 3554));    
        users.add(new User (newUserID+2,"jbloggs", "jbloggs@baz.net", "Jane","Bloggs", "password2", 3556));    
        users.add(new User (newUserID+3,"user", "user@baz.net", "Main","User", "pass", 3557));    
        
        MenuSystemMethods.saveDataToFile("data/users.ser", users);  //initial save of the users.ser
        System.out.println("Initial user created. Username: admin, Password: pass");
    }

    //not used yet - will be used to update user details when logged in
    public static void userDataEntry(){

        Scanner scanner =new Scanner(System.in);
        
        System.out.println("Enter user email");
        String newEmail = scanner.nextLine();
        System.out.println("Enter user first name");
        String newUserFirstName = scanner.nextLine();
        System.out.println("Enter user last name");
        String newUserLastName = scanner.nextLine();
        System.out.println("Enter new password for user");
        String newPassword = scanner.nextLine();
        System.out.println("Enter user phone extension");
        int newPhoneExt = scanner.nextInt();
        scanner.nextLine();
        new User(0, null, null, null, null, null, 0);    
    
        
    }

    public String toString(){
        
        return "User ID: " + _userID + ", User name: " + _userName + ", First name: " + _firstName + ", Last name: " + _lastName + ", Email: " + _email + ", Phone extension: " + _phoneExtension;

    }


}
