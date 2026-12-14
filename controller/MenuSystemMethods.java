package controller;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.OptionalInt;
import java.util.Scanner;
import model.SuperUser;
import model.User;


/*This file contains the class and methods for each option in the menu system for the digital artifact */
//this class contains the methods for each option in the menu system for the digital artifact

public class MenuSystemMethods {
    
    //This method prints the menu options to the console
    public static boolean printMenu(){

        System.out.println("There are seven available options...");
        System.out.println("Option 1 Request a new print job");
        System.out.println("Option 2 Check on your current print job");
        System.out.println("Option 3 Update a job order");
        System.out.println("Option 4 Arrange a return of a completed print job");
        System.out.println("Option 5 Add new user");
        System.out.println("Option 6 Exit the programme");
        System.out.println("Option 7 Update user details (admin only)");
        return true;

    }
    
    // Used to catch char or string entry when integer is required - allows String, char and int inputs 
    //the calling function then casts the integer values as int - i wouldn't do this this way in future 
    // as the are better way to handle input erros with try and catch - 
    public static boolean checkTypeInteger(String optionString) {
        try {
            Integer.parseInt(optionString);
            return true; // Input is a valid integer
        } catch (NumberFormatException e) {
            return false; // Input is not a valid integer
        }
    }

    //used to get a valid integer from the user for menu options, will keep prompting the user 
    // until a valid integer is entered, or the user cancels the operation
    public static OptionalInt integerMenuOption(String prompt, int min, int max, Scanner scanner) {
        
        //Scanner scanner = new Scanner(System.in); //removed as scanner will be passed from the calling method to aid aunotated testing
        int option = 0;
        boolean validInput = false;

        while (!validInput) {
            System.out.println(prompt);
            String input = scanner.nextLine();

            if (MenuSystemMethods.checkTypeInteger(input)) {
                option = Integer.parseInt(input);
                if (option >= min && option <= max) {
                    validInput = true;
                } else {
                    System.out.println("Error - Select enter a number between " + min + " and " + max);

                }
            } else {
                System.out.println("Error - please enter a valid number selection");
                System.out.println("Would you like to try again? (Y/N)");
                String exitCheck = scanner.nextLine().toLowerCase(); 
                if(exitCheck.equalsIgnoreCase ("n") || exitCheck.equalsIgnoreCase ("no")) {
                    System.out.println("Leaving the selected option... ");
                    return OptionalInt.empty();
                }                
                else if(exitCheck.equalsIgnoreCase("y") || exitCheck.equalsIgnoreCase ("yes")){

                    System.out.println("Please try again");//continue the loop

                }else{
                    System.out.println("Input error: No exit selected");
                    //contine with error
                }

            }
        }
        System.out.println(option);
        return OptionalInt.of(option);
        
    }

    
    //method to save the users and jobs array to a file, will be called from the MenuSystem, Job or User class
    //  when the user selects option 1
    public static boolean saveDataToFile(String filename, ArrayList<?> modelArrayList) {   // The '?' functions as a eild card here so both the job and user class can be passes to the save function'
                
        try {
            FileOutputStream fileOut = new FileOutputStream(filename);
            ObjectOutputStream out = new ObjectOutputStream(fileOut);
            out.writeObject(modelArrayList);
            out.close();
            fileOut.close();
            System.out.println("Serialized data is saved in " + filename);
            return true;
        } catch (IOException ex) {
            System.out.println("Error saving users to file: " + ex.getMessage());
            return false;
        }
    }



    //method to load the users and jobs array from a file, will be called from the MenuSystem class
    // first reads the file then uses the  when the user selects option 1
    public static <T> boolean loadDataFromFile(String fileName, ArrayList<T> modelArrayList, Class<T> classType) {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(fileName))) {

            ArrayList<T> loadedList = (ArrayList<T>) in.readObject();
            modelArrayList.clear();
            modelArrayList.addAll(loadedList);
            return true; // Indicate that loading was successful

        } catch (IOException | ClassNotFoundException ex) {
            System.err.println("Error loading " + fileName + ": " + ex.getMessage());
            return false; // Indicate that loading failed
        }
    }
    

    //used to delete a file, will be called from the MenuSystem class if the users.ser or jobs.ser file is not readable and needs to be recreated
    public static boolean deleteFile(String fileName) {
        File file = new File(fileName);
        if (file.exists()) {
            if (file.delete()) {
                System.out.println("Deleted the file: " + file.getName());
                return true;
            } else {
                System.out.println("Failed to delete the file: " + file.getName());
                return false;
            }
        } else {
            System.out.println("File does not exist: " + file.getName());
            return false;
        }
    }


        //Method no longer used as the copyFile method does this 
        // rename file method, used to move and rename the users.ser file as a backup if the admin user isn't found at the start of the program, this will be called from the MenuSystem class
       public static boolean renameSerFile(String oldFileName, String newFileName) {
        
            File oldFile = new File(oldFileName);
            File newFile = new File(newFileName);
            return oldFile.renameTo(newFile);
    } 


    //method to copy a file, will be called from the MenuSystem class if the users.ser or jobs.ser file is not readable and needs to be recreated
    public static boolean copyFile(File source, File destination) {
        try (FileInputStream is = new FileInputStream(source);FileOutputStream in = new FileOutputStream(destination)) {
                byte[] buffer = new byte[1024];
                int length;
                while ((length = is.read(buffer)) > 0) {
                    in.write(buffer, 0, length);
                }
            }catch(IOException ex){
                return false;
            }
        return true;
    }


    //checks if the logged in user is type SuperUser
    public static boolean superUserAccess(User loggedInUser) {
        if (loggedInUser instanceof SuperUser) {
            System.out.println("SuperUser access granted.");
            // Add SuperUser-specific functionality here
            return true;
        } else {
            System.out.println("Access denied. You do not have SuperUser privileges.");
            return false;
        }
    }


}
