/*This file contains the class and methods for each option in the menu system for the digital artifact */

import java.util.Scanner;  //used to collect user input for option 3, to check if this is the users first job or not.


//this class contains the methods for each option in the menu system for the digital artifact

public class MenuSystemMethods {
    
    //This is menu option 1, which displays the users full name
    public static void option1(String firstName, String lastName){
        System.out.println(firstName+ " " +lastName);
    }


    //This is menu option 2, which displays the users work place
    public static void option2(String companyName){
        System.out.println("You work for " +companyName +".");
    }

    /*This is menu option 3, which displays how many years until the user can retire
    This method uses a scanner to check if this is the users first job or not and then
    uses their input to calculate the remaining years */


    public static void option3(int yearsAtCompany, int totalYearsWorked){

        Scanner scanner = new Scanner(System.in);     // could change to 'global' scanner but this is a localised scanner for this method only
        System.out.println("Is this your first job? (y/n)");
        String checkYears = scanner.nextLine().toLowerCase();

        if (checkYears.equals("no") || checkYears.equals("n")){

            System.out.println("How many years have you worked in total?");
            totalYearsWorked=scanner.nextInt();
            scanner.nextLine();
            System.out.println("Most people work for 35 years, you have " + (35-totalYearsWorked) + " years to go.");
            //add in option for year for one year and/or  for retire this year
            //scanner1.close();

        }
        else
            System.out.println("Most people work for 35 years, you have " + (35-yearsAtCompany) + " years to go.");
        
    }
    /*This is menu option 4, which displays a motivational message personalised on the number of years the user has been at 
    the company this could be randomised if the greeting should change each time */
    public static void option4(String firstName, String lastName, String companyName, int yearsAtCompany){

        if(yearsAtCompany<2){
            System.out.println(firstName +", growth happens outside your comfort zone; don't be afraid to venture out.");
        }
        else if(yearsAtCompany>=2 && yearsAtCompany<=5){
            System.out.println("When you look back at your time with " + companyName + ", it won't be in anger, " +firstName +". ");
        }
        else{
            System.out.println("You miss 100% of the shots you don't take. - Michael Scott. -" + firstName + " " +lastName +".");
        }
    }




}
