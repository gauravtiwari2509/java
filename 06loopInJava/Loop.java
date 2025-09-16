public class Loop {
    public static void main(String[] args) {
        /*
         * Loops in Java:
         * Loops are used to execute a block of code repeatedly as long as a given condition is true.
         * They help reduce code redundancy and automate repetitive tasks.
         *
         * Types of loops in Java:
         * 1. for loop
         * 2. while loop
         * 3. do-while loop
         * 4. enhanced for loop (for-each)
         */

        // 1. for loop
        /*
         * Syntax:
         * for(initialization; condition; update) {
         *     // code to execute
         * }
         *
         * - initialization: executed once before the loop starts
         * - condition: evaluated before every iteration; loop runs while true
         * - update: executed after each iteration
         *
         * Example: Print numbers from 1 to 5
         */
        for (int i = 1; i <= 5; i++) {
            System.out.print(i + " "); // Output: 1 2 3 4 5
        }
        System.out.println();

        // 2. while loop
        /*
         * Syntax:
         * while(condition) {
         *     // code to execute
         * }
         *
         * - condition checked before each iteration
         * - loop body may not execute at all if condition is false initially
         *
         * Example: Print numbers from 1 to 5
         */
        int j = 1;
        while (j <= 5) {
            System.out.print(j + " "); // Output: 1 2 3 4 5
            j++;
        }
        System.out.println();

        // 3. do-while loop
        /*
         * Syntax:
         * do {
         *     // code to execute
         * } while(condition);
         *
         * - loop body executes at least once before condition is checked
         *
         * Example: Print numbers from 1 to 5
         */
        int k = 1;
        do {
            System.out.print(k + " "); // Output: 1 2 3 4 5
            k++;
        } while (k <= 5);
        System.out.println();

        // 4. enhanced for loop (for-each)
        /*
         * Syntax:
         * for(type variable : arrayOrCollection) {
         *     // code to execute
         * }
         *
         * - Used to iterate over arrays or collections
         * - Simplifies loop syntax when you just need to access each element
         *
         * Example: Print elements of an array
         */
        int[] arr = {10, 20, 30, 40, 50};
        for (int num : arr) {
            System.out.print(num + " "); // Output: 10 20 30 40 50
        }
        System.out.println();

        /*
         * Important concepts related to loops:
         *
         * a) Nested loops:
         * - You can put one loop inside another.
         * - Useful for multi-dimensional data or complex iteration.
         *
         * Example: Print a 3x3 matrix of stars (*)
         */
        for (int row = 1; row <= 3; row++) {
            for (int col = 1; col <= 3; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        /*
         * b) Break statement:
         * - Used to exit the loop immediately, regardless of condition.
         * - Useful for stopping the loop on certain conditions.
         */
        System.out.println("Break example:");
        for (int i = 1; i <= 10; i++) {
            if (i == 5) {
                break; // exit loop when i is 5
            }
            System.out.print(i + " "); // Output: 1 2 3 4
        }
        System.out.println();

        /*
         * c) Continue statement:
         * - Skips the current iteration and proceeds to the next iteration.
         * - Useful for skipping certain values or conditions inside the loop.
         */
        System.out.println("Continue example:");
        for (int i = 1; i <= 5; i++) {
            if (i == 3) {
                continue; // skip when i is 3
            }
            System.out.print(i + " "); // Output: 1 2 4 5
        }
        System.out.println();

        /*
         * d) Infinite loops:
         * - A loop that never ends because the condition never becomes false.
         * - Example:
         *    while(true) {
         *       // code here runs forever unless break is used inside
         *    }
         * - Infinite loops are used in servers or programs that need to run continuously.
         * - Be careful to include a break or exit condition to avoid program freeze.
         */

        /*
         * Summary:
         * | Loop Type      | Condition Checked | Executes At Least Once? | Use Case                      |
         * |----------------|-------------------|------------------------|-------------------------------|
         * | for            | Before each loop  | No                     | Known number of iterations     |
         * | while          | Before each loop  | No                     | Unknown iterations, condition based |
         * | do-while       | After each loop   | Yes                    | Execute at least once          |
         * | enhanced for   | N/A               | N/A                    | Traversing arrays or collections|
         */
    }
}
