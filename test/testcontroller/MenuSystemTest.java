package test.testcontroller;
import controller.MenuSystemMethods;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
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
            failed++;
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
       
    //check inetgerMenuOption
    public static void testIntegerMenuOption(){

        /*
        1. Check it works with a valid integer - validChoice
        2. Check it rejects a character - retriedChoice
        3. Check it rejects a non integer String - retriedString
        4. Check it handles nulls - retriedNull
        5. Check it handles negative numbers - retriedNegative
        6. Check it handles zero values - retriedZero
        7. Check it handles negative upper and lower integer limits - retriedNegLimitCheck
        8. check it handles zero limit values - retried zero
        9. check it accepts the upper limit - validChoice
        10. check it accepts the lower limit - retriedChoice
        11. check it rejects just beyond the upper limit - retriedLowLimit
        12. check it rejects just byond the lower limit - retriedHighLimit*/

        InputStream originalInput = System.in;
        try {
            System.setIn(new ByteArrayInputStream("1\n".getBytes(StandardCharsets.UTF_8)));  // text options to enter in this case 1 and enter
            int validChoice = MenuSystemMethods.integerMenuOption("test 1 ", 1, 3);
            check("Integer menu accepts a valid choice", validChoice == 1);

            System.setIn(new ByteArrayInputStream("c\ny\n3\n".getBytes(StandardCharsets.UTF_8)));
            int retriedChoice = MenuSystemMethods.integerMenuOption("test retry ", 1, 3);
            check("Integer menu retries after invalid character input", retriedChoice == 3);

            
            System.setIn(new ByteArrayInputStream("string\ny\n2\n".getBytes(StandardCharsets.UTF_8)));
            int retriedString = MenuSystemMethods.integerMenuOption("test retry ", 1, 3);
            check("Integer menu retries after invalid string input", retriedString == 2);

            
            System.setIn(new ByteArrayInputStream("null\ny\n2\n".getBytes(StandardCharsets.UTF_8)));
            int retriedNull = MenuSystemMethods.integerMenuOption("test retry ", 1, 3);
            check("Integer menu handles a null input", retriedNull == 2);

            //pass a negative value and then a working value and check ther output is matched
            System.setIn(new ByteArrayInputStream("-1\n2".getBytes(StandardCharsets.UTF_8)));  
            int retriedNegative = MenuSystemMethods.integerMenuOption("test retry ", 1, 3);
            check("Integer menu handles a negative input", retriedNegative == 2);

            //unlikely to be used but function will work with negative values
            System.setIn(new ByteArrayInputStream("-2\n".getBytes(StandardCharsets.UTF_8)));
            int retriedNegLimitCheck = MenuSystemMethods.integerMenuOption("test retry ", -3, -1);
            check("Integer menu handles a negative range and input", retriedNegLimitCheck == -2);

            //checks the limit and input can be zero
            System.setIn(new ByteArrayInputStream("0\n".getBytes(StandardCharsets.UTF_8)));
            int retriedZero = MenuSystemMethods.integerMenuOption("test retry ", 0, 3);
            check("Integer menu handles a zero limit and input", retriedZero == 0);

            System.setIn(new ByteArrayInputStream("0\n2\n".getBytes(StandardCharsets.UTF_8)));
            int retriedLowLimit = MenuSystemMethods.integerMenuOption("test retry ", 1, 3);
            check("Integer menu handles a null input", retriedLowLimit == 2);

            System.setIn(new ByteArrayInputStream("11\n2\n".getBytes(StandardCharsets.UTF_8)));
            int retriedHighLimit = MenuSystemMethods.integerMenuOption("test retry ", 1, 10);
            check("Integer menu handles a null input", retriedHighLimit == 2);




            
        } finally {
            System.setIn(originalInput);
        }

    }

    //check that data  can be saved to file
    public static void testSaveDataFromFile(){

        boolean result = MenuSystemMethods.saveDataToFile("test/testdata/jobs.ser", Job.getJobsArray());
        check("Save data to file", result);

    }
    
    
    //check that data can be loaded
    public static void testLoadDataFromFile(){

        boolean result = MenuSystemMethods.loadDataFromFile("test/testdata/jobs.ser", Job.getJobsArray());
        check("Able to Load Data from file: ", result);

    }

       
    public static void main(String[] args) {
        
        testPrintMenu();
        testCheckTypeInteger();
        testIntegerMenuOption();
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


