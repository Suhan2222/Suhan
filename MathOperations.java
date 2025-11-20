
/**
 * Write a description of class workshop1 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
    public class MathOperations {
    public static void main(String[] args) {

        // 1. Arithmetic Operators
        int a = 10, b = 3;
        System.out.println("Arithmetic Operators:");
        System.out.println("a + b = " + (a + b));  // Addition
        System.out.println("a - b = " + (a - b));  // Subtraction
        System.out.println("a * b = " + (a * b));  // Multiplication
        System.out.println("a / b = " + (a / b));  // Division
        System.out.println("a % b = " + (a % b));  // Modulus

        // 2. Unary Operators (Post-increment & Pre-increment)
        int x = 5;
        System.out.println("\nUnary Operators:");
        System.out.println("x = " + x);
        System.out.println("x++ = " + (x++));  // post-increment
        System.out.println("After x++: " + x);
        System.out.println("++x = " + (++x));  // pre-increment

        // 3. Assignment Operators
        int y = 10;
        System.out.println("\nAssignment Operators:");
        y += 5;      // y = y + 5
        System.out.println("y += 5 → " + y);
        y *= 2;      // y = y * 2
        System.out.println("y *= 2 → " + y);

        // 4. Relational Operators
        System.out.println("\nRelational Operators:");
        System.out.println("a > b: " + (a > b));
        System.out.println("a < b: " + (a < b));
        System.out.println("a == b: " + (a == b));
        System.out.println("a != b: " + (a != b));

        // 5. Logical Operators
        boolean p = true, q = false;
        System.out.println("\nLogical Operators:");
        System.out.println("p && q: " + (p && q)); // AND
        System.out.println("p || q: " + (p || q)); // OR
        System.out.println("!p: " + (!p));         // NOT

         // 6. Ternary Operator
        int num = 7;
        String result = (num % 2 == 0) ? "Even" : "Odd";
        System.out.println("\nTernary Operator:");
        System.out.println(num + " is " + result);
    }
}
        

