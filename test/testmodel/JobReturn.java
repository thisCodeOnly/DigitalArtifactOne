package test.testmodel;
import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Scanner;
import model.Job;
import model.JobReturn;
import model.User;


public class JobReturn {

    
    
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
    

    public static void main(String[] args) {


        if ((passed+failed) == 16){
            System.out.println("All test ran successfully");
            System.out.println("Number of passed tests: " + passed);
            System.out.println("Number of failed tests: " + failed);
        }else{
            System.out.println("Not all test have ran expected 18, ran " + (passed+failed));
            System.out.println("Number of passed tests: " + passed);
            System.out.println("Number of failed tests: " + failed);

        }

        
    }


}
