package model;
import java.util.ArrayList;  //import the ArrayList util
import java.util.OptionalInt;
import java.util.Scanner;    //import the Scanner util
import java.io.Serializable;  //import the Serializable util
import controller.MenuSystemMethods; //import the MenuSystemMethods class to save the users array to a file - save and load methods are in this class

public class User implements Serializable {
    
    private static final long serialVersionUID=26182389;  //defined serialisation for class
    private static ArrayList<User> users = new ArrayList<User>(); //create an array list to hold the users

    // variables from job class
    private int _userID = 0; //user ID in system - user ID
    private String _username = "User_name"; //user name in system - user name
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

    public User(int userID, String username, String email, String firstName, String lastName, String password, int phoneExtension) {
        
        this._userID = userID;
        this._username = username;
        this._email = email;
        this._lastName = lastName;
        this._firstName = firstName;
        this._password = password;
        this._phoneExtension = phoneExtension;
    }

    //GETTERS AND Setters
    
    public String getUserName(){
        return _username;
    }

    public String getFirstName(){
        return _firstName;
    }

    public String getLastName(){
        return  _lastName;
    }

    // check the user entered password against the password 
    public boolean checkPassword(String pwAttempt){
        return _password.equals(pwAttempt);
    }


    public void setUsername(String username){
        this._username = username;
    }

    public void setEmail(String email){
        this._email = email;
    }

    public void setLastName(String lastName){
        this._lastName = lastName;
    }

    public void setFirstName(String firstName){
        this._firstName = firstName;
    }

    public void setPassword(String password){
        this._password = password;
    }

    public void setPhoneExtension(int phoneExt){
        this._phoneExtension = phoneExt;
    }


    //getter/setter for the user Array

    public void setUsersArray(ArrayList<User> users) {
        User.users = users;
    }

    public static ArrayList<User> getUsersArray() {
        return users;
    }

    
    
    //methods and functions below this
    
