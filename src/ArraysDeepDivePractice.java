import java.util.Arrays;
import java.util.Random;

public class ArraysDeepDivePractice {
    public static void main(String[] args) {
        // ===== ARRAY MULTIDIMENSI DASAR =====
        System.out.println("=== ARRAY MULTIDIMENSI DASAR ===");

        int[][] matrix = {
                {1, 2, 3, 4},
                {5, 6, 7, 8},
                {9, 10, 11, 12}
        };
        displayMatrix(matrix);

        String[][] papan = {
                {".", ".", "."},
                {".", ".", "."},
                {".", ".", "."}
        };
        papan[0][0] = "X";
        papan[1][1] = "X";
        papan[2][2] = "X";
        papan[0][2] = "O";
        papan[1][0] = "O";
        papan[2][1] = "O";

        for (String[] row : papan) {
            for (String cell : row) {
                System.out.print(cell + " ");
            }
            System.out.println();
        }

        // ===== ARRAY JAGGED =====
        System.out.println("\n=== ARRAY JAGGED (IRREGULAR) ===");
        int[][] jagged = new int[4][];
        jagged[0] = new int[2];
        jagged[1] = new int[4];
        jagged[2] = new int[3];
        jagged[3] = new int[5];

        int angka = 1;
        for (int i = 0; i < jagged.length; i++) {
            for (int j = 0; j < jagged[i].length; j++) {
                jagged[i][j] = angka++;
            }
        }

        for (int i = 0; i < jagged.length; i++) {
            System.out.print("Baris " + i + " (panjang " + jagged[i].length + "): ");
            for (int val : jagged[i]) {
                System.out.print(val + " ");
            }
            System.out.println();
        }

        // ===== OPERASI LANJUTAN =====
        System.out.println("\n=== OPERASI LANJUTAN PADA ARRAY ===");
        int[][] m1 = {{1, 2, 3}, {4, 5, 6}};
        int[][] m2 = {{6, 5, 4}, {3, 2, 1}};

        int[][] hasilTambah = addMatrices(m1, m2);
        int[][] hasilKali = multiplyByScalar(m1, 2);

        System.out.println("Penjumlahan:");
        displayMatrix(hasilTambah);

        System.out.println("Kali 2:");
        displayMatrix(hasilKali);

        // ===== PARAMETER & RETURN VALUE =====
        System.out.println("\n=== ARRAY SEBAGAI PARAMETER DAN RETURN VALUE ===");
        int[] numbers = {64, 34, 25, 12, 22, 11, 90};
        System.out.println("Awal: " + Arrays.toString(numbers));

        int[] sorted = sortArray(numbers.clone());
        System.out.println("Sorted: " + Arrays.toString(sorted));

        int[] reversed = reverseArray(sorted);
        System.out.println("Reversed: " + Arrays.toString(reversed));

        int[] minmax = findMinMax(numbers);
        System.out.println("Min: " + minmax[0] + ", Max: " + minmax[1]);

        // ===== UTILITY METHODS =====
        System.out.println("\n=== UTILITY METHODS JAVA.UTIL.ARRAYS ===");
        int[] data = {5, 2, 8, 1, 9, 3};
        System.out.println("Awal: " + Arrays.toString(data));

        Arrays.sort(data);
        System.out.println("Sorted: " + Arrays.toString(data));

        int idx = Arrays.binarySearch(data, 8);
        System.out.println("Cari 8, index: " + idx);

        Arrays.fill(data, 7);
        System.out.println("Fill dengan 7: " + Arrays.toString(data));

        int[] copy = Arrays.copyOf(data, 10);
        System.out.println("Copy panjang 10: " + Arrays.toString(copy));

        // ===== ARRAY 3D =====
        System.out.println("\n=== ARRAY 3D DAN KOMPLEKS ===");
        int[][][] arr3D = new int[2][3][4];
        int val = 1;
        for (int i = 0; i < arr3D.length; i++) {
            for (int j = 0; j < arr3D[i].length; j++) {
                for (int k = 0; k < arr3D[i][j].length; k++) {
                    arr3D[i][j][k] = val++;
                }
            }
        }
        for (int i = 0; i < arr3D.length; i++) {
            System.out.println("Matriks " + (i + 1) + ":");
            for (int j = 0; j < arr3D[i].length; j++) {
                for (int k = 0; k < arr3D[i][j].length; k++) {
                    System.out.print(arr3D[i][j][k] + " ");
                }
                System.out.println();
            }
            System.out.println();
        }

        // ===== SKENARIO APLIKASI NYATA =====
        System.out.println("\n=== SKENARIO APLIKASI NYATA ===");
        String[] namaMahasiswa = {"Alice", "Bob", "Charlie", "Diana", "Eva"};
        String[] mataKuliah = {"Math", "Physics", "Chemistry", "Biology"};
        int[][] nilai = new int[namaMahasiswa.length][mataKuliah.length];

        fillRandomGrades(nilai, 60, 100);

        System.out.println("Tabel Nilai:");
        System.out.print("Nama\t");
        for (String mk : mataKuliah) {
            System.out.print(mk + "\t");
        }
        System.out.println("Rata2");

        double tertinggi = 0;
        String topStudent = "";

        for (int i = 0; i < nilai.length; i++) {
            System.out.print(namaMahasiswa[i] + "\t");
            double total = 0;
            for (int j = 0; j < nilai[i].length; j++) {
                System.out.print(nilai[i][j] + "\t");
                total += nilai[i][j];
            }
            double rata = total / nilai[i].length;
            System.out.println(rata);
            if (rata > tertinggi) {
                tertinggi = rata;
                topStudent = namaMahasiswa[i];
            }
        }

        System.out.println("Mahasiswa terbaik: " + topStudent + " (" + tertinggi + ")");
    }

    public static int[][] addMatrices(int[][] m1, int[][] m2) {
        int[][] hasil = new int[m1.length][m1[0].length];
        for (int i = 0; i < m1.length; i++) {
            for (int j = 0; j < m1[i].length; j++) {
                hasil[i][j] = m1[i][j] + m2[i][j];
            }
        }
        return hasil;
    }

    public static int[][] multiplyByScalar(int[][] m, int scalar) {
        int[][] hasil = new int[m.length][m[0].length];
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                hasil[i][j] = m[i][j] * scalar;
            }
        }
        return hasil;
    }

    public static int[] sortArray(int[] arr) {
        Arrays.sort(arr);
        return arr;
    }

    public static int[] reverseArray(int[] arr) {
        int[] hasil = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            hasil[i] = arr[arr.length - 1 - i];
        }
        return hasil;
    }

    public static int[] findMinMax(int[] arr) {
        int min = arr[0], max = arr[0];
        for (int val : arr) {
            if (val < min) min = val;
            if (val > max) max = val;
        }
        return new int[]{min, max};
    }

    public static void displayMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            for (int val : row) {
                System.out.print(val + " ");
            }
            System.out.println();
        }
    }

    public static void fillRandomGrades(int[][] grades, int min, int max) {
        Random rand = new Random();
        for (int i = 0; i < grades.length; i++) {
            for (int j = 0; j < grades[i].length; j++) {
                grades[i][j] = rand.nextInt(max - min + 1) + min;
            }
        }
    }
}
