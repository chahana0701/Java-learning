public class AssignmentOperators
{
    public static void main(String[] args)
    {
        // Initialize variables
        int a = 10, b = 5;

        // Simple Assignment (=)
        a = b;  // a is assigned the value of b (a = 5)
        System.out.println("Simple Assignment: a = " + a);  // Output: a = 5

        // Addition Assignment (+=)
        a += b;  // a = a + b (5 + 5)
        System.out.println("Addition Assignment: a = " + a);  // Output: a = 10

        // Subtraction Assignment (-=)
        a -= b;  // a = a - b (10 - 5)
        System.out.println("Subtraction Assignment: a = " + a);  // Output: a = 5

        // Multiplication Assignment (*=)
        a *= b;  // a = a * b (5 * 5)
        System.out.println("Multiplication Assignment: a = " + a);  // Output: a = 25

        // Division Assignment (/=)
        a /= b;  // a = a / b (25 / 5)
        System.out.println("Division Assignment: a = " + a);  // Output: a = 5

        // Modulus Assignment (%=)
        a %= b;  // a = a % b (5 % 5)
        System.out.println("Modulus Assignment: a = " + a);  // Output: a = 0

        
    }
}