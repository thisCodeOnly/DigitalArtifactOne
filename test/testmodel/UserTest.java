package test.testmodel;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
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
    
    public static void testRegisterUser(){
        
        InputStream originalInput = System.in;

        try {
            //1. Check that entering the expected text options to register a unique new user returns a true
            System.setIn(new ByteArrayInputStream("TestingOnly\nemail\nTesing\nOnly\npass\n9994\ny\n".getBytes(StandardCharsets.UTF_8)));  
            boolean validChoice = User.registerUser("test/testdata/users.ser");
            check("Register a new unique user: ", validChoice);

            //2. Test that correct details can be enter but saved at user request: option 1 of user check - expect boolean false from registerUser
            System.setIn(new ByteArrayInputStream("TestingOnly1\nemail\nTesing\nOnly\npass\n1234\nn\n1\n".getBytes(StandardCharsets.UTF_8)));  
            boolean userCancel = User.registerUser("test/testdata/users.ser");
            check("Register a new unique user ", !userCancel);
            
            
            //3. Test that details can be entered, edited and saved at user request: option 2 of user check - expect boolean false from registerUser
            System.setIn(new ByteArrayInputStream("TestingOnly1\nemail\nTesting\nOnly\npass\n1234\nn\n2\n1\nnewEmail\n7\ny\nn\n".getBytes(StandardCharsets.UTF_8)));  
            boolean userEdit = User.registerUser("test/testdata/users.ser");
            check("Testing edit and saving new ", userEdit);

            //4. test user can edit then cancel before saving data
            System.setIn(new ByteArrayInputStream("TestingOnly2\nemail\nTesting\nOnly\npass\n1234\nn\n2\n1\nnewEmail\n7\nn\nn\n".getBytes(StandardCharsets.UTF_8)));  
            boolean userEditCancel = User.registerUser("test/testdata/users.ser");
            check("Testing edit and cancelling add user ", !userEditCancel);


            //5. check that a non unique user name will be rejected and allow for a correct one to be entered (result not saved)
            System.setIn(new ByteArrayInputStream("TestingOnly\nTestingOnly\nTestingOnly2\nemail\nTesting\nOnly\npass\n1234\nn\n1\n".getBytes(StandardCharsets.UTF_8)));  
            boolean userDuplicate = User.registerUser("test/testdata/users.ser");
            check("Deny registration for a duplicate user ", !userDuplicate);

            /* 
            
            
            //10. Check the loop exits at user request and doesn't return an int value
            try {
                System.setIn(new ByteArrayInputStream("-2\nn\n".getBytes(StandardCharsets.UTF_8)));
                int exitFail =(MenuSystemMethods.integerMenuOption("test 10 ", 1, 100));
                check("Method has exited without returning a value",  exitFail== -999);  //always fails if this line runs

            
            } catch (Exception ex) {
                boolean testExitCheck = true;
                check("Method has exited without returning a value",  testExitCheck);

            }   */
        } finally {

            System.setIn(originalInput);
        }


    }

    public static void 


    public static void main(String[] args) {
        testRegisterUser();

        System.out.println("Tests pass: " + passed);
        System.out.println("Tests Failed " + failed);
        
    }
    
}
