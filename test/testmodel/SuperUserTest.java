package test.testmodel;
import model.SuperUser;
import controller.MenuSystemMethods;



public class SuperUserTest {
    
    public static void toStringTest(){
        SuperUser testAdmin = new SuperUser(1, "testAdmin", "t@email.com", "Test", "Admin", "pass", 1001, true );
        System.out.println(testAdmin);

    }

    public static void main(String[] args) {
        toStringTest();
    }

}
