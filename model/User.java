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
        this.users = users;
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
        
        //check username will be unique
        // created a variable to set true to end loop 
        boolean usernameUnique = false;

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
                
        System.out.println("Are these details correct? Y/N");
        String confirm =scanner.nextLine().toLowerCase();
        if (confirm.equals ("y") || confirm.equals ("yes")) {
        
            users.add(new User(newUserID, newUsername,newEmail, newUserFirstName, newUserLastName, newPassword, newPhoneExt));
            MenuSystemMethods.saveDataToFile("data/users.ser", users);  //save the users array to a file once details are confirmed by the user
            confirmUserDetails = true; //set to true to exit the loop if details are correct

        } else if (confirm.equals ("n") || confirm.equals ("no")){ 
                System.out.println("Please re-enter your details");
                //code to re-enter details
        }
        else {
                System.out.println("Error - please enter 'Y' or 'N'");

                //ask use to cancel? or continue?


                
        }

    
        }while (!confirmUserDetails);
    

    }
    /*
    //method to save the users array to a file, will be called from the MenuSystem class
    //  when the user selects option 1
    public static void saveUsersToFile(String filename) {
                
        try {
            FileOutputStream fileOut = new FileOutputStream(filename);
            ObjectOutputStream out = new ObjectOutputStream(fileOut);
            out.writeObject(users);
            out.close();
            fileOut.close();
            System.out.println("Serialized data is saved in " + filename);
        } catch (IOException ex) {
            System.out.println("Error saving users to file: " + ex.getMessage());
        }
    /*
    }
    /*
    //method to load the users array from a file, will be called from the MenuSystem class when the user selects option 1
    public static void loadUsersFromFile(String filename) {
        
        try {
            FileInputStream is = new FileInputStream(filename);
            ObjectInputStream in = new ObjectInputStream(is);
            users = (ArrayList<User>) in.readObject();
            in.close();
            is.close();
            System.out.println("Serialized data is loaded from " + filename);
        } catch (Exception ex) {
            ex.printStackTrace();
            System.out.println("Error loading users from file: " + ex.getMessage());
        }

    }*/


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

    
        
    }


}
