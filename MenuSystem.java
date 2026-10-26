import java.util.Scanner;    //import the Scanner util

public class MenuSystem {
    
    public static void main(String[] args) {
        
    Scanner scanner = new Scanner(System.in); // create new scanner to listen for system input
    
    System.out.println("Hello and welcome to the programme. Before we start, lets collect some data about you. ");
    System.out.println("What is your first name?");
    String firstName = scanner.nextLine();
    System.out.println("What is your surname? ");
    String lastName = scanner.nextLine();
    System.out.println("Where do you work?");
    String companyName =scanner.nextLine();
    System.out.println("How many years have you worked for " + companyName + "?");  
    int yearsAtCompany = scanner.nextInt();  //will break with InputMismatchException if string or float is entered here 
    int totalYearsWorked =yearsAtCompany;  //used to find retirement age if this isn't the users first job
    boolean goodBye=false;
 
    System.out.println("Ok, all information has been gathered. ");

    /*the below section prints out all the variables in a readable format some logic to sort the time specific text output for more than one year, one year, and less than one year*/
    if (yearsAtCompany>1){ 
        System.out.println("Welcome to the programme "+ firstName + " " + lastName+". Congratulations on working for " + companyName +" for " + yearsAtCompany +" years.");
        System.out.println("Now, let's begin… ");
         }

    if(yearsAtCompany==1){
        System.out.println("Welcome to the programme "+ firstName + " " + lastName+". Congratulations on working for " + companyName +" for " + yearsAtCompany +" year.");
        System.out.println("Now, let's begin… ");
        }   

    else if(yearsAtCompany<1){
        System.out.println("Welcome to the programme "+ firstName + " " + lastName+". Good luck in your new role with " + companyName +", which you joined this year." /*+ yearsAtCompany +" year."*/);
        System.out.println("Now, let's begin… ");
        }
    
    //could add a check with the user that the input data is correct.

    System.out.println("There are four available options, please make a selection...");
    System.out.println("Option 1 Display your full name");
    System.out.println("Option 2 View your work place");
    System.out.println("Option 3 See how many years until you can retire");
    System.out.println("Option 4 Hear some personalised words of encouragement");

    

    /*This section starts the menu loop once the data has been recorded*/
    while(goodBye==false){
        //System.out.println("Enter your selection");
    int option =0; // records user selection
       // scanner.nextLine();

    /*do used here as a while loop further down returns to this part of the code and the value for option will already 
     have been set*/
        do{
                        
            System.out.println("Enter your selection");
            option =scanner.nextInt(); // records user selection
            scanner.nextLine();
            
            if(option>4 ||option<1){
                System.out.println(option +" is not a valid choice");
            }
            else{
                //continue
            }

        }
        while(option >4 || option<1);

        /*Using switch as there are a known number of options and its more efficient than if/else 
            
        This next section uses the user input to carry out 1 of 4 options, 'default' should never run
        as there's a check for a number 1-4 in the previous 'while' loop

        This section calls the methods from the MenuSystemMethods class to carry out the relevant option selected by the user

        Used the Syntax from the lecture here but the IDE would prefer the switch rule
        */

        switch(option){

            case 1 : MenuSystemMethods.option1(firstName, lastName);
            break;

            case 2 : MenuSystemMethods.option2(companyName);
            break;
                
            case 3 : MenuSystemMethods.option3(yearsAtCompany, totalYearsWorked);
            break;
           
            case 4 : MenuSystemMethods.option4(firstName, lastName, companyName, yearsAtCompany);
            break;
            
            default:System.out.println("Error");            
            
            break;
            }

            
            String userQuit="maybe";

            /*exit loop to while loop to stay in the 1-4 menu options (stay inside the outer while loop)                   
            or quit the programme, will reject strings which aren't indicitive or yes / no including y/n */
            //System.out.println("Do you wish to proceed? Yes/No" );
            //String userQuit =scanner.nextLine().toLowerCase();

            while (!(userQuit.equals ("n") || userQuit.equals ("no") || userQuit.equals ("y") || userQuit.equals ("yes"))){
                System.out.println("Do you wish to proceed? Yes/No" );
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
    

}
