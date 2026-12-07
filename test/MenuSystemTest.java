package test;
import controller.MenuSystemMethods;
import model.Job;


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

    //test the printMenu function works
    public static void testPrintMenu(){

        boolean result = MenuSystemMethods.printMenu();
        check("Print Menu options ", result);

    }

    //test the CheckTypeIntger function works 
    public static void testCheckTypeInteger(){

        boolean test1 = MenuSystemMethods.checkTypeInteger("12");
        boolean test2 = MenuSystemMethods.checkTypeInteger("c");
        boolean test3 = MenuSystemMethods.checkTypeInteger("reject this");
        boolean test4 = MenuSystemMethods.checkTypeInteger("null");
        boolean test5 = MenuSystemMethods.checkTypeInteger("-12");
        boolean test6 = MenuSystemMethods.checkTypeInteger("0"); 
        
        if (test1 == true && test2 == false && test3 == false && test4 ==false && test5 == true && test6 == true){
        
         boolean result = true;
         check("All integer check values ", result);

        } else{
            boolean result = false;
            System.out.println("Test 1 expectected true, actual " + test1);
            System.out.println(" Test 2 expected false, actual " + test2);
            System.out.println("Test 3 expected false, actual " + test3);
            System.out.println("Test 4 expected false, actual " + test4);
            System.out.println("Test 5 expected true, actual " + test5);
            System.out.println("Test 5 expected true " + test6);
            check("All integer check values ", result);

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
        
        testPrintMenu();
        testCheckTypeInteger();
        testSaveDataFromFile();
        testLoadDataFromFile();

        System.out.println("Number of passed tests: " + passed);
        System.out.println("Number of failed tests: " + failed);

    }
       
       
       
       
    



    }



     // check menu options 1 to 4 work

     //check that a chatacer isn't integer field

     //check that the program exits with a YES, yes, y or Y

     //check that the program continues if No or NO or N are entered


