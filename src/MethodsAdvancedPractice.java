import java.util.Arrays;

public class MethodsAdvancedPractice {

    // Static variable untuk demonstrasi
    private static int counter = 0;

    // Instance variable untuk demonstrasi
    private String instanceName;

    // Constructor
    public MethodsAdvancedPractice(String name) {
        this.instanceName = name;
        counter++;
    }

    public static void main(String[] args) {
        System.out.println("=== METHOD SIGNATURE DAN DECLARATION ===");
        System.out.println("calculate(int, int): " + calculate(5, 3));
        System.out.println("calculate(double, double): " + calculate(5.5, 3.2));
        System.out.println("calculate(int, int, int): " + calculate(1, 2, 3));
        System.out.println("calculate(String, String): " + calculate("Halo ", "Dunia"));

        System.out.println("\n=== METHOD OVERLOADING ===");
        print(42);
        print(3.14);
        print("Belajar Java");
        print(new int[]{1, 2, 3, 4});

        System.out.println("\n=== STATIC VS INSTANCE METHODS ===");
        incrementCounter();
        System.out.println("Counter sekarang: " + getCounter());
        MethodsAdvancedPractice obj = new MethodsAdvancedPractice("Objek1");
        obj.displayInfo();

        System.out.println("\n=== PASS BY VALUE - PRIMITIVES ===");
        int originalNumber = 10;
        System.out.println("Sebelum: " + originalNumber);
        modifyPrimitive(originalNumber);
        System.out.println("Sesudah: " + originalNumber);

        System.out.println("\n=== PASS BY VALUE OF REFERENCE - OBJECTS ===");
        int[] originalArray = {1, 2, 3, 4, 5};
        System.out.println("Sebelum: " + Arrays.toString(originalArray));
        modifyArray(originalArray);
        System.out.println("Sesudah: " + Arrays.toString(originalArray));

        System.out.println("\n=== REASSIGN ARRAY ===");
        int[] anotherArray = {10, 20, 30};
        System.out.println("Sebelum: " + Arrays.toString(anotherArray));
        reassignArray(anotherArray);
        System.out.println("Sesudah: " + Arrays.toString(anotherArray));

        System.out.println("\n=== ARRAY SEBAGAI PARAMETER DAN RETURN VALUE ===");
        int[] numbers = {64, 34, 25, 12, 22, 11, 90};
        int[] sortedCopy = sortArrayCopy(numbers);
        System.out.println("Asli: " + Arrays.toString(numbers));
        System.out.println("Copy terurut: " + Arrays.toString(sortedCopy));
        double[] stats = getArrayStats(numbers);
        System.out.println("Min: " + stats[0] + ", Max: " + stats[1] + ", Rata-rata: " + stats[2]);
        int[] merged = mergeArrays(new int[]{1, 2, 3}, new int[]{4, 5, 6});
        System.out.println("Merged array: " + Arrays.toString(merged));

        System.out.println("\n=== VARIABLE ARGUMENTS (VARARGS) ===");
        System.out.println("Sum(1,2,3): " + sum(1, 2, 3));
        printInfo("Nilai-nilai", 10, 20, 30, 40);

        System.out.println("\n=== METHOD CHAINING ===");
        Calculator calc = new Calculator(5);
        double result = calc.add(3).multiply(4).subtract(2).getResult();
        System.out.println("Hasil chaining: " + result);

        System.out.println("\n=== RECURSIVE METHODS ===");
        System.out.println("Faktorial(5): " + factorial(5));
        System.out.println("Fibonacci(6): " + fibonacci(6));
        int[] data = {10, 20, 30, 40, 50};
        System.out.println("Binary search 30: " + binarySearchRecursive(data, 30, 0, data.length - 1));

        System.out.println("\n=== UTILITY STATIC METHODS ===");
        System.out.println("2^5 = " + MathUtils.power(2, 5));
        System.out.println("Apakah 13 prima? " + MathUtils.isPrime(13));
        System.out.println("GCD 20 dan 8 = " + MathUtils.gcd(20, 8));

        System.out.println("Reverse 'level' = " + StringUtils.reverse("level"));
        System.out.println("Apakah 'level' palindrome? " + StringUtils.isPalindrome("level"));
        System.out.println("Jumlah kata: " + StringUtils.countWords("Belajar Java sangat menyenangkan"));

        int[][] matrix = {{1, 2, 3}, {4, 5, 6}};
        ArrayUtils.printMatrix(matrix);
        System.out.println("Array sama? " + ArrayUtils.areEqual(new int[]{1, 2}, new int[]{1, 2}));
    }

