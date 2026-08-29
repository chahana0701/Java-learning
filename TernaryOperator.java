public class TernaryOperator
{
    public static void main(String[] args)
    {
        int a = 10, b = 20;

        // Using ternary operator to find the maximum of two numbers
        int max = (a > b) ? a : b;
        System.out.println("The maximum value is: " + max);  // Output: The maximum value is: 20

        // Using ternary operator to check if a number is even or odd
        String result = (a % 2 == 0) ? "Even" : "Odd";
        System.out.println("The number is: " + result);  // Output: The number is: Even

        // Nested ternary operator
        int largest = (a > b) ? ((a > 15) ? a : 15) : ((b > 15) ? b : 15);
        System.out.println("The largest value is: " + largest);  // Output: The largest value is: 20
    }
}