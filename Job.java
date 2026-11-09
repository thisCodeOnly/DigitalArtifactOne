import java.util.Scanner;    //import the Scanner util
import java.util.ArrayList;  //import the ArrayList util

//New job class - each job will have a job number, description, status and days to complete.  The job number will be generated automatically when the user requests a new job.  The description will be entered by the user when they request a new job.  The status will be set to "Requested" when the user requests a new job.  The days to complete will be set to 0 when the user requests a new job.  The user will be able to update the status and days to complete when they check on their current print job.
public class Job{

    //acceesible variables from job class
    int jobNumber = 0; //job number in system - job number 
    String jobsDescription = "New job"; //{{"Job 1 - 3D print of a car", "Job 2 - 3D print of a house", "Job 3 - 3D print of a boat"}, {"Description for Job 1", "Description for Job 2", "Description for Job 3"}};  
    String status = "Requested" ; //one of{"Requested", "Accepted", "In progress", "Completed", "AwaitingDigitalArtifactOne collection", };
    int daysToComplete=0;
    //add date requested and a date completed if time
    
    
    public static void main(String[] args) {
       
    }
    
    //constructor for job class - this will be used to create a new job when the user requests a new print job.
    //  The job number will be generated automatically when the user requests a new job.  
    // The description will be entered by the user when they request a new job.  
    // The status will be set to "Requested" when the user requests a new job. 
    // The days to complete will be set to 0 when the user requests a new job.  
    // The user will be able to update the status and days to complete when they check on their current print job.
    public Job(int jobNumber, String jobsDescription, String status, int daysToComplete) {
        this.jobNumber = jobNumber;
        this.jobsDescription = jobsDescription;
        this.status = status;
        this.daysToComplete = daysToComplete;


    }

    
    public static void requestJob() {
        

        //Create an ArrayList to store job numbers, this will be used to generate a new job number when the user requests a new job.
        ArrayList<Integer> jobNumber = new ArrayList<Integer>(); //job numbers in system - job number
        jobNumber.add(1);
        jobNumber.add(2);
        jobNumber.add(3);


        //method to collect and enter new job requests into the jobs array, will be called from the MenuSystem class when the user selects option 1
        Scanner scanner =new Scanner(System.in); // create new scanner to listen for system input
        //user will enter name, 
        System.out.println("Entering a new job");
        int newJobNum=jobNumber.size()+1;  //the new job will be added to the end of the jobs array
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
