package test.testcontroller;

public class MenuSystemTest {
    
    static int passed =0;
    static int failed =0;
    
    //This method increments passed and failed when called from a test methos
    public static void check(String testDescription, boolean actual){

        if(actual==true){    // can use true here is values set in the code too 

            System.out.println(testDescription + " passed" );
            passed++;
        
        } else{
            System.out.println(testDescription + " method returns " + actual );
            failed++;
        }

    }
    //This class was manually tested 
    // This file a placeholder for automated testing


    




}
