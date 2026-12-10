package test.testmodel;
import model.SuperUser;
import controller.MenuSystemMethods;



public class SuperUserTest {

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
    
    
    public static void toStringTest(){
        SuperUser testAdmin = new SuperUser(1, "testAdmin", "t@email.com", "Test", "Admin", "pass", 1001, true );
        String expected = "User ID: 1, User name: testAdmin, First name: Test, Last name: Admin, Email: t@email.com , Password: pass, Phone extension: 1001, Is Admin: true";
        boolean test1 = expected.equals((testAdmin.toString()));
        check("Test toString method prints to console", test1 );

    }

    public static void main(String[] args) {
        toStringTest();
        System.out.println("One test expected, result: ");
        System.out.println("Tests passed: " + passed);
        System.out.println("Tests failed: " + failed);
    }



}
