package model;
import controller.MenuSystemMethods;
import java.util.ArrayList;
import java.util.Optional;
import java.util.OptionalInt;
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
    private static final long serialVersionUID=26182389; //defined serialisaton for class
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

    public int getJobNumber() {
        return _jobNumber;
    }

    public String getJobsDescription() {
        return _jobsDescription;
    }

    public String getStatus() {
        return _status;
    }

    public int getDaysToComplete() {
        return _daysToComplete;
    }

    public String getFirstName() {
        return _firstName;
    }

    public String getLastName() {
        return _lastName;
    }

    public String getUserName() {
        return _userName;
    }
    
    public void setJobNumber(int jobNumber) {
        this._jobNumber = jobNumber;
    }


    public static boolean addFirstJobs(String fileName) {
        //add some initial jobs to the jobs array for testing purposes
        jobs.add(new Job(1, "3D print face mask for patient 0", "Requested", 14, "Ian", "Derby", "iderby"));
        jobs.add(new Job(2, "3D print of a house", "Accepted", 14, "Jane", "Bloggs", "jbloggs"));
        jobs.add(new Job(3, "3D print throat model from CT slices for patient Y", "In progress", 14, "Bob", "Johnson", "admin"));
        jobs.add(new JobReturn(4, "3D print a face mask for patient x with CT series Y", "Complete", 0, "Bill", "Preston", "esquire", 1, "This face mask is haunted"));
        MenuSystemMethods.saveDataToFile(fileName, jobs);
        System.out.println("First jobs have now been loaded and saved ");
        return true;

    }

    // jobStatusSet method - this will be used to update the status of a job in the jobs array when the user wants to update a job order.
    public static Optional<String> setJobStatus(Scanner scanner) {
        String[] statusOptions = new String[]{"Requested", "Accepted", "In progress", "Completed", "Awaiting collection"};
        String statusPrompt = " Press 1 for Requested, 2 for Accepted, 3 for In progress, 4 for Completed, 5 for Awaiting collection";
        //Scanner scanner = new Scanner(System.in);
        
        //Call the integerMenuOption from MenuSystemMethods to get a valid integer from the user for menu options, will keep prompting the user until a valid integer is entered
        OptionalInt selectedOption = MenuSystemMethods.integerMenuOption(statusPrompt, 1, 5, scanner);
        if (!selectedOption.isPresent()) {
            return Optional.empty();
        }

        String newStatus = statusOptions[selectedOption.getAsInt() - 1];
        System.out.println("The new status is: " + newStatus);
        return Optional.of(newStatus);

    }
    //SetJobDescription

    public static boolean setJobDescription(Job jobToUpdate, Scanner scanner) {
        //Scanner scanner = new Scanner(System.in); // create new scanner to listen for system input
        System.out.println("Please enter the new job description");
        String newJobDescription = scanner.nextLine();
        jobToUpdate._jobsDescription = newJobDescription;
        return true;

    }


    //methods and functions below this 

    //This method is used to add a new job to the jobs array, it is called from the MenuSystem class when the user selects option 1
    public static boolean  requestJob(User loggedInUser) {
               
        //loadJobsFromFile("jobs.ser");  //for testing - load jobs from file if it exists, otherwise create a new jobs array
        Scanner scanner =new Scanner(System.in); // create new scanner to listen for system input
        System.out.println("Entering a new job");
        int newJobNum=jobs.size()+1;  //the new job will be added to the end of the jobs array
        System.out.println("The new job number is: " + newJobNum);
        String firstName = loggedInUser.getFirstName(); // used to get the logged in User first name
        String lastName = loggedInUser.getLastName(); //used to get the logged in User Last name 
        String jobUser = loggedInUser.getUserName();  // used to get the logged in User username 
        boolean jobAdded = false;

        //data entry loop - the user will be prompted to enter the job details, if they are not correct they can re-enter the details or cancel the add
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
                jobAdded = true;

            }
            
            else { 
                
                System.out.println("Would you like to try again (Y/N)");
                String exitCheck = scanner.nextLine().toLowerCase();
                if(exitCheck.equals ("n") || exitCheck.equals ("no")) {
                    loopRequest = true;
                    System.out.println("Leaving the Job Search function... ");
                    jobAdded = false;
                }
                else{
                    //loop again to re-enter the details
                }
            }
        }while(!loopRequest); //loop while loopRequest is false
        return jobAdded;
    
    }

    public static boolean updateJob(){

        Scanner scanner =new Scanner(System.in); // create new scanner to listen for system input
        Job jobToUpdate = findJob(); //call the findJob method to find the job the user wants to update
        if (jobToUpdate == null) {
            System.out.println("No job selected. Update cancelled.");
            return false;
        }

        String prompt = "Which detail would you like to update? (1) Job description, (2) Status, (3) Days to complete, (4) All";

        OptionalInt selectedOption = MenuSystemMethods.integerMenuOption(prompt, 1, 4, scanner);
        if (!selectedOption.isPresent()) {
            System.out.println("Job update cancelled.");
            return false;
        }
        int option = selectedOption.getAsInt();

        switch(option){
            //Case 1 update job description
            case 1 :
                setJobDescription(jobToUpdate, scanner);  //calls the setJobDescription method to update the job description of the job
                MenuSystemMethods.saveDataToFile("data/jobs.ser", jobs);
                break;

            //Case 2 update status
            case 2: Optional<String> newStatus = setJobStatus(scanner);
                if (!newStatus.isPresent()) {
                    return false;
                }
                jobToUpdate._status = newStatus.get(); //sets the new status to the job object
                MenuSystemMethods.saveDataToFile("data/jobs.ser", jobs);  //save the jobs array to a file once details are confirmed by the user
                break;

                // Additional code for handling status selection would go here

            case  3: //update days to complete
                System.out.println("Please enter the new days to complete");
                String newDaysToComplete = scanner.nextLine();
                if(MenuSystemMethods.checkTypeInteger(newDaysToComplete)) {     //check if entered days to complete is an integer, if not false
                    jobToUpdate._daysToComplete = Integer.parseInt(newDaysToComplete); //cast the string to an integer and set the new days to complete to the job object
                    MenuSystemMethods.saveDataToFile("data/jobs.ser", jobs);  //save the jobs array to a file once details are confirmed by the user
                    break;

                }else{
                    System.out.println("No changes made incorrect input format");
                    break;
                }
               

            case 4: //update all details
                //update description
                String originalDescription = jobToUpdate._jobsDescription; //get the original description in case an invalid input comes back
                setJobDescription(jobToUpdate, scanner);  //calls the setJobDescription method to update the job description of the job
                MenuSystemMethods.saveDataToFile("data/jobs.ser", jobs);  //save the jobs array to a file once details are confirmed by the user
                System.out.println("Description changed");


                //update status
                Optional<String> updatedStatus = setJobStatus(scanner);
                if (!updatedStatus.isPresent()) {
                    jobToUpdate._jobsDescription = originalDescription;
                    return false;
                }else{
                    jobToUpdate._status = updatedStatus.get(); //sets the new status to the job object
                    MenuSystemMethods.saveDataToFile("data/jobs.ser", jobs);  //save the jobs array to a file once details are confirmed by the user
                    System.out.println("Status changed");
                }

                //update days to complete as part of update all details
                System.out.println("Please enter the new days to complete");
                newDaysToComplete = scanner.nextLine();
                if(MenuSystemMethods.checkTypeInteger(newDaysToComplete)) {     //check if entered days to complete is an integer, if not false
                    jobToUpdate._daysToComplete = Integer.parseInt(newDaysToComplete); //cast the string to an integer and set the new days to complete to the job object
                    MenuSystemMethods.saveDataToFile("data/jobs.ser", jobs);  //save the jobs array to a file once details are confirmed by the user
                }else{
                    System.out.println("Days to complete not changed");
                    break;
                }
                MenuSystemMethods.saveDataToFile("data/jobs.ser", jobs);  //save the jobs array to a file once details are entered

            

        } 
        return true;

    }

    //Job search method - this will be used to find a job in the jobs array when the user wants to check on their current print job or update a job order.
    //this method will be called from the MenuSystem class when the user selects option 2 or 3
    //this method is called from the updateJob method to find the job the user wants to update
    public static Job findJob(){

        boolean exitLoop = false;  //flag to exit the loop if the user enters a valid job number

        do{
            Scanner scanner =new Scanner(System.in); // create new scanner to listen for system input
            System.out.println("Please enter your job number ");
            String jobNumString = scanner.nextLine();
            
            if (MenuSystemMethods.checkTypeInteger(jobNumString)) {  //check if entered job number is an integer, if not return error message
                int jobNum = Integer.parseInt(jobNumString);
                if (jobNum > 0 && jobNum <= jobs.size()) {
                    Job job = jobs.get(jobNum - 1); //get the job object from the jobs array
                    System.out.println(job); //use the toString method to print the job details to the console
                    exitLoop = true;
                    return job; //return the job object to the calling method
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
        return null; //return null to the calling method if the user wants to exit
    }


    //returns the job details as a string, used to print the job details to the console
    public String toString() {
        return "Job number: " + _jobNumber + ", First name: " + _firstName + ", Last name: " + _lastName + ", Job description: " + _jobsDescription + ", Status: " + _status + ", Days to complete: " + _daysToComplete;
    }



}
