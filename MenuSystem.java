import java.util.Scanner;    //import the Scanner util

public class MenuSystem {
    
    public static void main(String[] args) {
        
    Scanner scanner = new Scanner(System.in); // create new scanner to listen for system input
    
    System.out.println("Hello and welcome to the 3D Print Job order and tracking system.");
    boolean goodBye=false;
    String[] users = {"iderby", "jbloggs", "hsimpson"};  //used to autheniticate users who can make changes via the 'Update job' option
    String[] passwords = {"pass1", "pass2", "pass3"};    //used to autheniticate users who can make changes via the 'Update job' option
    int[][][] jobs = {{{1}, {2}, {3}}, {{0}, {1}, {2}}, {{0}, {1}, {2}}};  //job numbers in system - job number, number of days to complete, last updated by and date of last update for the job
    //jobDescription array of the jobs (index linked)) - the index will link to the index of the job number, the user requesting, last updated by and date of last update for the job
    String[][] jobsDescription = {{"Job 1 - 3D print of a car", "Job 2 - 3D print of a house", "Job 3 - 3D print of a boat"}, {"Description for Job 1", "Description for Job 2", "Description for Job 3"}};  
    
    //status of the job - the index will link to the index of the job number, the user requesting, last updated by and date of last update for the job 
    String[] status = {"Requested", "Accepted", "In progress", "Completed", "Awaiting collection", };  
    int[] jobStatus = {0, 1, 2};  //the index will link to the index of the job number and the status field
    

   //Menu system options - the user will be prompted to select one of the four options below, the relevant method will be called to carry out the option selected
    System.out.println("There are four available options...");
    System.out.println("Option 1 Request a new print job");
    System.out.println("Option 2 Check on your current print job");
    System.out.println("Option 3 Update a job order");
    System.out.println("Option 4 Arrange a return of a completed print job");
  
    /*This section starts the menu loop once the initial menu option load has been completed*/
    while(goodBye==false){
        //System.out.println("Enter your selection");
    int option = 0; // records user selection
       // scanner.nextLine();

    /*do used here as a while loop further down returns to this part of the code and the value for option will already 
     have been set*/
        do{
                        
            System.out.println("Enter your selection");
            String optionString = scanner.nextLine(); // records user selection
            //scanner.nextLine();
            
            while (MenuSystemMethods.checkTypeInteger(optionString)==false){   //runs the method checkTypeInteger to check the input is an integer, if not the user will be prompted enter a selection again until a valid integer is entered
                System.out.println("Enter your selection");
                optionString = scanner.nextLine(); // records user selection
            //scanner.nextLine();
                
            }
                option=Integer.parseInt(optionString);  //convert the string to an integer for the switch statement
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

            case 1 : RequestJob.main(jobs);  //calls the RequestJob class to run the main method and pass the jobs array to it
            System.out.println(jobs);  //used to check the jobs array has been updated correctly
            break;

            case 2 : MenuSystemMethods.option2();
            break;
                
            case 3 : MenuSystemMethods.option3();
            break;
           
            case 4 : MenuSystemMethods.option4();
            break;
            
            default:System.out.println("Error");            
            
            break;
            }

            
            String userQuit="maybe";

            /*exit loop to while loop to stay in the 1-4 menu options (stay inside the outer while loop)                   
            or quit the programme, will reject strings which aren't indicitive of yes / no or y/n */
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
