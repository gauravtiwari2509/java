public class LogicalOperator {
    public static void main(String[] args) {
        /*
         * Logical Operators in Java:
         * These operators are used to perform logical operations on boolean expressions.
         *
         * 1. Logical AND (&&)
         *    - Returns true if BOTH operands are true.
         *    - If the first operand is false, the second is NOT evaluated (short-circuit).
         *
         * 2. Logical OR (||)
         *    - Returns true if at least one operand is true.
         *    - If the first operand is true, the second is NOT evaluated
         
         * Summary:
         * Operator   Description          Example
         * &&         Logical AND          true && false = false
         * ||         Logical OR           true || false = true
         * !          Logical NOT          !true = false
         */

        boolean a = true;
        boolean b = false;

        // Logical AND (&&)
        System.out.println("a && b = " + (a && b)); // false

        // Logical OR (||)
        System.out.println("a || b = " + (a || b)); // true

        // Logical NOT (!)
        System.out.println("!a = " + (!a)); // false

        int x = 5;
        int y = 10;

        // Using &&
        // The right side is evaluated only if left side is true
        if (x < y && ++x < y) {
            System.out.println("Inside if with &&: x = " + x); // x incremented
        }

        // Reset x
        x = 5;

        // Using &
        // Both sides evaluated regardless
        if (x < y & ++x < y) {
            System.out.println("Inside if with &: x = " + x); // x incremented
        }

        // Reset x
        x = 5;

        // Using ||
        // Right side NOT evaluated if left side is true
        if (x < y || ++x > y) {
            System.out.println("Inside if with ||: x = " + x); // x not incremented
        }

        // Reset x
        x = 5;

        // Using |
        // Both sides evaluated regardless
        if (x < y | ++x > y) {
            System.out.println("Inside if with |: x = " + x); // x incremented
        }

        /*
         * Summary on short-circuiting:
         * - && and || short-circuit: right side may NOT execute
         * - & and | do NOT short-circuit: right side ALWAYS executes
         */
    }
}
