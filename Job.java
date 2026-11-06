import java.util.Scanner;    //import the Scanner util

public class Job{

    public static void main(String[] args) {
    

    //Description array of the jobs (index linked)) - the index will link to the index of the job number, the user requesting, last updated by and date of last update for the job
    
    //jobDescription array of the jobs (index linked)) - the index will link to the index of the job number, the user requesting, last updated by and date of last update for the job
    String[][] jobsDescription = {{"Job 1 - 3D print of a car", "Job 2 - 3D print of a house", "Job 3 - 3D print of a boat"}, {"Description for Job 1", "Description for Job 2", "Description for Job 3"}};  
    //status of the job - the index will link to the index of the job number, the user requesting, last updated by and date of last update for the job 
    int[] jobStatus = {0, 1, 2};  //the index will link to the index of the job number and the status field
    String[] status = {"Requested", "Accepted", "In progress", "Completed", "AwaitingDigitalArtifactOne collection", };
      

    }

    
    public static void requestJob() {
        
        int[]jobNumber = {1, 2, 3};  //job numbers in system - job number
        //method to collect and enter new job requests into the jobs array, will be called from the MenuSystem class when the user selects option 1
        Scanner scanner =new Scanner(System.in); // create new scanner to listen for system input
        //user will enter name, 
        System.out.println("Entering a new job");
        int newJobNum=jobNumber.length+1;  //the new job will be added to the end of the jobs array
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
