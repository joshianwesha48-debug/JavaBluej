import java.util.Scanner;

/**
 * Write a description of class que2 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class que2
{
    public static void main(String[] args){
       Scanner scanner = new Scanner(System.in);


     System.out.print("Enter numeric grade: ");
     int grade = scanner.nextInt();


    String result = (grade >= 40) ? "Pass" : "Fail";


    System.out.println("\nResult:\n\t" + result);   
    }
}