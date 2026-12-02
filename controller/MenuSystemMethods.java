package controller;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

//package model;
//import model.Job;
//import model.User;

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
        System.out.println("Option 5 Add new user");
        System.out.println("Option 6 Exit the programme");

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

    //rename file method, used to rename the users.ser file as a backup if the admin user isn't found at the start of the program, this will be called from the MenuSystem class
    public static boolean renameSerFile(String oldFileName, String newFileName) {
        File oldFile = new File(oldFileName);
        File newFile = new File(newFileName);
        return oldFile.renameTo(newFile);
    }

    //method to save the users and jobs array to a file, will be called from the MenuSystem, Job or User class
    //  when the user selects option 1
    public static void saveDataToFile(String filename, ArrayList<?> modelArrayList) {   // The '?' functions as a eild card here so both the job and user class can be passes to the save function'
                
        try {
            FileOutputStream fileOut = new FileOutputStream(filename);
            ObjectOutputStream out = new ObjectOutputStream(fileOut);
            out.writeObject(modelArrayList);
            out.close();
            fileOut.close();
            System.out.println("Serialized data is saved in " + filename);
        } catch (IOException ex) {
            System.out.println("Error saving users to file: " + ex.getMessage());
        }
    }

    //method to load the users and jobs array from a file, will be called from the MenuSystem class
    // first reads the file then uses the  when the user selects option 1
    public static <T> boolean loadDataFromFile(String fileName, ArrayList<T> modelArrayList) {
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
    
    
    
    /*public static void loadDataFromFile(String fileName, ArrayList<?> modelArrayList) {  // The '?' functions as a eild card here so both the job and user class can be passes to the load function'
        try {
            FileInputStream is = new FileInputStream(fileName);
            ObjectInputStream in = new ObjectInputStream(is);
            modelArrayList = (ArrayList<?>) in.readObject();
            in.close();
            is.close();
        } catch (Exception ex) {
            System.out.println("No existing " + fileName + " data found, starting with an empty list.");
        }
    

    }*/

    public static void copyFile(File source, File destination) throws IOException {
        try (FileInputStream is = new FileInputStream(source);
             FileOutputStream in = new FileOutputStream(destination)) {
            byte[] buffer = new byte[1024];
            int length;
            while ((length = is.read(buffer)) > 0) {
                in.write(buffer, 0, length);
            }
        }
    }

    public static void deleteFile(String fileName) {
        File file = new File(fileName);
        if (file.exists()) {
            if (file.delete()) {
                System.out.println("Deleted the file: " + file.getName());
            } else {
                System.out.println("Failed to delete the file: " + file.getName());
            }
        } else {
            System.out.println("File does not exist: " + file.getName());
        }
    }


    


}
