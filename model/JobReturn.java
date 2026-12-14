package model;
import controller.MenuSystemMethods; //import the MenuSystemMethods class to save the users array to a file - save and load methods are in this class
import java.util.Scanner;


// Job return class
public class JobReturn extends Job  {
    
    int _returnCode; //return code for the job
    String _returnMessage; //return message for the job
    private static final long serialVersionUID=26182389;  //defined serialisation for class


    //Constructor for JobReturn class - this will be used to create a new job return when the job is completed.
    public JobReturn(int jobNumber, String jobsDescription, String _status, int daysToComplete,  String firstName, String lastName, String userName, int returnCode, String returnMessage) {
        
        super(jobNumber, jobsDescription, _status, daysToComplete, firstName, lastName, userName);
        this._returnCode = returnCode;
        this._returnMessage = returnMessage;
    }

    //getters and setters for the return code and return message
    public int getReturnCode() {
        return _returnCode;
    }

    public  void setReturnCode(int returnCode) {
        this._returnCode = returnCode;
    }

    public String getReturnMessage() {
        return _returnMessage;
    }

    public  void setReturnMessage(String returnMessage) {
        this._returnMessage = returnMessage;
    }

    public String toString() {
        return  super.toString() + " Return Code: " + _returnCode + ", Return Message: " + _returnMessage;
    }

    public static void returnManager() {
        JobReturn jobReturn = new JobReturn(0, "", "", 0, "", "", "", 0, "");
        jobReturn.returnJob();
    }


    //Methods and functions for the JobReturn class can be added here


    //This method is only currently called by an admin to find a Job which can then be edited.
    // finds a job from an entered job number and allows for a return to be arranged,  
    // creates a return number automatically and lets the user enter a return message.
    //chnages an instance of a job to an instance of a jobreturn and then saves the change to the data files
    public static void returnJob() {
        
        Scanner scanner = new Scanner(System.in);
        
        //find job and check if it needs to be added to the child Class jobReturn
        Job selectedJob = findJob();
        if (selectedJob == null) {
            System.out.println("Job not found.");
            return;
        }else if(selectedJob instanceof JobReturn) {
            System.out.println("Job return in process, please leave at collection point.");
            return;
        }
        
        JobReturn jobReturn = new JobReturn(selectedJob.getJobNumber(), selectedJob.getJobsDescription(), selectedJob.getStatus(), selectedJob.getDaysToComplete(), selectedJob.getFirstName(), selectedJob.getLastName(), selectedJob.getUserName(), 0, "");
         
        //autogenerate a return code - may add a a unique check if i have time
        int jobReturnCount=1;

        //automatically generate a unique RMA integer
        for (Job job : Job.getJobsArray()){

            if(job instanceof JobReturn){
                //find total number of jobReturns and add 1 to generate a new RMA code
                JobReturn existingReturn = (JobReturn) job;
                jobReturnCount = Math.max(jobReturnCount, existingReturn.getReturnCode() +1);
                
            
            }else{
                //continue
            }

        }

        int returnCode = (jobReturnCount) ;

        System.out.println("Please enter the return message for the job: ");
        String returnMessage = scanner.nextLine();  
        jobReturn.setReturnCode(returnCode); //call the setReturnCode method on the created jobReturn object
        jobReturn.setReturnMessage(returnMessage);    // update the return message on jobReturn
        
        //update the jobs Arraylist with the added details 
        int index = Job.getJobsArray().indexOf(selectedJob);
        Job.getJobsArray().set(index, jobReturn);
        //save changes to data file
        MenuSystemMethods.saveDataToFile("data/jobs.ser", Job.getJobsArray());

        System.out.println(jobReturn);


    }
     


}
