class ArithmeticOperator {
    public static void main(String[] args) {
        int a = 10;
        int b = 5;

        // Basic integer arithmetic
        System.out.println("a + b = " + (a + b));   // 15
        System.out.println("a - b = " + (a - b));   // 5
        System.out.println("a * b = " + (a * b));   // 50
        System.out.println("a / b = " + (a / b));   // 2 (integer division)
        System.out.println("a % b = " + (a % b));   // 0
        
        // Integer division truncates decimal
        System.out.println("7 / 2 = " + (7 / 2));  // 3

        // To get floating point result, cast one operand
        System.out.println("7 / 2.0 = " + (7 / 2.0)); // 3.5

        // Mixing int and double promotes int to double
        double d = 2.5;
        int i = 4;
        System.out.println("i + d = " + (i + d));   // 6.5

        // byte and short promoted to int in arithmetic
        byte x = 10;
        byte y = 20;
        // byte z = x + y; // Compilation error, x+y promoted to int
        byte z = (byte)(x + y); // Explicit cast needed
        System.out.println("byte x + y (with cast) = " + z); // 30

        // long = int*int // multiplication will happen between two int so overflow if goes beyond int max value to fix that:
        // long =long *int or long = long * long
        // compound assignment operator do implicit typecasting
        byte num=7;
        num=num+34; // error:  incompatible types
        num+=34; // no error implicit typecasting


        // char acts as int (Unicode code point)
        char c = 'A';  // Unicode 65
        System.out.println("c + 1 = " + (c + 1));  // 66

        // Floating-point arithmetic
        double f1 = 5.5;
        double f2 = 2.0;
        System.out.println("f1 / f2 = " + (f1 / f2)); // 2.75
        System.out.println("f1 % f2 = " + (f1 % f2)); // 1.5

        // Division by zero (integer) throws exception
        int zero = 0;
        // System.out.println("10 / 0 = " + (10 / zero)); // Throws ArithmeticException

        // Division by zero (floating point) returns Infinity or NaN
        System.out.println("10.0 / 0.0 = " + (10.0 / 0.0)); // Infinity
        System.out.println("-10.0 / 0.0 = " + (-10.0 / 0.0)); // -Infinity
        System.out.println("0.0 / 0.0 = " + (0.0 / 0.0));   // NaN

        // Modulus by zero (integer) throws exception
        // System.out.println("10 % 0 = " + (10 % zero)); // Throws ArithmeticException

        // Modulus by zero (floating point) returns NaN
        System.out.println("10.0 % 0.0 = " + (10.0 % 0.0)); // NaN

        // Overflow example (no error, wrap around)
        int maxInt = Integer.MAX_VALUE;
        System.out.println("Integer.MAX_VALUE + 1 = " + (maxInt + 1)); // -2147483648 (wraps)

        // Using Math.addExact to catch overflow
        try {
            int safeSum = Math.addExact(maxInt, 1);
            System.out.println("Safe sum: " + safeSum);
        } catch (ArithmeticException e) {
            System.out.println("Overflow caught with Math.addExact!");
        }

        // Unary operators
        int neg = -a;
        System.out.println("Unary minus of a: " + neg);  // -10

        double negD = -d;
        System.out.println("Unary minus of d: " + negD); // -2.5

        // Operator precedence
        System.out.println("10 + 2 * 3 = " + (10 + 2 * 3));     // 16
        System.out.println("(10 + 2) * 3 = " + ((10 + 2) * 3)); // 36

        // keep in mind increment and decrement operator
    }
}



