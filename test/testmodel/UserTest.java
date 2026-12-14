package test.testmodel;
import controller.MenuSystemMethods;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Scanner;
import model.User;

public class UserTest {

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
    
    //method to test the user registration frunion i
    public static void testRegisterUser(){
    
        //Scanner scanner = new Scanner(System.in);
        InputStream originalInput = System.in;
        ArrayList<User> originalUsers = new ArrayList<>(User.getUsersArray());
        User.getUsersArray().clear();

        //try, catch and finally used here from a test example i found - it will run without try and final but this will 
        // reset the input in case of error
        try {
            //1. Check that entering the expected text options to register a unique new user returns a true
            Scanner scanner = new Scanner((new ByteArrayInputStream("TestingOnly\nemail\nTesting\nOnly\npass\n9994\ny\n".getBytes(StandardCharsets.UTF_8))));  
            boolean validChoice = User.registerUser(scanner, "test/testdata/users.ser");
            check("Register a new unique user: ", validChoice);

            //2. Test that correct details can be enter but saved at user request: option 1 of user check - expect boolean false from registerUser
            scanner = new Scanner(new ByteArrayInputStream("TestingOnly1\nemail\nTesing\nOnly\npass\n1234\nn\n1\n".getBytes(StandardCharsets.UTF_8)));  
            boolean userCancel = User.registerUser(scanner, "test/testdata/users.ser");
            check("Register a new unique user ", !userCancel);
            
            
            //3. Test that details can be entered, edited and saved at user request: option 2 of user check - expect boolean false from registerUser
            scanner = new Scanner(new ByteArrayInputStream("TestingOnly1\nemail\nTesting\nOnly\npass\n1234\nn\n2\n1\nnewEmail\n7\ny\nn\n".getBytes(StandardCharsets.UTF_8)));  
            boolean userEdit = User.registerUser(scanner, "test/testdata/users.ser");
            check("Testing edit and saving new ", userEdit);

            //4. test user can edit then cancel before saving data
            scanner = new Scanner(new ByteArrayInputStream("TestingOnly2\nemail\nTesting\nOnly\npass\n1234\nn\n2\n1\nnewEmail\n7\nn\nn\n".getBytes(StandardCharsets.UTF_8)));  
            boolean userEditCancel = User.registerUser(scanner, "test/testdata/users.ser");
            check("Testing edit and cancelling add user ", !userEditCancel);


            //5. check that a non unique user name will be rejected and allow for a correct one to be entered (result not saved)
            scanner = new Scanner(new ByteArrayInputStream("TestingOnly\nTestingOnly\nTestingOnly2\nemail\nTesting\nOnly\npass\n1234\nn\n1\n".getBytes(StandardCharsets.UTF_8)));  
            boolean userDuplicate = User.registerUser(scanner, "test/testdata/users.ser");
            check("Deny registration for a duplicate user ", !userDuplicate);

        } catch(Exception ex){

            System.out.println("Something has gone wrong. Register user test invalid ");

        }
        finally {

            System.setIn(originalInput);//reset original input
            User.getUsersArray().clear();
            User.getUsersArray().addAll(originalUsers); //resets the user array list in runtime only
        }


    }


    /*1. Check email can be updated
    2. Check first name can be updated
    3. Check last name can be updated
    4.Check passwoird can be updated
    5.Check phone etxension can be updated
    6. Check all details can be updated
    7. Check user can exit 
    8. Check that two individual edits can be made sequenctially
    9. Error handling  */
    public static void  testUpdateUser(){

        InputStream originalInput = System.in;
        ArrayList <User> testUserList = new ArrayList<User>();
        testUserList.add(new User (1, "editTesting",  "test@email.com", "Edit", "Testing", "pass", 1234));
        User testUser = testUserList.get(0);

        try {
            //1. Check that email edit returns true - check console to see if change
            System.setIn(new ByteArrayInputStream("1\nedit@email.com\n7\n".getBytes(StandardCharsets.UTF_8)));  
            Scanner scanner = new Scanner(System.in);
            boolean emailUpdate = User.updateUser( testUser,scanner);
            check("Change email returns: ", emailUpdate);

            //2. Test that correct details can be enter but saved at user request: option 1 of user check - expect boolean false from registerUser
            boolean editFirst = false;
            testUpdate("2\nfirst\n7\n", editFirst,scanner, testUser, "Testing the edit first name function: ") ;
            
            //3. Test that the last name can be edited
            boolean editLast = false;
            testUpdate("3\nlast\n7\n", editLast, scanner, testUser, "Testing the edit last name function: ");

            //4. test the password can be changed
            boolean editPass = false;
            testUpdate("4\npassword1\n7\n", editPass, scanner, testUser, "Testing the edit password function: ");                 

            //5. test the phone extension can  be changed
            boolean editPhone = false;
            testUpdate("5\n5555\n7\n", editPhone, scanner, testUser, "Testing the edit Phone extension function: ");

            //6. test all details can be changed
            boolean editAll = false;
            testUpdate("6\njbond@gov.uk\nJames\nBond\n007\n9999\n7\n", editAll, scanner, testUser, "Testing the edit all function: ");
            
            //7 test user can exit without changes
            boolean exitTest = false;
            testUpdate("7\n" , exitTest, scanner, testUser, "Testing exit function: ");


            //8. Check that multiple edits can be made sequentially
            boolean editSeq = false;
            testUpdate("1\nall@all.com\n2\nallFirst\n3\nallLast\n4\nallPass\n5\n1111\n7\nn",editSeq, scanner, testUser, "Testing all edits funcitons can be completed sequentially: ");
            
        }
        finally {

            System.setIn(originalInput);
        }
    }

    
    //method to be called when testing the updateUser function, created to reduce code for each test
    public static void testUpdate(String command, boolean testType, Scanner scanner, User testUser, String testDescription){
        
        System.setIn(new ByteArrayInputStream(command.getBytes(StandardCharsets.UTF_8)));
        scanner = new Scanner(System.in);
        testType = User.updateUser(testUser, scanner);
        check(testDescription, testType);
    }


    /*"The tested method creates 4 new users including a SuperUser.
    This test will clear all data from the user array,
    Run the registerNewUser method,  and save the user information to a test location, then check that the admin user passes the admin user check"*/
    public static void testCreateFirstUser(){

        ArrayList<User> users = User.getUsersArray();
        users.clear();
        boolean test1 = (User.createFirstUser("test/testdata/users.ser"));
        
        User admin = users.get(0);
        User user = users.get(1);

        boolean test2 = MenuSystemMethods.superUserAccess(admin);
        boolean test3 = MenuSystemMethods.superUserAccess(user);
        
        check("Create first users: ",  test1);
        check("Testing a Super User has been created: " , test2);
        check("Testing a standard user has been created ", !test3);
        //users.clear(); // clearing the users list as this exists in the main 


    }


    public static void main(String[] args) {
        testRegisterUser();
        testUpdateUser();
        testCreateFirstUser();

        if ((passed+failed) == 16){
            System.out.println("All test ran successfully");
            System.out.println("Number of passed tests: " + passed);
            System.out.println("Number of failed tests: " + failed);
        }else{
            System.out.println("Not all test have ran expected 16, ran " + (passed+failed));
            System.out.println("Number of passed tests: " + passed);
            System.out.println("Number of failed tests: " + failed);

        }

        
    }
    
}
