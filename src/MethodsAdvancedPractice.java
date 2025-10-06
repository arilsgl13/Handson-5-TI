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
        /*
         * PRAKTIK HANDS-ON: Methods Advanced
         *
         * Instruksi: Lengkapi semua latihan di bawah ini untuk menguasai
         * method signature, overloading, pass by value/reference, static vs instance methods.
         */

        // ===== METHOD SIGNATURE DAN DECLARATION =====
        System.out.println("=== METHOD SIGNATURE DAN DECLARATION ===");

        // Latihan 1: Memahami komponen method signature
        // - Panggil method dengan signature berbeda untuk melihat perbedaannya
        // - Gunakan method overloading untuk mendemonstrasikan signature

        // Contoh pemanggilan method calculate dengan signature berbeda
        System.out.println("Calculate(5, 3): " + calculate(5, 3));
        System.out.println("Calculate(5.5, 3.2): " + calculate(5.5, 3.2));
        System.out.println("Calculate(5, 3, 2): " + calculate(5, 3, 2));
        System.out.println("Calculate(\"Hello\", \" World\"): " + calculate("Hello", " World"));

        // ===== METHOD OVERLOADING =====
        System.out.println("\n=== METHOD OVERLOADING ===");

        // Latihan 2: Implementasi dan penggunaan method overloading
        // - Panggil semua variasi method calculate yang di-overload
        System.out.println("Overloaded calculate methods:");
        System.out.println("  Int version: " + calculate(10, 20));
        System.out.println("  Double version: " + calculate(10.5, 20.3));
        System.out.println("  Three ints: " + calculate(5, 10, 15));
        System.out.println("  String concat: " + calculate("Java", " Programming"));

        // - Panggil semua variasi method print yang di-overload
        System.out.println("\nOverloaded print methods:");
        print(42);
        print(3.14159);
        print("Hello, Java!");
        print(new int[]{1, 2, 3, 4, 5});

        // - Demonstrasikan bagaimana compiler memilih method yang tepat
        System.out.println("\nCompiler memilih method berdasarkan parameter type dan jumlah parameter");

        // ===== STATIC VS INSTANCE METHODS =====
        System.out.println("\n=== STATIC VS INSTANCE METHODS ===");

        // Latihan 3: Perbedaan static dan instance methods
        // - Panggil static method tanpa membuat object
        System.out.println("Counter awal: " + getCounter());
        incrementCounter();
        incrementCounter();
        System.out.println("Counter setelah increment: " + getCounter());

        // - Buat instance object dan panggil instance method
        MethodsAdvancedPractice obj1 = new MethodsAdvancedPractice("Object 1");
        MethodsAdvancedPractice obj2 = new MethodsAdvancedPractice("Object 2");

        System.out.println("\nInstance methods:");
        obj1.displayInfo();
        obj2.displayInfo();

        // - Demonstrasikan akses ke static vs instance variables
        System.out.println("\nStatic counter (shared): " + getCounter());
        System.out.println("Instance name obj1: " + obj1.getInstanceName());
        System.out.println("Instance name obj2: " + obj2.getInstanceName());

        obj1.setInstanceName("Modified Object 1");
        System.out.println("After modification, obj1: " + obj1.getInstanceName());
        System.out.println("obj2 tidak terpengaruh: " + obj2.getInstanceName());

        // ===== PASS BY VALUE - PRIMITIVES =====
        System.out.println("\n=== PASS BY VALUE - PRIMITIVES ===");

        // Latihan 4: Demonstrasi pass by value untuk primitive types
        int originalNumber = 10;
        System.out.println("Original number sebelum method call: " + originalNumber);

        // - Panggil method modifyPrimitive dengan originalNumber
        modifyPrimitive(originalNumber);

        // - Print originalNumber sebelum dan sesudah method call
        System.out.println("Original number setelah method call: " + originalNumber);

        // - Jelaskan mengapa nilai tidak berubah
        System.out.println("Nilai tidak berubah karena Java pass by value untuk primitives.");
        System.out.println("Method menerima COPY dari nilai, bukan reference ke variabel asli.");

        // ===== PASS BY VALUE OF REFERENCE - OBJECTS =====
        System.out.println("\n=== PASS BY VALUE OF REFERENCE - OBJECTS ===");

        // Latihan 5: Demonstrasi pass by value of reference untuk objects
        int[] originalArray = {1, 2, 3, 4, 5};

        // - Print array sebelum modification
        System.out.println("Array sebelum modification: " + Arrays.toString(originalArray));

        // - Panggil method modifyArray dengan originalArray
        modifyArray(originalArray);

        // - Print array setelah modification
        System.out.println("Array setelah modification: " + Arrays.toString(originalArray));

        // - Jelaskan mengapa isi array berubah tetapi reference tidak
        System.out.println("Isi array berubah karena method menerima copy dari REFERENCE.");
        System.out.println("Reference yang di-copy tetap menunjuk ke object yang sama di memory.");

        // Latihan 6: Reference reassignment dalam method
        int[] anotherArray = {10, 20, 30};

        // - Print array sebelum reassignment
        System.out.println("\nArray sebelum reassignment: " + Arrays.toString(anotherArray));

        // - Panggil method reassignArray dengan anotherArray
        reassignArray(anotherArray);

        // - Print array setelah method call
        System.out.println("Array setelah method call: " + Arrays.toString(anotherArray));

        // - Jelaskan mengapa reference asli tidak berubah
        System.out.println("Reference asli tidak berubah karena reassignment hanya mengubah");
        System.out.println("copy dari reference di dalam method, bukan reference asli.");

        // ===== ARRAY SEBAGAI PARAMETER DAN RETURN VALUE =====
        System.out.println("\n=== ARRAY SEBAGAI PARAMETER DAN RETURN VALUE ===");

        // Latihan 7: Method yang menerima dan mengembalikan array
        int[] numbers = {64, 34, 25, 12, 22, 11, 90};

        // - Panggil method yang mengembalikan copy array yang diurutkan
        System.out.println("Original array: " + Arrays.toString(numbers));
        int[] sortedCopy = sortArrayCopy(numbers);
        System.out.println("Sorted copy: " + Arrays.toString(sortedCopy));
        System.out.println("Original tetap: " + Arrays.toString(numbers));

        // - Panggil method yang mengembalikan statistik array (min, max, avg)
        double[] stats = getArrayStats(numbers);
        System.out.println("\nArray statistics:");
        System.out.println("  Min: " + stats[0]);
        System.out.println("  Max: " + stats[1]);
        System.out.println("  Average: " + stats[2]);

        // - Panggil method yang merge dua array
        int[] array1 = {1, 3, 5, 7};
        int[] array2 = {2, 4, 6, 8};
        int[] merged = mergeArrays(array1, array2);
        System.out.println("\nMerged arrays: " + Arrays.toString(merged));

        // ===== VARIABLE ARGUMENTS (VARARGS) =====
        System.out.println("\n=== VARIABLE ARGUMENTS (VARARGS) ===");

        // Latihan 8: Implementasi dan penggunaan varargs
        // - Panggil method sum dengan jumlah parameter berbeda-beda
        System.out.println("Sum(): " + sum());
        System.out.println("Sum(5): " + sum(5));
        System.out.println("Sum(5, 10): " + sum(5, 10));
        System.out.println("Sum(5, 10, 15, 20): " + sum(5, 10, 15, 20));
        System.out.println("Sum(1, 2, 3, 4, 5, 6, 7, 8, 9, 10): " + sum(1, 2, 3, 4, 5, 6, 7, 8, 9, 10));

        // - Panggil method printInfo dengan berbagai kombinasi parameter
        System.out.println();
        printInfo("Test Scores", 85, 90, 78, 92, 88);
        printInfo("Empty List");
        printInfo("Single Value", 100);

        // ===== METHOD CHAINING =====
        System.out.println("\n=== METHOD CHAINING ===");

        // Latihan 9: Implementasi method chaining
        // - Gunakan Calculator dengan method chaining untuk operasi berurutan
        Calculator calc = new Calculator(10);
        double result = calc.add(5).multiply(2).subtract(10).getResult();
        System.out.println("Calculator chaining result: " + result);
        System.out.println("Operasi: (10 + 5) * 2 - 10 = " + result);

        Calculator calc2 = new Calculator(100);
        double result2 = calc2.subtract(50).multiply(3).add(25).getResult();
        System.out.println("\nCalculator chaining 2: " + result2);
        System.out.println("Operasi: (100 - 50) * 3 + 25 = " + result2);

        // ===== RECURSIVE METHODS =====
        System.out.println("\n=== RECURSIVE METHODS ===");

        // Latihan 10: Implementasi dan penggunaan recursive methods
        // - Hitung faktorial menggunakan recursion
        System.out.println("Factorial recursion:");
        for (int i = 0; i <= 10; i++) {
            System.out.println("  " + i + "! = " + factorial(i));
        }

        // - Hitung fibonacci menggunakan recursion
        System.out.println("\nFibonacci recursion:");
        for (int i = 0; i <= 10; i++) {
            System.out.println("  fib(" + i + ") = " + fibonacci(i));
        }

        // - Implementasikan binary search recursive
        int[] sortedArray = {2, 5, 8, 12, 16, 23, 38, 45, 56, 67, 78};
        System.out.println("\nBinary Search recursive:");
        System.out.println("Array: " + Arrays.toString(sortedArray));
        System.out.println("Search 23: index = " + binarySearchRecursive(sortedArray, 23, 0, sortedArray.length - 1));
        System.out.println("Search 56: index = " + binarySearchRecursive(sortedArray, 56, 0, sortedArray.length - 1));
        System.out.println("Search 100: index = " + binarySearchRecursive(sortedArray, 100, 0, sortedArray.length - 1));

        // ===== UTILITY STATIC METHODS =====
        System.out.println("\n=== UTILITY STATIC METHODS ===");

        // Latihan 11: Membuat utility class dengan static methods
        // - Gunakan MathUtils untuk berbagai operasi matematika
        System.out.println("MathUtils:");
        System.out.println("  2^10 = " + MathUtils.power(2, 10));
        System.out.println("  Is 17 prime? " + MathUtils.isPrime(17));
        System.out.println("  Is 20 prime? " + MathUtils.isPrime(20));
        System.out.println("  GCD(48, 18) = " + MathUtils.gcd(48, 18));

        // - Gunakan StringUtils untuk manipulasi string
        System.out.println("\nStringUtils:");
        System.out.println("  Reverse 'Hello': " + StringUtils.reverse("Hello"));
        System.out.println("  Is 'radar' palindrome? " + StringUtils.isPalindrome("radar"));
        System.out.println("  Is 'hello' palindrome? " + StringUtils.isPalindrome("hello"));
        System.out.println("  Word count in 'Java is awesome': " + StringUtils.countWords("Java is awesome"));

        // - Gunakan ArrayUtils untuk operasi array
        System.out.println("\nArrayUtils:");
        int[][] matrix = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        System.out.println("  Matrix:");
        ArrayUtils.printMatrix(matrix);

        int[] arrayWithDupes = {1, 2, 3, 2, 4, 5, 3, 6, 1};
        int[] duplicates = ArrayUtils.findDuplicates(arrayWithDupes);
        System.out.println("  Duplicates in " + Arrays.toString(arrayWithDupes) + ": " + Arrays.toString(duplicates));

        int[] arr1 = {1, 2, 3, 4, 5};
        int[] arr2 = {1, 2, 3, 4, 5};
        int[] arr3 = {1, 2, 3, 4, 6};
        System.out.println("  Are arr1 and arr2 equal? " + ArrayUtils.areEqual(arr1, arr2));
        System.out.println("  Are arr1 and arr3 equal? " + ArrayUtils.areEqual(arr1, arr3));

        // ===== SKENARIO APLIKASI NYATA =====
        System.out.println("\n=== SKENARIO APLIKASI NYATA ===");

        // Latihan 12: Sistem kalkulator dengan method overloading
        System.out.println("Real-world Calculator Scenario:");
        System.out.println("  Calculate total: int + int = " + calculate(100, 50));
        System.out.println("  Calculate price: double + double = " + calculate(19.99, 5.50));
        System.out.println("  Calculate sum: int + int + int = " + calculate(10, 20, 30));
        System.out.println("  Generate message: string + string = " + calculate("Total: ", "$25.49"));

        // Latihan 13: Sistem processing data dengan static utilities
        System.out.println("\nData Processing with Static Utilities:");
        int[] dataset = {45, 23, 67, 12, 89, 34, 56};
        System.out.println("  Dataset: " + Arrays.toString(dataset));
        double[] dataStats = getArrayStats(dataset);
        System.out.println("  Min: " + dataStats[0] + ", Max: " + dataStats[1] + ", Avg: " + dataStats[2]);

        int[] sortedData = sortArrayCopy(dataset);
        System.out.println("  Sorted: " + Arrays.toString(sortedData));
        System.out.println("  Original unchanged: " + Arrays.toString(dataset));
    }

    // ===== METHOD OVERLOADING EXAMPLES =====

    // Implementasi method calculate yang di-overload
    public static int calculate(int a, int b) {
        // Penjumlahan dua integer
        return a + b;
    }

    public static double calculate(double a, double b) {
        // Penjumlahan dua double
        return a + b;
    }

    public static int calculate(int a, int b, int c) {
        // Penjumlahan tiga integer
        return a + b + c;
    }

    public static String calculate(String a, String b) {
        // Concatenation dua string
        return a + b;
    }

    // Implementasi method print yang di-overload
    public static void print(int value) {
        // Print integer dengan format khusus
        System.out.println("  [INT] Value: " + value);
    }

    public static void print(double value) {
        // Print double dengan format khusus
        System.out.println("  [DOUBLE] Value: " + String.format("%.4f", value));
    }

    public static void print(String value) {
        // Print string dengan format khusus
        System.out.println("  [STRING] Value: \"" + value + "\"");
    }

    public static void print(int[] array) {
        // Print array dengan format khusus
        System.out.println("  [ARRAY] Values: " + Arrays.toString(array));
    }

    // ===== STATIC VS INSTANCE METHODS =====

    public static int getCounter() {
        // Return nilai counter static
        return counter;
    }

    public static void incrementCounter() {
        // Increment counter static
        counter++;
    }

    public String getInstanceName() {
        // Return instance name
        return instanceName;
    }

    public void setInstanceName(String name) {
        // Set instance name
        this.instanceName = name;
    }

    public void displayInfo() {
        // Display instance dan static information
        System.out.println("  Instance: " + instanceName + ", Static Counter: " + counter);
    }

    // ===== PASS BY VALUE DEMONSTRATIONS =====

    public static void modifyPrimitive(int number) {
        // Modify parameter dan print perubahan
        System.out.println("  Inside method, before: " + number);
        number = number * 2;
        System.out.println("  Inside method, after: " + number);
    }

    public static void modifyArray(int[] array) {
        // Modify isi array
        for (int i = 0; i < array.length; i++) {
            array[i] = array[i] * 2;
        }
    }

    public static void reassignArray(int[] array) {
        // Reassign reference array
        System.out.println("  Inside method, before reassignment: " + Arrays.toString(array));
        array = new int[]{100, 200, 300};
        System.out.println("  Inside method, after reassignment: " + Arrays.toString(array));
    }

    // ===== ARRAY METHODS =====

    public static int[] sortArrayCopy(int[] original) {
        // Return sorted copy tanpa mengubah original
        int[] copy = Arrays.copyOf(original, original.length);
        Arrays.sort(copy);
        return copy;
    }

    public static double[] getArrayStats(int[] array) {
        // Return array [min, max, average]
        if (array == null || array.length == 0) {
            return new double[]{0, 0, 0};
        }

        int min = array[0];
        int max = array[0];
        int sum = 0;

        for (int num : array) {
            if (num < min) min = num;
            if (num > max) max = num;
            sum += num;
        }

        double average = (double) sum / array.length;
        return new double[]{min, max, average};
    }

    public static int[] mergeArrays(int[] array1, int[] array2) {
        // Merge dua array dan return hasil
        int[] merged = new int[array1.length + array2.length];

        for (int i = 0; i < array1.length; i++) {
            merged[i] = array1[i];
        }

        for (int i = 0; i < array2.length; i++) {
            merged[array1.length + i] = array2[i];
        }

        return merged;
    }

    // ===== VARIABLE ARGUMENTS (VARARGS) =====

    public static int sum(int... numbers) {
        // Hitung sum dari varargs
        int total = 0;
        for (int num : numbers) {
            total += num;
        }
        return total;
    }

    public static void printInfo(String title, int... values) {
        // Print title dan semua values
        System.out.print("  " + title + ": ");
        if (values.length == 0) {
            System.out.println("(no values)");
        } else {
            System.out.print("[");
            for (int i = 0; i < values.length; i++) {
                System.out.print(values[i]);
                if (i < values.length - 1) {
                    System.out.print(", ");
                }
            }
            System.out.println("]");
        }
    }

    // ===== RECURSIVE METHODS =====

    public static long factorial(int n) {
        // Implementasi factorial recursive
        if (n <= 1) {
            return 1;
        }
        return n * factorial(n - 1);
    }

    public static int fibonacci(int n) {
        // Implementasi fibonacci recursive
        if (n <= 1) {
            return n;
        }
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static int binarySearchRecursive(int[] array, int target, int left, int right) {
        // Implementasi binary search recursive
        if (left > right) {
            return -1; // Not found
        }

        int mid = left + (right - left) / 2;

        if (array[mid] == target) {
            return mid;
        } else if (array[mid] > target) {
            return binarySearchRecursive(array, target, left, mid - 1);
        } else {
            return binarySearchRecursive(array, target, mid + 1, right);
        }
    }

    // ===== UTILITY CLASSES (INNER STATIC CLASSES) =====

    public static class MathUtils {
        public static double power(double base, int exponent) {
            // Implementasi power function
            if (exponent == 0) return 1;
            if (exponent < 0) {
                return 1.0 / power(base, -exponent);
            }
            double result = 1;
            for (int i = 0; i < exponent; i++) {
                result *= base;
            }
            return result;
        }

        public static boolean isPrime(int number) {
            // Check apakah number adalah prime
            if (number <= 1) return false;
            if (number == 2) return true;
            if (number % 2 == 0) return false;

            for (int i = 3; i * i <= number; i += 2) {
                if (number % i == 0) {
                    return false;
                }
            }
            return true;
        }

        public static int gcd(int a, int b) {
            // Greatest Common Divisor (Euclidean algorithm)
            if (b == 0) {
                return a;
            }
            return gcd(b, a % b);
        }
    }

    public static class StringUtils {
        public static String reverse(String str) {
            // Reverse string
            if (str == null) return null;
            StringBuilder reversed = new StringBuilder(str);
            return reversed.reverse().toString();
        }

        public static boolean isPalindrome(String str) {
            // Check palindrome
            if (str == null) return false;
            String cleaned = str.toLowerCase().replaceAll("[^a-z0-9]", "");
            String reversed = reverse(cleaned);
            return cleaned.equals(reversed);
        }

        public static int countWords(String str) {
            // Count words in string
            if (str == null || str.trim().isEmpty()) {
                return 0;
            }
            String[] words = str.trim().split("\\s+");
            return words.length;
        }
    }

    public static class ArrayUtils {
        public static void printMatrix(int[][] matrix) {
            // Print 2D array dengan format rapi
            for (int i = 0; i < matrix.length; i++) {
                System.out.print("    ");
                for (int j = 0; j < matrix[i].length; j++) {
                    System.out.print(matrix[i][j] + " ");
                }
                System.out.println();
            }
        }

        public static int[] findDuplicates(int[] array) {
            // Find duplicate elements
            if (array == null || array.length == 0) {
                return new int[0];
            }

            int[] temp = new int[array.length];
            int count = 0;

            for (int i = 0; i < array.length; i++) {
                boolean isDuplicate = false;
                boolean alreadyAdded = false;

                // Check if it's a duplicate
                for (int j = 0; j < array.length; j++) {
                    if (i != j && array[i] == array[j]) {
                        isDuplicate = true;
                        break;
                    }
                }

                // Check if already added to result
                if (isDuplicate) {
                    for (int k = 0; k < count; k++) {
                        if (temp[k] == array[i]) {
                            alreadyAdded = true;
                            break;
                        }
                    }
                }

                if (isDuplicate && !alreadyAdded) {
                    temp[count++] = array[i];
                }
            }

            return Arrays.copyOf(temp, count);
        }

        public static boolean areEqual(int[] array1, int[] array2) {
            // Compare dua array
            if (array1 == null || array2 == null) {
                return array1 == array2;
            }
            if (array1.length != array2.length) {
                return false;
            }
            for (int i = 0; i < array1.length; i++) {
                if (array1[i] != array2[i]) {
                    return false;
                }
            }
            return true;
        }
    }

    // ===== METHOD CHAINING EXAMPLE =====

    public static class Calculator {
        private double value;

        public Calculator(double initial) {
            this.value = initial;
        }

        public Calculator add(double n) {
            // Add dan return this untuk chaining
            this.value += n;
            return this;
        }

        public Calculator multiply(double n) {
            // Multiply dan return this untuk chaining
            this.value *= n;
            return this;
        }

        public Calculator subtract(double n) {
            // Subtract dan return this untuk chaining
            this.value -= n;
            return this;
        }

        public double getResult() {
            return value;
        }
    }
}