    // ===== METHOD OVERLOADING =====
    public static int calculate(int a, int b) { return a + b; }
    public static double calculate(double a, double b) { return a + b; }
    public static int calculate(int a, int b, int c) { return a + b + c; }
    public static String calculate(String a, String b) { return a + b; }

    public static void print(int value) { System.out.println("Integer: " + value); }
    public static void print(double value) { System.out.println("Double: " + value); }
    public static void print(String value) { System.out.println("String: " + value); }
    public static void print(int[] array) { System.out.println("Array: " + Arrays.toString(array)); }

    // ===== STATIC VS INSTANCE =====
    public static int getCounter() { return counter; }
    public static void incrementCounter() { counter++; }
    public String getInstanceName() { return instanceName; }
    public void setInstanceName(String name) { this.instanceName = name; }
    public void displayInfo() {
        System.out.println("Instance Name: " + instanceName);
        System.out.println("Total Objects: " + counter);
    }

    // ===== PASS BY VALUE =====
    public static void modifyPrimitive(int number) {
        number += 10;
        System.out.println("Dalam method modifyPrimitive: " + number);
    }

    public static void modifyArray(int[] array) {
        if (array.length > 0) array[0] = 999;
    }

    public static void reassignArray(int[] array) {
        array = new int[]{100, 200, 300};
        System.out.println("Dalam method reassignArray: " + Arrays.toString(array));
    }

    // ===== ARRAY METHODS =====
    public static int[] sortArrayCopy(int[] original) {
        int[] copy = Arrays.copyOf(original, original.length);
        Arrays.sort(copy);
        return copy;
    }

    public static double[] getArrayStats(int[] array) {
        int min = Arrays.stream(array).min().getAsInt();
        int max = Arrays.stream(array).max().getAsInt();
        double avg = Arrays.stream(array).average().getAsDouble();
        return new double[]{min, max, avg};
    }

    public static int[] mergeArrays(int[] a1, int[] a2) {
        int[] merged = new int[a1.length + a2.length];
        System.arraycopy(a1, 0, merged, 0, a1.length);
        System.arraycopy(a2, 0, merged, a1.length, a2.length);
        return merged;
    }

    // ===== VARARGS =====
    public static int sum(int... numbers) {
        int total = 0;
        for (int n : numbers) total += n;
        return total;
    }

    public static void printInfo(String title, int... values) {
        System.out.println(title + ": " + Arrays.toString(values));
    }

    // ===== RECURSIVE =====
    public static long factorial(int n) {
        if (n == 0) return 1;
        return n * factorial(n - 1);
    }

    public static int fibonacci(int n) {
        if (n <= 1) return n;
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static int binarySearchRecursive(int[] array, int target, int left, int right) {
        if (left > right) return -1;
        int mid = (left + right) / 2;
        if (array[mid] == target) return mid;
        if (target < array[mid]) return binarySearchRecursive(array, target, left, mid - 1);
        else return binarySearchRecursive(array, target, mid + 1, right);
    }

    // ===== UTILITY CLASSES =====
    public static class MathUtils {
        public static double power(double base, int exponent) {
            double result = 1;
            for (int i = 0; i < exponent; i++) result *= base;
            return result;
        }

        public static boolean isPrime(int number) {
            if (number < 2) return false;
            for (int i = 2; i <= Math.sqrt(number); i++) {
                if (number % i == 0) return false;
            }
            return true;
        }

        public static int gcd(int a, int b) {
            return b == 0 ? a : gcd(b, a % b);
        }
    }

    public static class StringUtils {
        public static String reverse(String str) {
            return new StringBuilder(str).reverse().toString();
        }

        public static boolean isPalindrome(String str) {
            return str.equalsIgnoreCase(reverse(str));
        }

        public static int countWords(String str) {
            return str.trim().split("\\s+").length;
        }
    }

    public static class ArrayUtils {
        public static void printMatrix(int[][] matrix) {
            System.out.println("Matrix:");
            for (int[] row : matrix) {
                System.out.println(Arrays.toString(row));
            }
        }

        public static int[] findDuplicates(int[] array) {
            java.util.Set<Integer> seen = new java.util.HashSet<>();
            java.util.Set<Integer> dup = new java.util.HashSet<>();
            for (int n : array) if (!seen.add(n)) dup.add(n);
            return dup.stream().mapToInt(Integer::intValue).toArray();
        }

        public static boolean areEqual(int[] a1, int[] a2) {
            return Arrays.equals(a1, a2);
        }
    }

    // ===== METHOD CHAINING =====
    public static class Calculator {
        private double value;
        public Calculator(double initial) { this.value = initial; }
        public Calculator add(double n) { this.value += n; return this; }
        public Calculator multiply(double n) { this.value *= n; return this; }
        public Calculator subtract(double n) { this.value -= n; return this; }
        public double getResult() { return value; }
    }
}
