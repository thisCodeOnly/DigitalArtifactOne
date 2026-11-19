public class MenuSystemTest{

    static int passed =0;
    static int failed =0;

    public static void check(String testDescription, int actual, int expected){

        if(expected==actual){    // can use true here is values set in the code too 

            System.out.println(testDescription + " passed" );
            passed++;
        
        } else{
            System.out.println(testDescription + " failed: expect " + expected + " but got " + actual );

        }


    }
       
       
       
       
       
       
       
    



    }



     // check menu options 1 to 4 work

     //check that a chatacer isn't integer field

     //check that the program exits with a YES, yes, y or Y

     //check that the program continues if No or NO or N are entered


}