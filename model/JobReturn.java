package model;
import java.io.Serializable;

public class JobReturn extends Job implements Serializable {
    
    int _returnCode; //return code for the job
    String _returnMessage; //return message for the job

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

    public void setReturnCode(int returnCode) {
        this._returnCode = returnCode;
    }

    public String getReturnMessage() {
        return _returnMessage;
    }

    public void setReturnMessage(String returnMessage) {
        this._returnMessage = returnMessage;
    }

    public String toString() {
        return super.toString() + ", Return Code: " + _returnCode + ", Return Message: " + _returnMessage;
    }

    

    //Methods and functions for the JobReturn class can be added here, if needed.

public void returnJob() {
    
        Job returnJob = findJob();
        System.out.println(returnJob);


    }
     


}
