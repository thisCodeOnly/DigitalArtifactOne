package test.testmodel;
import model.User;
import controller.MenuSystemMethods;
import java.io.InputStream;
import java.io.InputStream;
import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;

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
            //1. Check it works with a valid integer and the upper limit - validChoice
            // text options to register a unique new user
            System.setIn(new ByteArrayInputStream("TestingOnly\nemail\nTesing\nOnly\npass\n1234\ny\n".getBytes(StandardCharsets.UTF_8)));  
            boolean validChoice = User.registerUser("test/testdata/users.ser");
            check("Register a new unique user ", validChoice);

            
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


    public static void main(String[] args) {
        testRegisterUser();
        
    }
    
}
