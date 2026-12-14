package test.testmodel;
import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Scanner;
import model.SuperUser;
import model.User;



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
    
    //Check the toString returns an expect value
    public static void toStringTest(){
        SuperUser testAdmin = new SuperUser(1, "testAdmin", "t@email.com", "Test", "Admin", "pass", 1001, true );
        String expected = "User ID: 1, User name: testAdmin, First name: Test, Last name: Admin, Email: t@email.com , Password: pass, Phone extension: 1001, Is Admin: true";
        boolean test1 = expected.equals((testAdmin.toString()));
        check("Test toString method prints to console", test1 );

    }

    // create a new test User array list with 2 test users and a super User 
    // check they can be found and check that the methods handles not found 
    // conditions and other while loop conditions as expected
    public static void findUserTest(){
        
        ArrayList <User> testUserList = new ArrayList<User>();
        User expectedUser = new User (1, "standarduser",  "test@email.com", "Edit", "Testing", "pass", 1234);
        SuperUser expectedAdmin = new SuperUser(3, "testAdmin", "admin@admin.net", "test", "admin", "past", 1001, true);
        testUserList.add(expectedUser);
        testUserList.add(new User (2, "testUser", "email@email.com", "Zz", "Top", "test", 1111));
        testUserList.add(expectedAdmin);

        //1. check a standard user is returned
        Scanner scanner = new Scanner(new ByteArrayInputStream("STANDARDUSER\n".getBytes(StandardCharsets.UTF_8)));
        User userFind = SuperUser.findUser(scanner, testUserList);
        check("findUser searches the supplied user list", userFind == expectedUser);

        //2. check an invalid user can b enetered and a cancel of the search
        scanner = new Scanner(new ByteArrayInputStream("nosuchuser\nn\n".getBytes(StandardCharsets.UTF_8)));
        User userFindCancel = SuperUser.findUser(scanner, testUserList);
        check("Invalid user and cancel path test ", userFindCancel == null);
        
        //3. check an invalid user can b enetered and a cancel of the search
        scanner = new Scanner(new ByteArrayInputStream("nosuchuser\ny\nSTANDARDUSER\n".getBytes(StandardCharsets.UTF_8)));
        User userFind2 = SuperUser.findUser(scanner, testUserList);
        check("Invalid user and successful retry path test ", userFind2 == expectedUser);

        //4. find an admin user
        scanner = new Scanner(new ByteArrayInputStream("TESTADMIN\n".getBytes(StandardCharsets.UTF_8)));
        User adminFind = SuperUser.findUser(scanner, testUserList);
        check("Invalid user and successful retry path test ", adminFind == expectedAdmin);


        

    }




    public static void main(String[] args) {
        toStringTest();
        findUserTest();
        System.out.println("Three tests expected, result: ");
        System.out.println("Tests passed: " + passed);
        System.out.println("Tests failed: " + failed);
    }



}
