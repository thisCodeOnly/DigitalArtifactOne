package test.testmodel;
import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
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

    //setJobStatusTest
    public static void setJobStatusTest(){

        //Scanner scanner = new Scanner(System.in);
        ArrayList<Job> jobs = Job.getJobsArray();
        Job standardJob = jobs.get(0);
        
        System.setIn(new ByteArrayInputStream("5\n".getBytes(StandardCharsets.UTF_8)));  
        Scanner scanner = new Scanner(System.in);
        String status = standardJob.setJobStatus(scanner);
        
        boolean expected = ("Awaiting collection".equals(status));
        check("Testing job status can be updated: " , expected);

    }

        //setJobStatusTest
    public static void setJobDescriptionTest(){

        //Scanner scanner = new Scanner(System.in);
        ArrayList<Job> jobs = Job.getJobsArray();
        Job standardJob = jobs.get(0);
        
        System.setIn(new ByteArrayInputStream("3D Print an edit\n".getBytes(StandardCharsets.UTF_8)));  
        Scanner scanner = new Scanner(System.in);
        boolean returnCheck = standardJob.setJobDescription(standardJob,scanner);
        boolean textCheck = (standardJob.getJobsDescription().equals("3D Print an edit"));
        boolean expected = (returnCheck && textCheck);
        check("Testing job description can be updated: " , expected);

    }

    public static void updateJobCancelsWhenJobNotFoundTest(){
        java.io.InputStream originalInput = System.in;
        try {
            System.setIn(new ByteArrayInputStream("999999\nn\n".getBytes(StandardCharsets.UTF_8)));
            boolean updated = Job.updateJob();
            check("Update cancels when no job is selected", !updated);
        } finally {
            System.setIn(originalInput);
        }
    }

    //method to be called when testing the updateUser function, created to reduce code for each test
    public static void testUpdate(String command, boolean testType, Scanner scanner, User testJob, String testDescription){
        
        
        System.setIn(new ByteArrayInputStream(command.getBytes(StandardCharsets.UTF_8)));
        scanner = new Scanner(System.in);
        testType = Job.updateJob();
        check(testDescription, testType);
    }

    public static void requestJobTest(){

    }

 
    public static void main(String[] args) {

        addFirstJobsTest();
        setJobStatusTest();
        setJobDescriptionTest();
        updateJobCancelsWhenJobNotFoundTest();

        if ((passed+failed) == 6){
            System.out.println("All test ran successfully");
            System.out.println("Number of passed tests: " + passed);
            System.out.println("Number of failed tests: " + failed);
        }else{
            System.out.println("Not all tests ran; expected 6, ran " + (passed+failed));
            System.out.println("Number of passed tests: " + passed);
            System.out.println("Number of failed tests: " + failed);

        }

        
    }
    
}


