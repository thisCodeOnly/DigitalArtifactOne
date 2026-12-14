package test.testmodel;
import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Optional;
import java.util.Scanner;
import model.Job;
import model.JobReturn;
import model.User;



public class JobTest{

   
    static int passed = 0;
    static int failed = 0;

    
    public static void check(String testDescription, boolean result){
        
        if(result){
            System.out.println(testDescription + " passed" );
            passed++;
        
        } else{
            System.out.println(testDescription + " failed: " + result);
            failed++;

        }

    }
    
    public static void addFirstJobsTest(){

        ArrayList<Job> jobs = Job.getJobsArray();
        jobs.clear();
        boolean test1 = (Job.addFirstJobs("test/testdata/jobs.ser"));
        
        Job standardJob = jobs.get(0);
        Job returnJob = jobs.get(3);

        boolean test2 = !(standardJob instanceof JobReturn);
        boolean test3 = (returnJob instanceof JobReturn);
        
        check("Create first jobs: ",  test1);
        check("Testing a standard job has been created: " , test2);
        check("Testing a return job has been created: ", test3);
    }

    //Tests choosing a job status
    public static void setJobStatusTest(){

        
        System.setIn(new ByteArrayInputStream("5\n".getBytes(StandardCharsets.UTF_8)));  
        Scanner scanner = new Scanner(System.in);
        Optional<String> status = Job.setJobStatus(scanner);
        
        boolean expected = status.isPresent() && "Awaiting collection".equals(status.get());
        check("Job status option is returned", expected);

    }

    public static void setJobStatusCancelTest(){
        java.io.InputStream originalInput = System.in;
        try {
            System.setIn(new ByteArrayInputStream("x\nn\n".getBytes(StandardCharsets.UTF_8)));
            Optional<String> status = Job.setJobStatus(new Scanner(System.in));
            check("Job status selection handles cancellation", !status.isPresent());
        } finally {
            System.setIn(originalInput);
        }
    }

        //setJobStatusTest
    public static void setJobDescriptionTest(){

        //Scanner scanner = new Scanner(System.in);
        ArrayList<Job> jobs = Job.getJobsArray();
        Job standardJob = jobs.get(0);
        
        System.setIn(new ByteArrayInputStream("3D Print an edit\n".getBytes(StandardCharsets.UTF_8)));  
        Scanner scanner = new Scanner(System.in);
        boolean returnCheck = Job.setJobDescription(standardJob,scanner);
        boolean textCheck = (standardJob.getJobsDescription().equals("3D Print an edit"));
        boolean expected = (returnCheck && textCheck);
        check("Testing job description can be updated: " , expected);

    }
    // added this to test for a crash which was found during testing 
    public static void updateJobCancelsWhenJobNotFoundTest(){
        //Scanner scanner = new Scanner(System.in); //testing the scanner changes

        java.io.InputStream originalInput = System.in;
        try {
            Scanner scanner = new Scanner(new ByteArrayInputStream("999999\nn\n".getBytes(StandardCharsets.UTF_8)));
            boolean updated = Job.updateJob(scanner);
            //System.setIn(new ByteArrayInputStream("999999\nn\n".getBytes(StandardCharsets.UTF_8)));
            //boolean updated = Job.updateJob(scanner);
            check("Update cancels when no job is selected", !updated);
        } finally {
            System.setIn(originalInput);
        }
    }

    //method to be called when testing the updateUser function, created to reduce code for each test
    public static void testUpdate(String command, boolean testType, Scanner scanner, User testJob, String testDescription){
        
        System.setIn(new ByteArrayInputStream(command.getBytes(StandardCharsets.UTF_8)));
        scanner = new Scanner(System.in);
        testType = Job.updateJob(scanner);
        check(testDescription, testType);
    }

    public static void requestJobTest(){

    }

 
    public static void main(String[] args) {

        addFirstJobsTest();
        setJobStatusTest();
        setJobStatusCancelTest();
        setJobDescriptionTest();
        updateJobCancelsWhenJobNotFoundTest();

        if ((passed+failed) == 7){
            System.out.println("All test ran successfully");
            System.out.println("Number of passed tests: " + passed);
            System.out.println("Number of failed tests: " + failed);
        }else{
            System.out.println("Not all tests ran; expected 7, ran " + (passed+failed));
            System.out.println("Number of passed tests: " + passed);
            System.out.println("Number of failed tests: " + failed);

        }

        
    }
    
}


