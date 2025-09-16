
public class BitwiseOperator{
    public static void main(String[] args){
        // Bitwise operators (&, |, ^, ~, <<, >>, >>>) only work on integral types: byte, short, int, long, and char.
        // and operator &
        // or operator |
        // xor operator ^
        // not operator ~
        // left shift operator <<
        // right shift operator >>
        // unsigned right shift operator >>>

        int a = 5;  // Binary: 0101
        int b = 3;  // Binary: 0011

        // Bitwise AND
        System.out.println("a & b = " + (a & b)); // 0001 = 1

        // Bitwise OR
        System.out.println("a | b = " + (a | b)); // 0111 = 7

        // Bitwise XOR
        System.out.println("a ^ b = " + (a ^ b)); // 0110 = 6

        // Bitwise NOT (unary operator)
        // For positive numbers, ~n = -(n+1)
        System.out.println("~a = " + (~a));       // ~0101 = 1010 (in 2's complement for 32-bit int) = -6

        // Left Shift (<<)
        // a << n is equivalent to a * 2^n
        System.out.println("a << 1 = " + (a << 1)); // 0101 << 1 = 1010 = 10
        System.out.println("a << 2 = " + (a << 2)); // 0101 << 2 = 010100 = 20

        // Signed Right Shift (>>)
        // a >> n is equivalent to a / 2^n, preserves sign
        System.out.println("a >> 1 = " + (a >> 1)); // 0101 >> 1 = 0010 = 2
        System.out.println("a >> 2 = " + (a >> 2)); // 0101 >> 2 = 0001 = 1

        int negA = -5; // Binary (2's complement for 8-bit example): 11111011
        System.out.println("negA >> 1 = " + (negA >> 1)); // 11111011 >> 1 = 11111101 = -3 (sign extended)

        // Unsigned Right Shift  (>>>)
        // Fills with 0s on the left, regardless of sign
        System.out.println("negA >>> 1 = " + (negA >>> 1)); // 11111011 >>> 1 = 01111101 (fills with 0) = 2147483645 (for 32-bit int)
        System.out.println("a >>> 1 = " + (a >>> 1));
        System.out.println("a >>> 2 = " + (a >>> 2));


    }
}