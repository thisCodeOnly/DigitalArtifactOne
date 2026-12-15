package test.testcontroller;
import controller.MenuSystemMethods;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.OptionalInt;
import java.util.Scanner;
import model.Job;
import model.SuperUser;
import model.User;

// Test class for MenuSystemMethods
public class MenuSystemMethodsTest{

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
        boolean test4 = MenuSystemMethods.checkTypeInteger(null);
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
       
    //check integerMenuOption - i (re) used this section of code heavily and more than i expected
    /*  1. Check it works with a valid integer and the lower limit - validChoice
        2. Check it rejects a character and accepts the upper limit when retried - retriedChoice
        3. Check it rejects a non integer String - retriedString
        4. Check it handles empty input - retriedNull
        5. Check it rejects just beyond the lower limit (boundary test) - retriedLowLimit
        6. Check it rejects just beyond the upper limit (boundary test)- retriedHighLimit
        7. Check it handles negative numbers and that the loop allows further attempts to enter an integer - retriedNegative
        8. Check it handles zero values for the menu option and a limit - retriedZero
        9. Check it handles negative upper and lower integer limits - retriedNegLimitCheck
        10. Check the loop exits at user request and doesn't return an int value"

    */
    public static void testIntegerMenuOption(){

        InputStream originalInput = System.in;

        // try and finally used here - if any error occurs then the original input is restored, 
        // the example i found for this suggested the finally, so keeping it in to ensure the next tests have
        //  the input reset if needed 
        try {
            //1. Check it works with a valid input and tests lower limit- validChoice
            System.setIn(new ByteArrayInputStream("1\n".getBytes(StandardCharsets.UTF_8)));  // text options to enter in this case 1 and enter
            Scanner scanner = new Scanner(System.in); // read back the reponse requires this
            OptionalInt validChoice = MenuSystemMethods.integerMenuOption("test 1 ", 1, 3, scanner);
            check("Integer menu accepts a valid choice and the lower limit ", validChoice.isPresent() && validChoice.getAsInt() == 1);

            //2. Check it rejects a character and accepts the upper limit when retried - retriedChoice
            System.setIn(new ByteArrayInputStream("c\ny\n3\n".getBytes(StandardCharsets.UTF_8)));
            scanner = new Scanner(System.in);
            OptionalInt retriedChoice = MenuSystemMethods.integerMenuOption("test 2 ", 1, 3, scanner);
            check("Integer menu retries after invalid character input", retriedChoice.isPresent() && retriedChoice.getAsInt() == 3);

            //3. Check it rejects a non integer String - retriedString
            System.setIn(new ByteArrayInputStream("string\ny\n2\n".getBytes(StandardCharsets.UTF_8))); //Enter the command
            scanner = new Scanner(System.in); // needed to read back the respose
            OptionalInt retriedString = MenuSystemMethods.integerMenuOption("test 3 ", 1, 3, scanner);
            check("Integer menu retries after invalid string input", retriedString.isPresent() && retriedString.getAsInt() == 2);

            //4. Check it handles blank input - retriedNull
            System.setIn(new ByteArrayInputStream("\ny\n2\n".getBytes(StandardCharsets.UTF_8)));
            scanner = new Scanner(System.in);
            OptionalInt retriedBlank = MenuSystemMethods.integerMenuOption("test 4 ", 1, 3, scanner);
            check("Integer menu handles a blank input", retriedBlank.isPresent() && retriedBlank.getAsInt() == 2);

            //5. Check it rejects just beyond the lower limit - retriedLowLimit
            System.setIn(new ByteArrayInputStream("0\n2\n".getBytes(StandardCharsets.UTF_8)));
            scanner = new Scanner(System.in);
            OptionalInt retriedLowLimit = MenuSystemMethods.integerMenuOption("test 5 ", 1, 3,  scanner);
            check("Tests the lower limit ", retriedLowLimit.isPresent() && retriedLowLimit.getAsInt() == 2);

            //6. Check it rejects just beyond the upper limit - retriedHighLimit
            System.setIn(new ByteArrayInputStream("11\n2\n".getBytes(StandardCharsets.UTF_8)));
            scanner = new Scanner(System.in);
            OptionalInt retriedHighLimit = MenuSystemMethods.integerMenuOption("test 6 ", 1, 10, scanner);
            check("Tests the uppoer limit ", retriedHighLimit.isPresent() && retriedHighLimit.getAsInt() == 2);

            //7. Check it handles negative numbers and that the loop allows further attempts to enter an integer - retriedNegative
            System.setIn(new ByteArrayInputStream("-1\n2".getBytes(StandardCharsets.UTF_8)));  
            scanner = new Scanner(System.in);
            OptionalInt retriedNegative = MenuSystemMethods.integerMenuOption("test 7 ", 1, 3, scanner);
            check("Integer menu handles a negative input", retriedNegative.isPresent() && retriedNegative.getAsInt() == 2);

            //8. Check it handles zero values for the menu option and a limit - retriedZero
            System.setIn(new ByteArrayInputStream("0\n".getBytes(StandardCharsets.UTF_8)));
            scanner = new Scanner(System.in);
            OptionalInt retriedZero = MenuSystemMethods.integerMenuOption("test 8 ", 0, 3, scanner);
            check("Integer menu handles a zero limit and input", retriedZero.isPresent() && retriedZero.getAsInt() == 0);

            //9. Check it handles negative upper and lower integer limits - retriedNegLimitCheck
            System.setIn(new ByteArrayInputStream("-2\n".getBytes(StandardCharsets.UTF_8)));
            scanner = new Scanner(System.in);
            OptionalInt retriedNegLimitCheck = MenuSystemMethods.integerMenuOption("test 9 ", -3, -1, scanner);
            check("Integer menu handles a negative range and input", retriedNegLimitCheck.isPresent() && retriedNegLimitCheck.getAsInt() == -2);

            //10. Check cancellation is returned explicitly
            System.setIn(new ByteArrayInputStream("x\nn\n".getBytes(StandardCharsets.UTF_8)));
            scanner = new Scanner(System.in);
            OptionalInt cancelled = MenuSystemMethods.integerMenuOption("test 10 ", 1, 100, scanner);
            check("Menu option reports cancellation", !cancelled.isPresent());

        } catch(Exception ex){
            System.out.println("Soemthing has gone wrong. integerMenuOption test invalid");
        }
        finally {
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

        boolean result = MenuSystemMethods.loadDataFromFile("test/testdata/jobs.ser", Job.getJobsArray(), Job.class);
        check("Able to Load Data from file: ", result);

    }

    public static void testDeleteFile(){

        boolean result = MenuSystemMethods.deleteFile("test/testdata/backup/jobs.bak");
        check("Testing file delete ", result);
    } 

    //check that a test file can be renamed and moved
    public static void testRenameSerFile(){

        boolean result = MenuSystemMethods.renameSerFile("test/testdata/jobs.ser", "test/testdata/backup/jobs.bak");
        check("Test the method moved and renamed file ",  result);
    
    }

    //check that the copyFile method copies date across to another file
    public static void testCopyFile(){
        
        boolean result = MenuSystemMethods.copyFile(new File("test/testdata/backup/jobs.bak"), new File("test/testdata/backup/jobs.bak2"));
        check("File copy method test: ", result);
        if (result){
            MenuSystemMethods.deleteFile("test/testdata/backup/jobs.bak2");
        }else{
            System.out.println("File cleanup error");
        }

    }
    
    //method to check superUserAccess method tests both user classes are identified correctly
    public static void testSuperUserAccess(){

        // pass a super user to the method
        SuperUser testAdmin = new SuperUser (100, "testAdmin", "testAdmin@example.com", "testAdmin", "testUser", "pass", 123, true);
        boolean test1 = MenuSystemMethods.superUserAccess(testAdmin);
        check("SuperUser access granted check: ", test1);
        
        //pass a regulr user to the method
       User testUser = new User( 101, "testUser", "test@email.com", "first", "Last", "blank", 1234);
       boolean test2 = !MenuSystemMethods.superUserAccess(testUser);
       check("SuperUser access denied check: ", test2);
    }
       
    //Calls the main test program which runs the automated testing for this class
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        //create the test data structure if it doesn't exist 
        try {
        Files.createDirectories(Path.of("test/testdata/backup"));
        } catch (IOException ex) {
            System.out.println("Could not create data folders: " + ex.getMessage());
            return;
        }
        
        testPrintMenu();
        testCheckTypeInteger();
        testIntegerMenuOption();
        testSaveDataFromFile();
        testLoadDataFromFile();
        testRenameSerFile();
        testCopyFile();
        testDeleteFile();
        testSuperUserAccess();

        
        if ((passed+failed) == 19){
            System.out.println("All test ran successfully");
            System.out.println("Number of passed tests: " + passed);
            System.out.println("Number of failed tests: " + failed);
        }else{
            System.out.println("Not all test have ran expected 18, ran " + (passed+failed));
            System.out.println("Number of passed tests: " + passed);
            System.out.println("Number of failed tests: " + failed);

        }

    }

} // end of class





