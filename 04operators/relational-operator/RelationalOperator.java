public class RelationalOperator {
    public static void main(String[] args) {
        /*
         * Relational Operators in Java:
         * Used to compare two values. The result of a relational operation is a boolean (true or false).
         *
         * Operators:
         * 1. ==  (Equal to)           : true if both operands are equal
         * 2. !=  (Not equal to)       : true if operands are not equal
         * 3. >   (Greater than)       : true if left operand is greater than right
         * 4. <   (Less than)          : true if left operand is less than right
         * 5. >=  (Greater than or equal to) : true if left operand is greater or equal
         * 6. <=  (Less than or equal to)    : true if left operand is less or equal
         *
         * Note:
         * - Can be used with primitive numeric types (int, double, float, char, etc.)
         * - For reference types (objects), == compares references (memory addresses), not content.
         * - Use .equals() for content comparison in objects.
         */

        int a = 10;
        int b = 20;
        System.out.printLn('a: '+a+' b: '+b)
        System.out.println("a == b: " + (a == b));  // false
        System.out.println("a != b: " + (a != b));  // true
        System.out.println("a > b: " + (a > b));    // false
        System.out.println("a < b: " + (a < b));    // true
        System.out.println("a >= 10: " + (a >= 10)); // true
        System.out.println("b <= 15: " + (b <= 15)); // false

        double x = 5.5;
        double y = 5.5;

        System.out.println("x == y: " + (x == y));  // true
        System.out.println("x != y: " + (x != y));  // false

        char c1 = 'A';  // Unicode 65
        char c2 = 'B';  // Unicode 66

        System.out.println("c1 < c2: " + (c1 < c2));  // true (65 < 66)

        // Comparing references vs content for objects
        String str1 = new String("hello");
        String str2 = new String("hello");

        System.out.println("str1 == str2: " + (str1 == str2));       // false (different references)
        System.out.println("str1.equals(str2): " + str1.equals(str2)); // true (content equal)
    }
}
