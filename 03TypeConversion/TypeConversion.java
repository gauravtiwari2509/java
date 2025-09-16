public class TypeConversion {
    public static void main(String[] args) {
        System.out.println("=== Implicit (Widening) Conversion ===");
        implicitConversion();

        System.out.println("\n=== Explicit (Narrowing) Conversion ===");
        explicitConversion();

        System.out.println("\n=== Autoboxing and Unboxing ===");
        autoboxingUnboxing();

        System.out.println("\n=== String Conversion ===");
        stringConversion();
    }

    // Widening conversion: smaller to larger type, implicit by Java
    // No data loss, automatic by compiler
    static void implicitConversion() {
        byte b = 10;
        short s = b;       // byte -> short
        int i = s;         // short -> int
        long l = i;        // int -> long
        float f = l;       // long -> float
        double d = f;      // float -> double

        System.out.println("byte b = " + b);
        System.out.println("short s = " + s);
        System.out.println("int i = " + i);
        System.out.println("long l = " + l);
        System.out.println("float f = " + f);
        System.out.println("double d = " + d);
    }

    // Narrowing conversion: larger to smaller type, explicit cast required
    // Possible data loss, must use casting operator
    static void explicitConversion() {
        double d = 100.04;
        float f = (float) d;       // double -> float
        long l = (long) f;         // float -> long
        int i = (int) l;           // long -> int
        short s = (short) i;       // int -> short
        byte b = (byte) s;         // short -> byte

        System.out.println("double d = " + d);
        System.out.println("float f = " + f);
        System.out.println("long l = " + l);
        System.out.println("int i = " + i);
        System.out.println("short s = " + s);
        System.out.println("byte b = " + b);
    }

    // Autoboxing and Unboxing: automatic conversion between primitives and wrapper classes
    static void autoboxingUnboxing() {
        // Autoboxing: primitive to wrapper object
        int primInt = 50;
        Integer wrappedInt = primInt;  // automatic conversion

        // Unboxing: wrapper object to primitive
        Integer wrappedInt2 = 100;
        int primInt2 = wrappedInt2;    // automatic conversion

        System.out.println("Primitive int: " + primInt);
        System.out.println("Wrapped Integer: " + wrappedInt);
        System.out.println("Wrapped Integer 2: " + wrappedInt2);
        System.out.println("Primitive int 2: " + primInt2);
    }

    // String conversion: primitives to strings and vice versa
    static void stringConversion() {
        int i = 123;
        double d = 45.67;

        // Primitive to String
        String str1 = String.valueOf(i);
        String str2 = d + "";  // concatenation with empty string

        // String to primitive
        int parsedInt = Integer.parseInt(str1);
        double parsedDouble = Double.parseDouble(str2);

        System.out.println("String from int: " + str1);
        System.out.println("String from double: " + str2);
        System.out.println("Parsed int from string: " + parsedInt);
        System.out.println("Parsed double from string: " + parsedDouble);
    }
}
