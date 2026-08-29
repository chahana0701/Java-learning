public class UnaryOperators
{
    public static void main(String[] args)
    {
        // Initialize variables
        int a = 5, b = -10;
        boolean isTrue = true;

        // Unary Plus (+)
        System.out.println("Unary Plus (+a): " + (+a)); // Output: 5

        // Unary Minus (-)
        System.out.println("Unary Minus (-b): " + (-b)); // Output: 10

        // Pre-Increment (++a)
        System.out.println("Pre-Increment (++a): " + (++a)); // Output: 6

        // Post-Increment (a++)
        System.out.println("Post-Increment (a++): " + (a++)); // Output: 6
        System.out.println("Value after Post-Increment: " + a); // Output: 7

        // Pre-Decrement (--a)
        System.out.println("Pre-Decrement (--a): " + (--a)); // Output: 6

        // Post-Decrement (a--)
        System.out.println("Post-Decrement (a--): " + (a--)); // Output: 6
        System.out.println("Value after Post-Decrement: " + a); // Output: 5

        // Logical NOT (!)
        System.out.println("Logical NOT (!isTrue): " + (!isTrue)); // Output: false

        // Bitwise Complement (~)
        System.out.println("Bitwise Complement (~a): " + (~a)); // Output: -6
    }
}