    public static boolean registerUser(String fileName) {
        //method to collect and enter new user details into the users array, will be called from the MenuSystem class
        //  when the user selects option 1
        
        //loadUsersFromFile("users.ser");  //for testing - load users from file if it exists, otherwise create a new users array
        Scanner scanner =new Scanner(System.in); // create new scanner to listen for system input
 
        // temporary arrayList where user details are added, then edited if required before being 
        // moved to the users Array and saved to the data file        
        ArrayList<User> dataEntry = new ArrayList<User>(); 

        //return boolean outcome - true - added user false = no user added
        boolean addedUser = false;
        boolean confirmUserDetails = false;


        System.out.println("Registering a new user");
        int newUserID=users.size()+1;  //the new user will be added to the end of the users array
        System.out.println("The new user ID is: " + newUserID);


        //System.out.println("Enter user name (first initial and lastnamne with no spaces)");
        String newUsername = " "; //scanner.nextLine();

        //The next section of code will check the entered username is unique
        boolean usernameUnique = false;  // created a variable to set true to end loop
        int attempt = 0;
        do { 
            
            System.out.println("Please enter a unique Username...");
            newUsername=scanner.nextLine();
            usernameUnique=false; //set to false to start the loop, will be set to true if username is taken

            for (int i=0; i<users.size(); i++){
            
                if (users.get(i).getUserName().equals(newUsername)){
                    System.out.println("Username taken " + (5-attempt) + " attempts remaining" );
                    usernameUnique = false;
                    break;

                } else{
                    usernameUnique = true;
                }

            } attempt++;
        } while (!usernameUnique && attempt < 6);

        if (usernameUnique){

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
                OptionalInt phoneExtension = MenuSystemMethods.integerMenuOption("Enter a Phone extension between 1000 and 9999 ", 1000, 9999, scanner);
                if (!phoneExtension.isPresent()) {
                    System.out.println("User registration cancelled.");
                    return false;
                }
                int newPhoneExt = phoneExtension.getAsInt();
                //scanner.nextLine(); //clear Enter if cached
                dataEntry.add(new User(newUserID, newUsername, newEmail,  newUserFirstName, newUserLastName,newPassword, newPhoneExt )); 
                
                System.out.println("Email: " + newEmail + ", First name: " + newUserFirstName + ", Last name: " + newUserLastName + ", Phone extension: " + newPhoneExt); 
                System.out.println("Are these details correct? Y/N");
                String confirm =scanner.nextLine().toLowerCase();
                if (confirm.equals ("y") || confirm.equals ("yes")) {
                
                    users.add(new User(newUserID, newUsername,newEmail, newUserFirstName, newUserLastName, newPassword, newPhoneExt));
                    MenuSystemMethods.saveDataToFile(fileName, users);  //save the users array to a file once details are confirmed by the user
                    confirmUserDetails = true; //set to true to exit the loop if details are correct
                    addedUser = true;
                    

                } else{ 

                    String prompt = "Press 1 to exit without adding the new user\nPress 2 to edit a detail";
                    OptionalInt selectedOption = MenuSystemMethods.integerMenuOption(prompt, 1, 2, scanner);
                    if (!selectedOption.isPresent()) {
                        System.out.println("User registration cancelled.");
                        return false;
                    }

                    switch (selectedOption.getAsInt()){

                        case 1 : confirmUserDetails =true;
                        addedUser = false;
                        break;
                    
                        case 2 :
                        if (!updateUser(dataEntry.get(0), scanner)) {
                            dataEntry.clear();
                            confirmUserDetails = true;
                            addedUser = false;
                            break;
                        }
                        System.out.println(dataEntry);  //Printing the edited details to console
                        System.out.println("Are these details now correct? Y/N ");
                        confirm=scanner.nextLine();
                        if (confirm.equals ("y") || confirm.equals ("yes")) {
                            users.addAll(dataEntry); // copy all (but there's only one user) across to the users ArrayList
                            dataEntry.clear(); // clear the dataEntry method
                            MenuSystemMethods.saveDataToFile(fileName, users);
                            confirmUserDetails = true;
                            addedUser = true;
                        }else{ 
                            
                            System.out.println("No changes made, exiting add user function...");
                            dataEntry.clear(); // clear the dataEntry method
                            confirmUserDetails = true;
                            addedUser = false;
                        }
                        
                    }
                
                }
                    
            }while (!confirmUserDetails);
        }
        return addedUser;
        
    
    }



    //Used to update user details for users and dataEntry arrays if details are incorrect  
    public static boolean updateUser(User user, Scanner scanner){

        //Scanner scanner = new Scanner(System.in); pass from the calling method to aid with automated testing will remove once testing complete
        boolean exitLoop = false;
        String extPrompt ="Enter new phone extension between 1000 and 9999";
        
        do{
            System.out.println(user);
            String prompt = "Which entry would you like to amend?\n1. Email\n2. First name\n3. Last name\n4. Password\n5. Phone extension\n6. Change all details\n7. Exit the edit user details function";
            OptionalInt selectedOption = MenuSystemMethods.integerMenuOption(prompt, 1, 7, scanner);
            if (!selectedOption.isPresent()) {
                System.out.println("User edit cancelled.");
                return false;
            }
            int option = selectedOption.getAsInt();
            

            switch(option){

                case 1 : System.out.println("Enter new email");
                String email = scanner.nextLine();
                user.setEmail(email);
                break;

                case 2 : System.out.println("Enter new first name");    
                String first = scanner.nextLine();
                user.setFirstName(first);
                break;

                case 3 : System.out.println("Enter new Last Name");
                String last = scanner.nextLine();
                user.setLastName(last);
                break;

                case 4: System.out.println("Enter new Password");
                String password = scanner.nextLine();
                user.setPassword(password);
                break;

                case 5: OptionalInt phoneExtension = MenuSystemMethods.integerMenuOption(extPrompt, 1000, 9999, scanner);
                if (!phoneExtension.isPresent()) {
                    System.out.println("Phone extension update cancelled.");
                    return false;
                }
                int phoneExt = phoneExtension.getAsInt();
                user.setPhoneExtension(phoneExt);
                break;

                case 6: {
                    System.out.println("Enter new email");
                    String updatedEmail = scanner.nextLine();
                    System.out.println("Enter new first name");
                    String updatedFirstName = scanner.nextLine();
                    System.out.println("Enter new Last Name");
                    String updatedLastName = scanner.nextLine();
                    System.out.println("Enter new Password");
                    String updatedPassword = scanner.nextLine();
                    OptionalInt updatedPhoneExtension = MenuSystemMethods.integerMenuOption(extPrompt, 1000, 9999, scanner);
                    if (!updatedPhoneExtension.isPresent()) {
                        System.out.println("User edit cancelled.");
                        return false;
                    }
                    user.setEmail(updatedEmail);
                    user.setFirstName(updatedFirstName);
                    user.setLastName(updatedLastName);
                    user.setPassword(updatedPassword);
                    user.setPhoneExtension(updatedPhoneExtension.getAsInt());
                }
                break;

                case 7 : exitLoop = true;
                break;

            } 

        }while (!exitLoop);
        return true;

    }


    //created this to generate the initia; users.ser file so that i could generate login credentials
    //delete users.ser and uncomment the call for this method from the Main Menu code (ln15) to re-initialise the users for the programme
    public static boolean  createFirstUser(String fileLocation) {
        
        System.out.println("Registering new users ");
        int newUserID=users.size()+1;  //the new user will be added to the end of the users array
        users.add(new SuperUser (newUserID,"admin", "admin@foo.net", "Main","Admin", "pass", 1000, true));
        users.add(new User (newUserID+1,"ianD", "iderby@bar.net", "Ian","D", "banana", 3554));    
        users.add(new User (newUserID+2,"jbloggs", "jbloggs@baz.net", "Jane","Bloggs", "password2", 3556));    
        users.add(new User (newUserID+3,"user", "user@baz.net", "Main","User", "pass", 3557));    
        
        MenuSystemMethods.saveDataToFile(fileLocation, users);  //initial save of the users.ser
        System.out.println("Users have now been loaded and saved ");
        System.out.println("Initial user created. Username: admin, Password: pass");
        return true;
    }


    public String toString(){
        
        return "User ID: " + _userID + ", User name: " + _username + ", First name: " + _firstName + ", Last name: " + _lastName + ", Email: " + _email + " , Password: " + _password +", Phone extension: " + _phoneExtension;

    }


}
