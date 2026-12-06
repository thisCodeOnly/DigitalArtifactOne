package test;
import model.Job;
import controller.MenuSystemMethods;


public class MenuSystemTest{

    static int passed =0;
    static int failed =0;

    public static void check(String testDescription, boolean actual){

        if(actual==true){    // can use true here is values set in the code too 

            System.out.println(testDescription + " passed" );
            passed++;
        
        } else{
            System.out.println(testDescription + " method returns " + actual );

        }


    }
       

    //check that data  can be saved to file
    public static void testSaveDataFromFile(){

        boolean result = MenuSystemMethods.saveDataToFile("test/jobs.ser", Job.getJobsArray());
        check("Save data to file", result);

    }
    
    
    //check that data can be loaded
    public static void testLoadDataFromFile(){

        boolean result = MenuSystemMethods.loadDataFromFile("test/jobs.ser", Job.getJobsArray());
        check("Able to Load Data from file: ", result);

    }

       
    public static void main(String[] args) {
        
        testSaveDataFromFile();
        testLoadDataFromFile();

        System.out.println(passed);
        System.out.println(failed);

    }
       
       
       
       
    



    }



     // check menu options 1 to 4 work

     //check that a chatacer isn't integer field

     //check that the program exits with a YES, yes, y or Y

     //check that the program continues if No or NO or N are entered


