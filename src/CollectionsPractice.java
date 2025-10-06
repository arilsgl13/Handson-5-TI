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

        // Latihan 1: Demonstrasi keterbatasan array vs keunggulan ArrayList
        // - Buat array integer dengan ukuran tetap 3
        int[] arrayTetap = new int[3];
        arrayTetap[0] = 10;
        arrayTetap[1] = 20;
        arrayTetap[2] = 30;
        // arrayTetap[3] = 40; // Akan error: ArrayIndexOutOfBoundsException

        // - Buat ArrayList<Integer> kosong
        ArrayList<Integer> arrayDinamis = new ArrayList<>();

        // - Coba tambahkan 5 elemen ke array (akan error/terbatas)
        // - Tambahkan 5 elemen ke ArrayList (dinamis)
        arrayDinamis.add(10);
        arrayDinamis.add(20);
        arrayDinamis.add(30);
        arrayDinamis.add(40);
        arrayDinamis.add(50);

        // - Print ukuran keduanya dan jelaskan perbedaannya dalam komentar
        System.out.println("Ukuran array tetap: " + arrayTetap.length);
        System.out.println("Ukuran ArrayList dinamis: " + arrayDinamis.size());
        System.out.println("ArrayList: " + arrayDinamis);
        // Perbedaan: Array memiliki ukuran tetap yang ditentukan saat inisialisasi,
        // sedangkan ArrayList dapat berkembang secara dinamis sesuai kebutuhan.

        // ===== GENERICS DASAR =====
        System.out.println("\n=== GENERICS DASAR ===");

        // Latihan 2: Memahami generics dan type safety
        // - Buat ArrayList tanpa generics (raw type) dan tambahkan berbagai tipe data
        ArrayList rawList = new ArrayList();
        rawList.add("String");
        rawList.add(100);
        rawList.add(3.14);
        rawList.add(true);
        System.out.println("Raw ArrayList (tanpa generics): " + rawList);

        // - Buat ArrayList<String> dengan generics dan tambahkan hanya String
        ArrayList<String> stringList = new ArrayList<>();
        stringList.add("Java");
        stringList.add("Python");
        stringList.add("JavaScript");
        // stringList.add(100); // Error: type safety - hanya menerima String
        System.out.println("ArrayList<String>: " + stringList);

        // - Buat ArrayList<Double> untuk menyimpan nilai desimal
        ArrayList<Double> doubleList = new ArrayList<>();
        doubleList.add(3.14);
        doubleList.add(2.71);
        doubleList.add(1.618);
        System.out.println("ArrayList<Double>: " + doubleList);

        // - Demonstrasikan type safety dengan mencoba menambahkan tipe yang salah
        System.out.println("Generics memberikan type safety pada compile time!");

        // ===== OPERASI CRUD PADA ARRAYLIST =====
        System.out.println("\n=== OPERASI CRUD PADA ARRAYLIST ===");

        // Latihan 3: Create - Menambah data
        ArrayList<String> daftarMahasiswa = new ArrayList<>();

        // - Tambahkan 5 nama mahasiswa menggunakan add()
        daftarMahasiswa.add("Budi Santoso");
        daftarMahasiswa.add("Ani Wijaya");
        daftarMahasiswa.add("Citra Dewi");
        daftarMahasiswa.add("Doni Pratama");
        daftarMahasiswa.add("Eka Putri");

        // - Tambahkan mahasiswa di posisi tertentu menggunakan add(index, element)
        daftarMahasiswa.add(2, "Farhan Ahmad");

        // - Print daftar mahasiswa
        System.out.println("Daftar Mahasiswa: " + daftarMahasiswa);

        // Latihan 4: Read - Membaca data
        // - Baca mahasiswa pertama menggunakan get(0)
        System.out.println("Mahasiswa pertama: " + daftarMahasiswa.get(0));

        // - Baca mahasiswa terakhir
        System.out.println("Mahasiswa terakhir: " + daftarMahasiswa.get(daftarMahasiswa.size() - 1));

        // - Cek apakah ada mahasiswa dengan nama tertentu menggunakan contains()
        System.out.println("Apakah ada 'Ani Wijaya'? " + daftarMahasiswa.contains("Ani Wijaya"));

        // - Temukan index mahasiswa tertentu menggunakan indexOf()
        System.out.println("Index 'Citra Dewi': " + daftarMahasiswa.indexOf("Citra Dewi"));

        // - Print ukuran ArrayList menggunakan size()
        System.out.println("Jumlah mahasiswa: " + daftarMahasiswa.size());

        // Latihan 5: Update - Mengubah data
        // - Ubah nama mahasiswa di index tertentu menggunakan set()
        daftarMahasiswa.set(1, "Ani Kusuma");
        System.out.println("Setelah update nama: " + daftarMahasiswa);

        // - Print daftar setelah update
        System.out.println("Daftar terbaru: " + daftarMahasiswa);

        // Latihan 6: Delete - Menghapus data
        // - Hapus mahasiswa berdasarkan index menggunakan remove(index)
        daftarMahasiswa.remove(0);
        System.out.println("Setelah hapus index 0: " + daftarMahasiswa);

        // - Hapus mahasiswa berdasarkan nama menggunakan remove(object)
        daftarMahasiswa.remove("Farhan Ahmad");
        System.out.println("Setelah hapus 'Farhan Ahmad': " + daftarMahasiswa);

        // - Hapus semua mahasiswa menggunakan clear()
        ArrayList<String> tempList = new ArrayList<>(daftarMahasiswa);
        tempList.clear();

        // - Cek apakah ArrayList kosong menggunakan isEmpty()
        System.out.println("Apakah tempList kosong? " + tempList.isEmpty());

        // ===== ITERASI ARRAYLIST =====
        System.out.println("\n=== ITERASI ARRAYLIST ===");

        // Latihan 7: Berbagai cara iterasi
        ArrayList<Integer> angka = new ArrayList<>();
        // Isi dengan angka 10, 20, 30, 40, 50
        angka.add(10);
        angka.add(20);
        angka.add(30);
        angka.add(40);
        angka.add(50);

        // - Iterasi menggunakan traditional for loop
        System.out.print("Traditional for loop: ");
        for (int i = 0; i < angka.size(); i++) {
            System.out.print(angka.get(i) + " ");
        }
        System.out.println();

        // - Iterasi menggunakan enhanced for loop (for-each)
        System.out.print("Enhanced for loop: ");
        for (Integer num : angka) {
            System.out.print(num + " ");
        }
        System.out.println();

        // - Iterasi menggunakan while loop
        System.out.print("While loop: ");
        int index = 0;
        while (index < angka.size()) {
            System.out.print(angka.get(index) + " ");
            index++;
        }
        System.out.println();

        // - Iterasi menggunakan Iterator
        System.out.print("Iterator: ");
        Iterator<Integer> iterator = angka.iterator();
        while (iterator.hasNext()) {
            System.out.print(iterator.next() + " ");
        }
        System.out.println();

        // ===== ARRAYLIST DENGAN TIPE DATA KOMPLEKS =====
        System.out.println("\n=== ARRAYLIST DENGAN TIPE DATA KOMPLEKS ===");

        // Latihan 8: ArrayList of Arrays (simulasi objects)
        // - Buat ArrayList<String[]> untuk menyimpan data mahasiswa (nama, nim, jurusan)
        ArrayList<String[]> dataMahasiswa = new ArrayList<>();

        // - Tambahkan 3 data mahasiswa
        dataMahasiswa.add(new String[]{"Budi Santoso", "2101001", "Teknik Informatika"});
        dataMahasiswa.add(new String[]{"Ani Wijaya", "2101002", "Sistem Informasi"});
        dataMahasiswa.add(new String[]{"Citra Dewi", "2101003", "Teknik Komputer"});

        // - Print semua data dengan format tabel
        System.out.println("Data Mahasiswa:");
        System.out.println("--------------------------------------------------------------");
        System.out.printf("%-20s %-15s %-25s%n", "Nama", "NIM", "Jurusan");
        System.out.println("--------------------------------------------------------------");
        for (String[] mhs : dataMahasiswa) {
            System.out.printf("%-20s %-15s %-25s%n", mhs[0], mhs[1], mhs[2]);
        }
        System.out.println("--------------------------------------------------------------");

        // ===== UTILITY METHODS COLLECTIONS =====
        System.out.println("\n=== UTILITY METHODS COLLECTIONS ===");

        // Latihan 9: Eksplorasi Collections utility
        ArrayList<Integer> numbers = new ArrayList<>();
        // Isi dengan angka: 64, 34, 25, 12, 22, 11, 90
        numbers.add(64);
        numbers.add(34);
        numbers.add(25);
        numbers.add(12);
        numbers.add(22);
        numbers.add(11);
        numbers.add(90);

        System.out.println("Original list: " + numbers);

        // - Gunakan Collections.sort() untuk mengurutkan
        Collections.sort(numbers);
        System.out.println("After sort: " + numbers);

        // - Gunakan Collections.reverse() untuk membalik urutan
        Collections.reverse(numbers);
        System.out.println("After reverse: " + numbers);

        // - Gunakan Collections.shuffle() untuk mengacak
        Collections.shuffle(numbers);
        System.out.println("After shuffle: " + numbers);

        // - Gunakan Collections.max() dan Collections.min()
        System.out.println("Max value: " + Collections.max(numbers));
        System.out.println("Min value: " + Collections.min(numbers));

        // - Gunakan Collections.frequency() untuk menghitung kemunculan elemen
        numbers.add(25);
        numbers.add(25);
        System.out.println("Frequency of 25: " + Collections.frequency(numbers, 25));

        // ===== SEARCHING DAN SORTING =====
        System.out.println("\n=== SEARCHING DAN SORTING ===");

        // Latihan 10: Implementasi search dan sort
        ArrayList<String> buah = new ArrayList<>();
        buah.add("Apel");
        buah.add("Jeruk");
        buah.add("Mangga");
        buah.add("Pisang");
        buah.add("Anggur");

        System.out.println("Daftar buah (unsorted): " + buah);

        // - Sort secara alfabetis
        Collections.sort(buah);
        System.out.println("Daftar buah (sorted): " + buah);

        // - Implementasikan binary search pada list yang sudah diurutkan
        int binaryResult = Collections.binarySearch(buah, "Mangga");
        System.out.println("Binary search 'Mangga': index " + binaryResult);

        // - Implementasikan linear search untuk list yang tidak diurutkan
        ArrayList<String> buahUnsorted = new ArrayList<>();
        buahUnsorted.add("Durian");
        buahUnsorted.add("Semangka");
        buahUnsorted.add("Melon");
        int linearResult = linearSearch(buahUnsorted, "Semangka");
        System.out.println("Linear search 'Semangka': index " + linearResult);

        // ===== ARRAYLIST 2D =====
        System.out.println("\n=== ARRAYLIST 2D ===");

        // Latihan 11: ArrayList of ArrayList (2D dynamic array)
        // - Buat ArrayList<ArrayList<Integer>> untuk merepresentasikan matriks dinamis
        ArrayList<ArrayList<Integer>> matrix2D = new ArrayList<>();

        // - Buat 3 baris dengan panjang yang berbeda-beda
        ArrayList<Integer> row1 = new ArrayList<>();
        row1.add(1);
        row1.add(2);
        row1.add(3);
        row1.add(4);

        ArrayList<Integer> row2 = new ArrayList<>();
        row2.add(5);
        row2.add(6);

        ArrayList<Integer> row3 = new ArrayList<>();
        row3.add(7);
        row3.add(8);
        row3.add(9);

        matrix2D.add(row1);
        matrix2D.add(row2);
        matrix2D.add(row3);

        // - Isi dengan nilai dan print dalam format matriks
        System.out.println("Matrix 2D (Jagged Array):");
        printMatrix2D(matrix2D);

        // ===== SKENARIO APLIKASI NYATA =====
        System.out.println("\n=== SKENARIO APLIKASI NYATA ===");

        // Latihan 12: Sistem manajemen perpustakaan sederhana
        ArrayList<String[]> daftarBuku = new ArrayList<>();
        // Format: [judul, pengarang, tahun, status] // status: "tersedia" atau "dipinjam"

        // - Tambahkan 5 buku
        daftarBuku.add(new String[]{"Laskar Pelangi", "Andrea Hirata", "2005", "tersedia"});
        daftarBuku.add(new String[]{"Bumi Manusia", "Pramoedya Ananta Toer", "1980", "tersedia"});
        daftarBuku.add(new String[]{"Pulang", "Tere Liye", "2015", "tersedia"});
        daftarBuku.add(new String[]{"Negeri 5 Menara", "Ahmad Fuadi", "2009", "tersedia"});
        daftarBuku.add(new String[]{"Perahu Kertas", "Dee Lestari", "2009", "tersedia"});

        System.out.println("=== SISTEM PERPUSTAKAAN ===");
        printArrayList(daftarBuku, "Daftar Buku Awal");

        // - Implementasikan fungsi pinjam buku (ubah status)
        boolean dipinjam = pinjamBuku(daftarBuku, "Laskar Pelangi");
        System.out.println("Pinjam 'Laskar Pelangi': " + (dipinjam ? "Berhasil" : "Gagal"));

        // - Implementasikan fungsi kembalikan buku
        boolean dikembalikan = kembalikanBuku(daftarBuku, "Laskar Pelangi");
        System.out.println("Kembalikan 'Laskar Pelangi': " + (dikembalikan ? "Berhasil" : "Gagal"));

        // - Implementasikan pencarian buku berdasarkan judul
        String[] bukuDitemukan = cariBuku(daftarBuku, "Bumi Manusia");
        if (bukuDitemukan != null) {
            System.out.println("Buku ditemukan: " + bukuDitemukan[0] + " oleh " + bukuDitemukan[1]);
        }

        // - Print daftar buku yang tersedia
        System.out.println("\nDaftar buku tersedia:");
        for (String[] buku : daftarBuku) {
            if (buku[3].equals("tersedia")) {
                System.out.println("- " + buku[0] + " oleh " + buku[1] + " (" + buku[2] + ")");
            }
        }

        // Latihan 13: Sistem nilai mahasiswa dinamis
        System.out.println("\n=== SISTEM NILAI MAHASISWA ===");
        ArrayList<Integer> nilaiMahasiswa = new ArrayList<>();
        nilaiMahasiswa.add(85);
        nilaiMahasiswa.add(90);
        nilaiMahasiswa.add(78);
        nilaiMahasiswa.add(92);
        nilaiMahasiswa.add(88);

        System.out.println("Nilai mahasiswa: " + nilaiMahasiswa);
        System.out.println("Rata-rata: " + hitungRataRata(nilaiMahasiswa));
        System.out.println("Nilai tertinggi: " + Collections.max(nilaiMahasiswa));
        System.out.println("Nilai terendah: " + Collections.min(nilaiMahasiswa));

        // ===== PERFORMANCE COMPARISON =====
        System.out.println("\n=== PERFORMANCE COMPARISON ===");

        // Latihan 14: Bandingkan performa Array vs ArrayList
        System.out.println("Performance Comparison - Array vs ArrayList");

        int size = 100000;

        // Array performance
        long startTime = System.nanoTime();
        int[] perfArray = new int[size];
        for (int i = 0; i < size; i++) {
            perfArray[i] = i;
        }
        long endTime = System.nanoTime();
        System.out.println("Array insertion time: " + (endTime - startTime) / 1000000.0 + " ms");

        // ArrayList performance
        startTime = System.nanoTime();
        ArrayList<Integer> perfArrayList = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            perfArrayList.add(i);
        }
        endTime = System.nanoTime();
        System.out.println("ArrayList insertion time: " + (endTime - startTime) / 1000000.0 + " ms");

        // Access performance
        startTime = System.nanoTime();
        int sum1 = 0;
        for (int i = 0; i < size; i++) {
            sum1 += perfArray[i];
        }
        endTime = System.nanoTime();
        System.out.println("Array access time: " + (endTime - startTime) / 1000000.0 + " ms");

        startTime = System.nanoTime();
        int sum2 = 0;
        for (int i = 0; i < size; i++) {
            sum2 += perfArrayList.get(i);
        }
        endTime = System.nanoTime();
        System.out.println("ArrayList access time: " + (endTime - startTime) / 1000000.0 + " ms");
    }

    // ===== HELPER METHODS =====

    public static void printArrayList(ArrayList<?> list, String title) {
        System.out.println("\n" + title + ":");
        if (list.isEmpty()) {
            System.out.println("  (kosong)");
            return;
        }

        for (Object item : list) {
            if (item instanceof String[]) {
                String[] arr = (String[]) item;
                System.out.print("  [");
                for (int i = 0; i < arr.length; i++) {
                    System.out.print(arr[i]);
                    if (i < arr.length - 1) System.out.print(", ");
                }
                System.out.println("]");
            } else {
                System.out.println("  " + item);
            }
        }
    }

    public static int linearSearch(ArrayList<String> list, String target) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).equals(target)) {
                return i;
            }
        }
        return -1;
    }

    public static void printMatrix2D(ArrayList<ArrayList<Integer>> matrix) {
        for (int i = 0; i < matrix.size(); i++) {
            System.out.print("Row " + i + ": ");
            for (int j = 0; j < matrix.get(i).size(); j++) {
                System.out.print(matrix.get(i).get(j) + " ");
            }
            System.out.println();
        }
    }

    public static boolean pinjamBuku(ArrayList<String[]> daftarBuku, String judul) {
        for (String[] buku : daftarBuku) {
            if (buku[0].equalsIgnoreCase(judul)) {
                if (buku[3].equals("tersedia")) {
                    buku[3] = "dipinjam";
                    return true;
                } else {
                    System.out.println("Buku sedang dipinjam!");
                    return false;
                }
            }
        }
        System.out.println("Buku tidak ditemukan!");
        return false;
    }

    public static boolean kembalikanBuku(ArrayList<String[]> daftarBuku, String judul) {
        for (String[] buku : daftarBuku) {
            if (buku[0].equalsIgnoreCase(judul)) {
                if (buku[3].equals("dipinjam")) {
                    buku[3] = "tersedia";
                    return true;
                } else {
                    System.out.println("Buku tidak sedang dipinjam!");
                    return false;
                }
            }
        }
        System.out.println("Buku tidak ditemukan!");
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
        if (values.isEmpty()) {
            return 0.0;
        }

        int sum = 0;
        for (int value : values) {
            sum += value;
        }
        return (double) sum / values.size();
    }
}