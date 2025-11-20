import java.util.*;

/**
 * Write a description of class QUestion2 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class QUestion2
{
    public static void main(String [] args) {
       Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your grade (0-100): ");
        int grade = scanner.nextInt();

        // Use ternary to decide pass or fail
        String result = (grade >= 40) ? "Pass" : "Fail";

        System.out.println("Your result: " + result);

        scanner.close();
    }
        
    
}