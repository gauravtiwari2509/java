public class DataTypes {
    public static void main(String[] args) {
        System.out.println("=== Integer Data Types ===");
        TestInt.run();

        System.out.println("\n=== Decimal Data Types ===");
        TestDecimal.run();

        System.out.println("\n=== Character Data Types ===");
        TestChar.run();
        
        System.out.println("\n=== Boolean Data Types ===");
        Boolean.run();
    }
}

class TestInt {
    public static void run() {
        System.out.println("byte min value: " + Byte.MIN_VALUE + " byte max value: " + Byte.MAX_VALUE);
        System.out.println("short min value: " + Short.MIN_VALUE + " short max value: " + Short.MAX_VALUE);
        System.out.println("int min value: " + Integer.MIN_VALUE + " int max value: " + Integer.MAX_VALUE);
        System.out.println("long min value: " + Long.MIN_VALUE + " long max value: " + Long.MAX_VALUE);

        System.out.println("size of byte: " + Byte.SIZE + " bits");
        System.out.println("size of short: " + Short.SIZE + " bits");
        System.out.println("size of int: " + Integer.SIZE + " bits");
        System.out.println("size of long: " + Long.SIZE + " bits");
    }
}

class TestDecimal {
    public static void run() {
        System.out.println("float min value: " + Float.MIN_VALUE + " float max value: " + Float.MAX_VALUE);
        System.out.println("double min value: " + Double.MIN_VALUE + " double max value: " + Double.MAX_VALUE);

        float mySalary = 1000.123456789123456789f;
        double yourSalary = 1000.123456789123456789;

        System.out.println("my salary (float): " + mySalary);       // precision ~7 digits
        System.out.println("your salary (double): " + yourSalary);  // precision ~15-16 digits
    }
}

class TestChar {
    public static void run() {
        char myChar = 'G';
        System.out.println("my char: " + myChar);

        System.out.println("size of char: " + Character.SIZE + " bits");
        System.out.println("character min value: " + (int) Character.MIN_VALUE + " char max value: " + (int) Character.MAX_VALUE);
    }
}
class TestBoolean{
    public static void run(){
        boolean flag = true;
        System.out.println("flag: " + flag);
         // size of boolean is not defined in Java, it's JVM dependent. Here, we use Byte.SIZE as a placeholder.
    }
}
