package model;
import controller.MenuSystemMethods;
import java.util.ArrayList;
import java.util.Scanner;    //import the Scanner util
import java.io.Serializable;  //import the Serializable util


//New job class - each job will have a job number, description, status and days to complete.  
// The job number will be generated automatically when the user requests a new job.  
// The description will be entered by the user when they request a new job.  
// The status will be set to "Requested" when the user requests a new job.  
// The days to complete will be set to 14 when the user requests a new job.  
// The user will be able to update the status and days to complete when they check on their current print job.
//Added the userName as a unique identifier for the user
public class Job implements Serializable{

    
    //Load jobs from file if it exists, otherwise create a new jobs array
    
    
    private static ArrayList<Job> jobs = new ArrayList<Job>(); //create an array list to hold the jobs

    //acceesible variables from job class
    private int _jobNumber; //job number in system - job number 
    private String _jobsDescription; //{{"Job 1 - 3D print of a car", "Job 2 - 3D print of a house", "Job 3 - 3D print of a boat"}, {"Description for Job 1", "Description for Job 2", "Description for Job 3"}};  
    private String _status; //one of{"Requested", "Accepted", "In progress", "Completed", "AwaitingDigitalArtifactOne collection", };
    private int _daysToComplete;
    private String _firstName; //first name of the person requesting the job
    private String _lastName; //last name of the person requesting the job
    private String _userName; // added this as a unique identifier as both first and last name can be duplicates
    //add date requested and a date completed if time
    
    

    
    //constructor for job class - this will be used to create a new job when the user requests a new print job.
    //  The job number will be generated automatically when the user requests a new job.  
    // The description will be entered by the user when they request a new job.  
    // The status will be set to "Requested" when the user requests a new job. 
    // The days to complete will be set to 0 when the user requests a new job.  
    // The user will be able to update the status and days to complete when they check on their current print job.
    public Job(int jobNumber, String jobsDescription, String status, int daysToComplete, String firstName, String lastName, String userName) {
        this._jobNumber = jobNumber;
        this._jobsDescription = jobsDescription;
        this._status = status;
        this._daysToComplete = daysToComplete;
        this._firstName = firstName;
        this._lastName = lastName;
        this._userName = userName;
        


    }

    //Setters and getters below this
    public static ArrayList<Job> getJobsArray() {
        return jobs;
    }

    public void setJobsArray(ArrayList<Job> jobs) {
        Job.jobs = jobs;
    }

    //methods and functions below this 
    
    public static void requestJob(User loggedInUser) {
        
        
        //method to collect and enter new job requests into the jobs array, will be called from the MenuSystem class
        //  when the user selects option 1
        
        //loadJobsFromFile("jobs.ser");  //for testing - load jobs from file if it exists, otherwise create a new jobs array
        Scanner scanner =new Scanner(System.in); // create new scanner to listen for system input
        System.out.println("Entering a new job");
        int newJobNum=jobs.size()+1;  //the new job will be added to the end of the jobs array
        System.out.println("The new job number is: " + newJobNum);
        String firstName = loggedInUser.getFirstName(); // used to get the logged in User first name
        String lastName = loggedInUser.getLastName(); //used to get the logged in User Last name 
        String jobUser = loggedInUser.getUserName();  // used to get the logged in User username 

        boolean loopRequest =false;
        do{
            System.out.println("Requesting user is " + firstName + " " + lastName);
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
                //create a new job object with the details entered by the user
                Job newJob = new Job(newJobNum, jobDescription, "Requested", 14, firstName, lastName, jobUser); 
                jobs.add(newJob);
                MenuSystemMethods.saveDataToFile("data/jobs.ser", jobs);  //save the jobs array to a file once details are confirmed by the user
                loopRequest=true;

            }
            
            else { 
                
                System.out.println("Would you like to try again (Y/N)");
                String exitCheck = scanner.nextLine().toLowerCase();
                if(exitCheck.equals ("n") || exitCheck.equals ("no")) {
                    loopRequest = true;
                    System.out.println("Leaving the Job Search function... ");
                }
                else{
                    //loop again to re-enter the details
                }
            }
        }while(!loopRequest); //loop while loopRequest is false
    
    }



    public static void updateJob(){

        System.out.println("Which field would you like to update?");
        
    }


    public static void findJob(){

        boolean exitLoop = false;  //flag to exit the loop if the user enters a valid job number

        do{
            Scanner scanner =new Scanner(System.in); // create new scanner to listen for system input
            System.out.println("Please enter your job number ");
            String jobNumString = scanner.nextLine();
            
            if (MenuSystemMethods.checkTypeInteger(jobNumString)) {  //check if entered job number is an integer, if not return error message
                int jobNum = Integer.parseInt(jobNumString);
                if (jobNum > 0 && jobNum <= jobs.size()) {
                    Job job = jobs.get(jobNum - 1); //get the job object from the jobs array
                    printJobDetails(job); //call the printJobDetails method to print the job details to the console
                    exitLoop = true;
                } else {
                    System.out.println("Error - job number not found");
                    System.out.println("Would you like to try again? (Y/N)");
                    String exitCheck = scanner.nextLine().toLowerCase(); 
                    if(exitCheck.equals ("n") || exitCheck.equals ("no")) {
                    exitLoop = true;
                    System.out.println("Leaving the Job Search function... ");
                    }                
                    else{
                        //continue the loop
                    }
               
                }
            } else {
                System.out.println("Error - please enter a valid integer for the job number");
                
            }
        }
        while(!exitLoop);  //loop until the user enters a valid job number
    }


    public static void printJobDetails(Job job) {
        System.out.println("Job number: " + job._jobNumber);
        System.out.println("First name: " + job._firstName);
        System.out.println("Last name: " + job._lastName);
        System.out.println("Job description: " + job._jobsDescription);
        System.out.println("Status: " + job._status);
        System.out.println("Days to complete: " + job._daysToComplete);
    }

    public static String toString(Job job) {
        return "Job number: " + job._jobNumber + ", First name: " + job._firstName + ", Last name: " + job._lastName + ", Job description: " + job._jobsDescription + ", Status: " + job._status + ", Days to complete: " + job._daysToComplete;
    }

    public static boolean addFirstJobs() {
        //add some initial jobs to the jobs array for testing purposes
        jobs.add(new Job(1, "3D print face mask for patient 0", "Requested", 14, "Ian", "Derby", "iderby"));
        jobs.add(new Job(2, "3D print of a house", "Accepted", 14, "Jane", "Bloggs", "jbloggs"));
        jobs.add(new Job(3, "3D print of a boat", "In progress", 14, "Bob", "Johnson", "admin"));
        return true;
    }

}
