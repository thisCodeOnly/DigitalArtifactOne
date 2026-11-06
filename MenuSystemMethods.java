/*This file contains the class and methods for each option in the menu system for the digital artifact */


//this class contains the methods for each option in the menu system for the digital artifact

public class MenuSystemMethods {
    
    //This method prints the menu options to the console
    public static void printMenu(){

        System.out.println("There are four available options...");
        System.out.println("Option 1 Request a new print job");
        System.out.println("Option 2 Check on your current print job");
        System.out.println("Option 3 Update a job order");
        System.out.println("Option 4 Arrange a return of a completed print job");

    }


    //This is menu option 2, which displays the users work place
    public static int option2(){
        //System.out.println("You work for " +companyName +".");
        return 3;
    }

    /*This is menu option 3, which displays how many years until the user can retire
    This method uses a scanner to check if this is the users first job or not and then
    uses their input to calculate the remaining years */


    public static void option3(){

       /*  Scanner scanner = new Scanner(System.in);  */ 
  

        System.out.println("test");
        
    }
    /*This is menu option 4, which displays a motivational message personalised on the number of years the user has been at 
    the company this could be randomised if the greeting should change each time */
    public static void option4(){

        System.out.println("test");
    }


    // Used to catch char or string entry when integer is required
    public static boolean checkTypeInteger(String optionString) {
        try {
            Integer.parseInt(optionString);
            return true; // Input is a valid integer
        } catch (NumberFormatException e) {
            return false; // Input is not a valid integer
        }
    }


}
