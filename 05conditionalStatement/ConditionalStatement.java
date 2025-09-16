public class ConditionalStatement {
    public static void main(String[] args) {
        /*
         * Conditional Statements in Java:
         * Used to perform different actions based on different conditions.
         * They control the flow of execution depending on boolean expressions.
         *
         * Types of Conditional Statements:
         * 1. if statement
         * 2. if-else statement
         * 3. if-else-if ladder
         * 4. switch statement
         */

        // 1. if statement
        // Syntax:
        // if(condition) {
        //     // code to execute if condition is true
        // }
        int a = 10;
        if (a > 5) {
            System.out.println("a is greater than 5");
        }

        // 2. if-else statement
        // Syntax:
        // if(condition) {
        //     // code if true
        // } else {
        //     // code if false
        // }
        if (a % 2 == 0) {
            System.out.println("a is even");
        } else {
            System.out.println("a is odd");
        }

        // 3. if-else-if ladder
        // Useful when you have multiple conditions to check
        int marks = 85;
        if (marks >= 90) {
            System.out.println("Grade A");
        } else if (marks >= 75) {
            System.out.println("Grade B");
        } else if (marks >= 60) {
            System.out.println("Grade C");
        } else {
            System.out.println("Fail");
        }

        // 4. switch statement
        // An alternative to if-else-if ladder, works with byte, short, int, char, String, enum
        int day = 3;
        switch (day) {
            case 1:
                System.out.println("Monday");
                break; // break is required to exit the switch
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            default:
                System.out.println("Invalid day");
        }

        /*
         * Notes:
         * - Conditions inside if/else must evaluate to boolean.
         * - Use 'break' in switch cases to avoid fall-through.
         * - Since Java 14, switch expressions can return values (advanced topic).
         */
    }
}
