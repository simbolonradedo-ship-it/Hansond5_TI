import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

public class CollectionsPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Collections
         *
         * Instruksi: Lengkapi semua latihan di bawah ini untuk menguasai
         * ArrayList, generics, operasi CRUD, dan iterasi collections.
         */

        // ===== PERBEDAAN ARRAY VS ARRAYLIST =====
        System.out.println("=== PERBEDAAN ARRAY VS ARRAYLIST ===");

        int[] angkaArray = new int[3];
        ArrayList<Integer> angkaList = new ArrayList<>();

        angkaArray[0] = 10;
        angkaArray[1] = 20;
        angkaArray[2] = 30;

        angkaList.add(10);
        angkaList.add(20);
        angkaList.add(30);
        angkaList.add(40);
        angkaList.add(50);

        System.out.print("Isi Array: ");
        for (int i = 0; i < angkaArray.length; i++) {
            System.out.print(angkaArray[i] + " ");
        }
        System.out.println();
        System.out.println("Isi ArrayList: " + angkaList);
        System.out.println("Ukuran Array: " + angkaArray.length);
        System.out.println("Ukuran ArrayList: " + angkaList.size());

        // ===== GENERICS DASAR =====
        System.out.println("\n=== GENERICS DASAR ===");

        ArrayList listTanpaGenerics = new ArrayList();
        listTanpaGenerics.add("Teks");
        listTanpaGenerics.add(123);
        listTanpaGenerics.add(45.6);
        listTanpaGenerics.add(true);
        System.out.println("Isi list tanpa generics: " + listTanpaGenerics);

        ArrayList<String> listString = new ArrayList<>();
        listString.add("Satu");
        listString.add("Dua");
        listString.add("Tiga");
        System.out.println("Isi ArrayList<String>: " + listString);

        ArrayList<Double> listDouble = new ArrayList<>();
        listDouble.add(3.14);
        listDouble.add(2.71);
        listDouble.add(1.618);
        System.out.println("Isi ArrayList<Double>: " + listDouble);

        // ===== OPERASI CRUD PADA ARRAYLIST =====
        System.out.println("\n=== OPERASI CRUD PADA ARRAYLIST ===");

        ArrayList<String> daftarMahasiswa = new ArrayList<>();

        // CREATE
        daftarMahasiswa.add("Harol");
        daftarMahasiswa.add("Jonathan");
        daftarMahasiswa.add("Gosvel");
        daftarMahasiswa.add("Mutia");
        daftarMahasiswa.add("Almagest");
        daftarMahasiswa.add(2, "Gilbert");
        System.out.println("Daftar Mahasiswa setelah CREATE: " + daftarMahasiswa);

        // READ
        System.out.println("Mahasiswa pertama: " + daftarMahasiswa.get(0));
        System.out.println("Mahasiswa terakhir: " + daftarMahasiswa.get(daftarMahasiswa.size() - 1));
        System.out.println("Apakah ada 'Mutia'? " + daftarMahasiswa.contains("Mutia"));
        System.out.println("Index 'Gosvel': " + daftarMahasiswa.indexOf("Gosvel"));
        System.out.println("Jumlah mahasiswa: " + daftarMahasiswa.size());

        // UPDATE
        daftarMahasiswa.set(1, "Jonathan Tampubolon");
        daftarMahasiswa.set(3, "Mutia Situmorang");
        System.out.println("Daftar Mahasiswa setelah UPDATE: " + daftarMahasiswa);

        // DELETE
        daftarMahasiswa.remove(3);
        daftarMahasiswa.remove("Almagest");
        System.out.println("Setelah remove: " + daftarMahasiswa);
        daftarMahasiswa.clear();
        System.out.println("Setelah clear(): " + daftarMahasiswa);
        System.out.println("Apakah daftar kosong? " + daftarMahasiswa.isEmpty());

        // ===== ITERASI ARRAYLIST =====
        System.out.println("\n=== ITERASI ARRAYLIST ===");

        ArrayList<Integer> angka = new ArrayList<>();
        angka.add(10);
        angka.add(20);
        angka.add(30);
        angka.add(40);
        angka.add(50);

        System.out.println("Iterasi dengan for loop biasa:");
        for (int i = 0; i < angka.size(); i++) {
            System.out.println("Elemen ke-" + i + ": " + angka.get(i));
        }

        System.out.println("\nIterasi dengan enhanced for loop:");
        for (int nilai : angka) {
            System.out.println("Nilai: " + nilai);
        }

        System.out.println("\nIterasi dengan while loop:");
        int index = 0;
        while (index < angka.size()) {
            System.out.println("Index " + index + ": " + angka.get(index));
            index++;
        }

        System.out.println("\nIterasi dengan Iterator:");
        Iterator<Integer> iterator = angka.iterator();
        while (iterator.hasNext()) {
            System.out.println("Nilai: " + iterator.next());
        }

        // ===== ARRAYLIST DENGAN TIPE DATA KOMPLEKS =====
        System.out.println("\n=== ARRAYLIST DENGAN TIPE DATA KOMPLEKS ===");
        ArrayList<String[]> dataMahasiswa = new ArrayList<>();
        dataMahasiswa.add(new String[]{"Harol", "12345", "Informatika"});
        dataMahasiswa.add(new String[]{"Jonathan", "12346", "Sistem Informasi"});
        dataMahasiswa.add(new String[]{"Mutia", "12347", "Teknik Komputer"});

        System.out.println("Nama\t\tNIM\t\tJurusan");
        for (String[] mhs : dataMahasiswa) {
            System.out.println(mhs[0] + "\t\t" + mhs[1] + "\t" + mhs[2]);
        }

        // ===== UTILITY METHODS COLLECTIONS =====
        System.out.println("\n=== UTILITY METHODS COLLECTIONS ===");

        ArrayList<Integer> number = new ArrayList<>();
        Collections.addAll(number, 64, 34, 25, 12, 22, 11, 90);
        System.out.println("Sebelum sort: " + number);

        Collections.sort(number);
        System.out.println("Setelah sort: " + number);

        Collections.reverse(number);
        System.out.println("Setelah reverse: " + number);

        Collections.shuffle(number);
        System.out.println("Setelah shuffle: " + number);

        System.out.println("Nilai max: " + Collections.max(number));
        System.out.println("Nilai min: " + Collections.min(number));

        number.add(22);
        System.out.println("Frekuensi angka 22: " + Collections.frequency(number, 22));

        // ===== SEARCHING DAN SORTING =====
        System.out.println("\n=== SEARCHING DAN SORTING ===");
        ArrayList<String> buah = new ArrayList<>();
        Collections.addAll(buah, "Apel", "Jeruk", "Mangga", "Pisang", "Anggur");
        Collections.sort(buah);
        System.out.println("Setelah sort alfabetis: " + buah);

        int posisi = Collections.binarySearch(buah, "Mangga");
        System.out.println("Binary Search 'Mangga' di index: " + posisi);

        int hasilLinear = linearSearch(buah, "Pisang");
        System.out.println("Linear Search 'Pisang' di index: " + hasilLinear);

        // ===== ARRAYLIST 2D =====
        System.out.println("\n=== ARRAYLIST 2D ===");

        ArrayList<ArrayList<Integer>> matrix2D = new ArrayList<>();
        matrix2D.add(new ArrayList<>());
        matrix2D.add(new ArrayList<>());
        matrix2D.add(new ArrayList<>());

        matrix2D.get(0).addAll(java.util.List.of(1, 2, 3));
        matrix2D.get(1).addAll(java.util.List.of(4, 5));
        matrix2D.get(2).addAll(java.util.List.of(6, 7, 8, 9));

        printMatrix2D(matrix2D);

        // ===== SKENARIO APLIKASI NYATA =====
        System.out.println("\n=== SKENARIO APLIKASI NYATA ===");

        ArrayList<String[]> daftarBuku = new ArrayList<>();
        daftarBuku.add(new String[]{"Laskar Pelangi", "Andrea Hirata", "2005", "tersedia"});
        daftarBuku.add(new String[]{"Bumi Manusia", "Pramoedya A. Toer", "1980", "tersedia"});
        daftarBuku.add(new String[]{"Negeri 5 Menara", "A. Fuadi", "2009", "tersedia"});
        daftarBuku.add(new String[]{"Dilan 1990", "Pidi Baiq", "2014", "tersedia"});
        daftarBuku.add(new String[]{"Sang Pemimpi", "Andrea Hirata", "2006", "tersedia"});

        System.out.println("Daftar Buku Awal:");
        for (String[] buku : daftarBuku) {
            System.out.println(buku[0] + " - " + buku[3]);
        }

        pinjamBuku(daftarBuku, "Bumi Manusia");
        kembalikanBuku(daftarBuku, "Bumi Manusia");
        String[] hasilCari = cariBuku(daftarBuku, "Dilan 1990");
        if (hasilCari != null) {
            System.out.println("Buku ditemukan: " + hasilCari[0] + " oleh " + hasilCari[1]);
        }

        System.out.println("Buku yang tersedia:");
        for (String[] buku : daftarBuku) {
            if (buku[3].equalsIgnoreCase("tersedia")) {
                System.out.println("- " + buku[0]);
            }
        }

        // ===== PERFORMANCE COMPARISON =====
        System.out.println("\n=== PERFORMANCE COMPARISON ===");

        int n = 1000000;
        int[] array = new int[n];
        ArrayList<Integer> arrayList = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            array[i] = i;
            arrayList.add(i);
        }

        long start, end;

        start = System.nanoTime();
        int val1 = array[n / 2];
        end = System.nanoTime();
        System.out.println("Akses elemen tengah (Array): " + (end - start) + " ns");

        start = System.nanoTime();
        int val2 = arrayList.get(n / 2);
        end = System.nanoTime();
        System.out.println("Akses elemen tengah (ArrayList): " + (end - start) + " ns");

        start = System.nanoTime();
        arrayList.add(9999999);
        end = System.nanoTime();
        System.out.println("Tambah elemen di akhir (ArrayList): " + (end - start) + " ns");

        start = System.nanoTime();
        boolean found = false;
        for (int x : array) {
            if (x == n - 10) {
                found = true;
                break;
            }
        }
        end = System.nanoTime();
        System.out.println("Linear search (Array): " + (end - start) + " ns");

        start = System.nanoTime();
        found = arrayList.contains(n - 10);
        end = System.nanoTime();
        System.out.println("Linear search (ArrayList): " + (end - start) + " ns");

        System.out.println("\nKesimpulan: Array lebih cepat untuk akses langsung, tapi ArrayList lebih fleksibel untuk operasi dinamis seperti tambah data.");
    }

    // ===== HELPER METHODS =====
    public static void printArrayList(ArrayList<?> list, String title) {
        System.out.println("\n" + title + ":");
        for (Object item : list) {
            System.out.println("- " + item);
        }
    }

    public static int linearSearch(ArrayList<String> list, String target) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).equalsIgnoreCase(target)) return i;
        }
        return -1;
    }

    public static void printMatrix2D(ArrayList<ArrayList<Integer>> matrix) {
        System.out.println("Matriks 2D:");
        for (ArrayList<Integer> row : matrix) {
            for (Integer val : row) {
                System.out.print(val + "\t");
            }
            System.out.println();
        }
    }

    public static boolean pinjamBuku(ArrayList<String[]> daftarBuku, String judul) {
        for (String[] buku : daftarBuku) {
            if (buku[0].equalsIgnoreCase(judul) && buku[3].equalsIgnoreCase("tersedia")) {
                buku[3] = "dipinjam";
                System.out.println("Buku '" + judul + "' berhasil dipinjam.");
                return true;
            }
        }
        return false;
    }

    public static boolean kembalikanBuku(ArrayList<String[]> daftarBuku, String judul) {
        for (String[] buku : daftarBuku) {
            if (buku[0].equalsIgnoreCase(judul) && buku[3].equalsIgnoreCase("dipinjam")) {
                buku[3] = "tersedia";
                System.out.println("Buku '" + judul + "' berhasil dikembalikan.");
                return true;
            }
        }
        return false;
    }

    public static String[] cariBuku(ArrayList<String[]> daftarBuku, String judul) {
        for (String[] buku : daftarBuku) {
            if (buku[0].equalsIgnoreCase(judul)) {
                return buku;
            }
        }
        return null;
    }

    public static double hitungRataRata(ArrayList<Integer> values) {
        if (values.isEmpty()) return 0.0;
        double total = 0;
        for (int v : values) total += v;
        return total / values.size();
    }
}
