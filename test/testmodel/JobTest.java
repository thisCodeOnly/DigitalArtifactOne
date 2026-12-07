package test.testmodel;

public class JobTest{

   
    static int passed = 0;
    static int failed = 0;

    
    public static void check(String testDescription, int actual, int expected){

        if(expected==actual){

            System.out.println(testDescription + " passed" );
            passed++;
        
        } else{
            System.out.println(testDescription + " failed: expect " + expected + " but got " + actual );
            failed++;

        }


    }
    


    
    
    //check that a job can be added


    //check that a job user can be edited 


    //check that a job status can be set
    //c


}