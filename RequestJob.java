import java.util.Scanner;    //import the Scanner util

public class RequestJob {
    
    public static void main(int[][][] jobs) {
        
        //method to collect and enter new job requests into the jobs array, will be called from the MenuSystem class when the user selects option 1
        Scanner scanner =new Scanner(System.in); // create new scanner to listen for system input
        //user will enter name, 
        System.out.println("Entering a new job");
        int newJobNum=jobs.length+1;  //the new job will be added to the end of the jobs array
        System.out.println("The new job number is: " + newJobNum);
        System.out.println("Please enter your first name ");
        String firstName = scanner.nextLine();
        System.out.println("Please enter your last name ");
        String lastName = scanner.nextLine();
        System.out.println("Please enter a description of the job you would like to request ");
        String jobDescription = scanner.nextLine();

        System.out.println("Please check these details are correct"); 
        System.out.println("Job number: " + newJobNum);
        System.out.println("First name: " + firstName); 
        System.out.println("Last name: " + lastName);
        System.out.println("Job description: " + jobDescription);

        System.out.println("If these details are correct please enter 'Y' to confirm or 'N' to make a change");
        String confirm =scanner.nextLine().toLowerCase();
        if (confirm.equals ("y") || confirm.equals ("yes")) {
            
            System.out.println("updating job details" );
        }
        
        else if (confirm.equals ("n") || confirm.equals ("no")){ 
            
            System.out.println("Please re-enter your details");
            //code to re-enter details
        }
        else {
            System.out.println("Error - please enter 'Y' or 'N'");
            //code to re-enter details
        }
    }



}