/*
/*
===============================
DETAILED NOTES ON ARITHMETIC OPERATORS IN JAVA
===============================

Java supports the following basic arithmetic operators:

    +   Addition
    -   Subtraction
    *   Multiplication
    /   Division
    %   Modulus (remainder)

These operators can be used with **primitive numeric types**:
    - byte
    - short
    - int
    - long
    - float
    - double
    - char

-----------------------------
1. TYPE PROMOTION RULES
-----------------------------

Java performs **automatic type promotion** when operands are of different types:

1.1 If one operand is a **floating-point** (`float` or `double`), the other is converted to floating-point.
    Example:
        int a = 5;
        double b = 2.5;
        double result = a + b; // 'a' is promoted to double

1.2 Small integer types (`byte`, `short`, `char`) are promoted to **int** before the operation.
    Example:
        byte b1 = 10, b2 = 20;
        byte b3 = b1 + b2;  // Compilation Error!
        // 'b1 + b2' is promoted to int, so assignment to byte fails without cast

        Correct:
        byte b3 = (byte)(b1 + b2);

-----------------------------
2. INTEGER DIVISION
-----------------------------

When both operands are integers (`int`, `long`, etc.), division returns the integer quotient:
    int a = 7, b = 2;
    System.out.println(a / b); // Outputs 3, not 3.5

To get decimal result, at least one operand must be float/double:
    System.out.println((double)a / b); // Outputs 3.5

-----------------------------
3. MODULUS OPERATOR (%)
-----------------------------

Returns the remainder of division:
    10 % 3 = 1
    -10 % 3 = -1 (sign of numerator is preserved)

Can be used with floating-point types:
    double a = 5.5 % 2; // 1.5

-----------------------------
4. EXCEPTION BEHAVIOR
-----------------------------

4.1 DIVISION BY ZERO

- Integer division by zero throws **ArithmeticException** at runtime:
    int a = 10, b = 0;
    System.out.println(a / b); // Exception: java.lang.ArithmeticException: / by zero

- Floating-point division by zero does **not** throw an exception; it follows IEEE 754 standard:
    double a = 10.0, b = 0.0;
    System.out.println(a / b); // Outputs: Infinity
    System.out.println(-a / b); // Outputs: -Infinity
    System.out.println(0.0 / 0.0); // Outputs: NaN (Not a Number)

4.2 MODULUS BY ZERO

- Integer modulus by zero also throws **ArithmeticException**:
    int x = 10, y = 0;
    System.out.println(x % y); // Exception: / by zero

- Floating-point modulus by zero returns NaN:
    double x = 10.0, y = 0.0;
    System.out.println(x % y); // NaN

-----------------------------
5. MIXING DIFFERENT DATA TYPES
-----------------------------

5.1 int + double => double
5.2 float + long => float
5.3 char + int => int (char is treated as a number based on Unicode value)
5.4 byte + short => int

Examples:
    int i = 5;
    double d = 3.2;
    System.out.println(i + d); // 8.2

    char c = 'A'; // Unicode 65
    System.out.println(c + 1); // 66

-----------------------------
6. BEHAVIOR WITH UNARY OPERATORS
-----------------------------

Unary `+` and `-` can be used:
    int a = 5;
    System.out.println(-a); // -5

Also works with other types:
    double d = 2.5;
    System.out.println(-d); // -2.5

-----------------------------
7. ASSOCIATIVITY AND PRECEDENCE
-----------------------------

Operator Precedence (High to Low):
    *, /, %  → higher precedence than + and -

Associativity: **Left to right** for all arithmetic operators

Example:
    int result = 10 + 2 * 3; // result = 16, not 36
    int result = (10 + 2) * 3; // result = 36

-----------------------------
8. OVERFLOW AND UNDERFLOW
-----------------------------

Java does **not** throw exception on integer overflow:
    int max = Integer.MAX_VALUE; // 2147483647
    System.out.println(max + 1); // -2147483648 (wrap-around behavior)

Use `Math.addExact()`, `Math.subtractExact()` to detect overflows (throws ArithmeticException):
    int result = Math.addExact(max, 1); // throws exception

-----------------------------
9. SPECIAL CASES
-----------------------------

- Division of zero:
    System.out.println(0 / 10); // 0
    System.out.println(0.0 / 10.0); // 0.0

- Negative zero:
    double a = -0.0;
    double b = 0.0;
    System.out.println(a == b); // true (but representations are different)

-----------------------------
10. COMMON PITFALLS
-----------------------------

- Integer division unintentionally:
    double result = 5 / 2; // result = 2.0 (wrong)
    Correct: double result = 5 / 2.0; // result = 2.5

- Implicit type promotion errors:
    byte b = 10;
    b = b + 1; // Error (b + 1 is int)

    Correct: b = (byte)(b + 1);

===============================
*/

