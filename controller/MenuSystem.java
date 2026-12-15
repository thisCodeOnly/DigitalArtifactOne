package controller;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;
import model.Job;    //import the Scanner util
import model.JobReturn;
import model.SuperUser;
import model.User;

public class MenuSystem {
    
    public static void manager() {
        


        Scanner scanner = new Scanner(System.in); // create new scanner to listen for system input
        boolean goodBye=false;  //used to exit the menu loop and end the programme
        boolean loggedIn=false; // used to check if the user has logged in successfully, if not the programme will exit
        String userNameCheck=" Wrong ";
        User loggedInUser =null; // create a variable to hold the logged in user class and set to null, if log in is successful this will be updated
        String firstUser="admin";
        
        /*This section creates the folder structure for the programme data if it doesn't already exist this makes the 
        installation more resiliant and the createDirectories won't create the folders if they already exist*/
        try {

            Files.createDirectories(Path.of("data/backup"));
        } catch (IOException ex) {
            System.out.println("Could not create data folders: " + ex.getMessage());
            return;
        }

        //check users in file are readable and loadDataFromFile returns true; recreate if not - needed for new installations 
        if(MenuSystemMethods.loadDataFromFile("data/users.ser", User.getUsersArray(), User.class)){     //load users from file and checkl if returns true)
                System.out.println("Admin user found, continuing with programme");
                
        }
        else{
            //archive old users.ser to users.bak and recreate
            
                boolean copied = MenuSystemMethods.copyFile(new File("data/users.ser"), new File("data/backup/users.bak"));
                if (copied){
                    System.out.println("Admin user not found, creating new admin user");
                    
                } else{
                    System.out.println("Error creating backup of users file.");
                }
            //delete the problematic users.ser file - usually serialisation error due to an older version of the program
            MenuSystemMethods.deleteFile("data/users.ser");
            //create a new users.ser file
            User.createFirstUser("data/users.ser"); //used to create the first user

        }

        //check jobs in file are readable and returns true (boolean); recreate if not - needed for new installations 
        if(MenuSystemMethods.loadDataFromFile("data/jobs.ser", Job.getJobsArray(), Job.class)){     //load jobs from file and check if returns true)
                System.out.println("Jobs found, continuing with programme");
                
        }
        else{
            //archive old jobs.ser to jobs.bak and recreate
                
                boolean copied = MenuSystemMethods.copyFile(new File("data/jobs.ser"), new File("data/backup/jobs.bak"));
                
                if (copied){
                    System.out.println("Jobs not found, creating new jobs file");
                }else{
                    System.out.println("Error creating backup of jobs file.");
                }
            //delete the problematic jobs.ser file - usually serialisation error due to an older version of the program
            MenuSystemMethods.deleteFile("data/jobs.ser");
            Job.addFirstJobs("data/jobs.ser"); //used to create the first jobs for testing purposes
        }

        System.out.println("Hello and welcome to the 3D Print Job order and tracking system.");
        System.out.println("Default user credentials admin / pass "); //for testing only would delete this for main
        
        // Menu system options - the user will be prompted to select one of the four options below, the relevant method will be called to carry out the option selected
        //MenuSystemMethods.printMenu();
        int loginTry=0;
        do{
            System.out.println("Enter your username to contine...");
            userNameCheck = scanner.nextLine();  // used to login and also used to autogenerate the requesting user fields
            System.out.println("Enter your password to contine...");
            String pwAttempt = scanner.nextLine();
            loginTry++; // used to allow three user / password attempts     
            
            for(User user:User.getUsersArray()){  //for each loop
            
                if(user.getUserName().equals(userNameCheck) && user.checkPassword(pwAttempt)){
                    loggedIn=true;
                    loginTry=4; //if user and password are correct skip the loginTry loop
                    loggedInUser = user;  // save the user class for the logged in user to pass to some methods to reduce the need for the user to re-enter their details
                    break;
                }
            }
        } while (loginTry<=2); //allow three log in attempts, if the user fails to log in after three attempts the programme will exit

        if(loggedIn){
            
            System.out.println("You have logged in successfully");
           
            /*This section starts the menu loop once the initial menu option load has been completed*/
            while(goodBye==false){
        
                int option = 0; // records user selection
        
                /*do used here as a while loop further down returns to this part of the code and the value for option will already 
                have been set*/
                do{
                                
                    System.out.println("Enter your selection");
                    MenuSystemMethods.printMenu();
                    String optionString = scanner.nextLine(); // records user selection
                    
                    while (MenuSystemMethods.checkTypeInteger(optionString)==false){   //runs the method checkTypeInteger to check the input is an integer, if not the user will be prompted enter a selection again until a valid integer is entered
                        System.out.println("Enter your selection");
                        MenuSystemMethods.printMenu();
                        optionString = scanner.nextLine(); // records user selection
                        
                    }
                        option=Integer.parseInt(optionString);  //convert the string to an integer for the switch statement
                        if(option>7 ||option<1){
                            System.out.println(option +" is not a valid choice");
                        }
                        else{
                            //continue
                        }
                    
                }
                while(option >7 || option<1);

                /*Using switch as there are a known number of options and its more efficient than if/else 
                This next section uses the user input to carry out 1 of 7 options, 'default' should never run
                as there's a check for a number 1-7 in the previous 'while' loop
                This section calls the methods from the MenuSystemMethods class to carry out the relevant option selected by the user
                Used the Syntax from the lecture here but the IDE would prefer the switch rule
                */

                switch(option){

                    case 1 : Job.requestJob(scanner, loggedInUser);  //calls the requestJob class to run the main method and pass the jobs array to it
                    //System.out.println();  //used to check the jobs array has been updated correctly                    
                    break;

                    case 2 : Job.findJob(scanner); //Lets the user check the status of a a known job number, the user will be prompted to enter the job number and the details of the job will be displayed
                    break;
                        
                    case 3 : Job.updateJob(scanner); //Lets the user update a job order, the user will be prompted to enter the job number and the details of the job will be displayed, the user can then update the details of the job
                    break;
                
                    case 4 : JobReturn.returnManager(scanner); //Lets the user arrange a return of a completed print job, the user will be prompted to enter the job number and the details of the job will be displayed, the user can then arrange a return of the job
                    break;

                    case 5 : User.registerUser (scanner, "data/users.ser");
                    break;

                    case 6 : System.out.println("You have selected to exit the programme, goodbye");  
                    return;  //causes to programme to exit the menu loop and end the programme

                    case 7 : if(MenuSystemMethods.superUserAccess(loggedInUser)){   // call the update user method if the user logged in is a SuperUser
                        User userToEdit = SuperUser.findUser(scanner, User.getUsersArray());
                        if (userToEdit == null){
                            System.out.println("user not found");
                            break;
                        }
                        else{
                            User.updateUser(userToEdit, scanner);
                            MenuSystemMethods.saveDataToFile("data/users.ser", User.getUsersArray());  //save edits to file
                            break;
                        }
                        
                    }else{
                        System.out.println("You do not have permission to do that");
                        break;
                    }
     
                    default:System.out.println("Error");            
                    break;
                }

                
                String userQuit="maybe";

                /*exit loop to while loop to stay in the 1-6 menu options (stay inside the outer while loop)                   
                or quit the programme, will reject strings which aren't indicitive of yes / no or y/n */
                
                while (!(userQuit.equals ("n") || userQuit.equals ("no") || userQuit.equals ("y") || userQuit.equals ("yes"))){
                    System.out.println("Do you wish to return to the main menu? Yes/No" );
                    userQuit =scanner.nextLine().toLowerCase();
                    //goodBye=false;
                }

                if(userQuit.equals ("n") || userQuit.equals ("no")) {

                    goodBye=true;
                    System.out.println("The programme will exit now. Goodbye!");
                    
                }
                else if(userQuit.equals ("y") || userQuit.equals ("yes")){
                    
                    goodBye=false;
                    //keep running

                }

            }
        
        }
        else{
            System.out.println("You have not logged in successfully, the programme will now exit");
            System.exit(0);
        }
       
    }
         
}


