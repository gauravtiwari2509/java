public class ArrayNotes {
    public static void main(String[] args) {
        // 1. Declaration and Initialization
        int[] arr1 = new int[5];              // array of 5 ints, default values 0
        int[] arr2 = {10, 20, 30, 40, 50};   // array literal initialization

        // 2. Accessing elements
        System.out.println("First element arr2[0]: " + arr2[0]);  // 10
        arr1[0] = 100;
        System.out.println("Updated arr1[0]: " + arr1[0]);        // 100

        // 3. Length property
        System.out.println("Length of arr2: " + arr2.length);    // 5

        // 4. Iterating over array
        System.out.print("Elements of arr2: ");
        for (int i = 0; i < arr2.length; i++) {
            System.out.print(arr2[i] + " ");
        }
        System.out.println();

        // 5. Enhanced for loop (for-each)
        System.out.print("Using enhanced for loop: ");
        for (int num : arr2) {
            System.out.print(num + " ");
        }
        System.out.println();

        // 6. Multi-dimensional arrays
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        System.out.println("2D array element matrix[1][2]: " + matrix[1][2]); // 6

        System.out.println("Print 2D array:");
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        } 

        // 7. Array copying
        int[] copy = new int[arr2.length];
        System.arraycopy(arr2, 0, copy, 0, arr2.length);
        System.out.print("Copied array: ");
        for (int n : copy) System.out.print(n + " ");
        System.out.println();

        // 8. Common array exceptions:

        // 8.1 ArrayIndexOutOfBoundsException
        try {
            System.out.println(arr2[10]); // Invalid index
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Exception caught: " + e);
        }

        // 8.2 NullPointerException when array reference is null
        int[] nullArray = null;
        try {
            System.out.println(nullArray.length); // Null pointer access
        } catch (NullPointerException e) {
            System.out.println("Exception caught: " + e);
        }

        // 9. Arrays utility class examples (java.util.Arrays)
        java.util.Arrays.sort(arr2);
        System.out.print("Sorted arr2: ");
        for (int n : arr2) System.out.print(n + " ");
        System.out.println();

        int idx = java.util.Arrays.binarySearch(arr2, 30);
        System.out.println("Index of 30 in arr2 after sorting: " + idx);

        // 10. Array cloning (shallow copy)
        int[] cloned = arr2.clone();
        System.out.println("Cloned array equals original? " + (cloned == arr2)); // false

        // 11. Jagged arrays (non-rectangular)
        int[][] jagged = new int[3][];
        jagged[0] = new int[2];
        jagged[1] = new int[4];
        jagged[2] = new int[1];

        jagged[0][0] = 10; jagged[0][1] = 20;
        jagged[1][0] = 30; jagged[1][1] = 40; jagged[1][2] = 50; jagged[1][3] = 60;
        jagged[2][0] = 70;

        System.out.println("Jagged array contents:");
        for (int i = 0; i < jagged.length; i++) {
            for (int j = 0; j < jagged[i].length; j++) {
                System.out.print(jagged[i][j] + " ");
            }
            System.out.println();
        }
    }
}