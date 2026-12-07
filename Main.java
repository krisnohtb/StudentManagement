
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static Scanner input = new Scanner(System.in);

    // Menyimpan data mahasiswa
    static ArrayList<Mahasiswa> daftarMahasiswa =
            new ArrayList<>();

    public static void main(String[] args) {

        int pilihan;

        do {
            System.out.println("\n================================");
            System.out.println("     STUDENT MANAGEMENT SYSTEM");
            System.out.println("================================");
            System.out.println("1. Tambah Mahasiswa");
            System.out.println("2. Tampilkan Mahasiswa");
            System.out.println("3. Hitung Jumlah Mahasiswa");
            System.out.println("4. Keluar");
            System.out.println("================================");
            System.out.print("Pilih menu: ");

            if (input.hasNextInt()) {
                pilihan = input.nextInt();
                input.nextLine();
            } else {
                System.out.println("Input harus berupa angka!");
                input.nextLine();
                pilihan = 0;
            }
            switch (pilihan) {

                case 1:
                    tambahMahasiswa();
                    break;

                case 2:
                    tampilkanMahasiswa();
                    break;

                case 3:
                    System.out.println(
                        "Total Mahasiswa: "
                        + Mahasiswa.jumlahMahasiswa
                    );
                    break;

                case 4:
                    System.out.println(
                        "Terima kasih telah menggunakan aplikasi."
                    );
                    break;

                default:
                    System.out.println(
                        "Pilihan tidak tersedia!"
                    );
            }

        } while (pilihan != 4);
    }

    // Method menambahkan mahasiswa
    public static void tambahMahasiswa() {

        System.out.println("\n--- TAMBAH MAHASISWA ---");
        System.out.println("1. Mahasiswa Reguler");
        System.out.println("2. Mahasiswa Beasiswa");
        System.out.print("Pilih jenis mahasiswa: ");

        if (!input.hasNextInt()) {
            System.out.println("Pilihan harus berupa angka!");
            input.nextLine();
            return;
        }

        int jenis = input.nextInt();
        input.nextLine();

        if (jenis != 1 && jenis != 2) {
            System.out.println("Jenis mahasiswa tidak tersedia!");
            return;
        }

        System.out.print("Nama  : ");
        String nama = input.nextLine();

        System.out.print("NIM   : ");
        String nim = input.nextLine();

        System.out.print("Nilai : ");

        if (!input.hasNextDouble()) {
            System.out.println("Nilai harus berupa angka!");
            input.nextLine();
            return;
        }

        if (!input.hasNextDouble()) {
            System.out.println("Nilai harus berupa angka!");
            input.nextLine();
            return;
        }

        double nilai = input.nextDouble();
        input.nextLine();

        if (nilai < 0 || nilai > 100) {
            System.out.println("Nilai harus antara 0 sampai 100!");
            return;
        }

        if (nilai < 0 || nilai > 100) {
            System.out.println("Nilai harus antara 0 sampai 100!");
            return;
        }
        Mahasiswa mahasiswa;

        if (jenis == 1) {
            mahasiswa = new MahasiswaReguler(nama, nim, nilai);
        } else if (jenis == 2) {
            mahasiswa = new MahasiswaBeasiswa(nama, nim, nilai);
        } else {
            System.out.println("Jenis mahasiswa tidak tersedia!");
            return;
        }

        daftarMahasiswa.add(mahasiswa);

        System.out.println("Data mahasiswa berhasil ditambahkan!");
    }


    // Method menampilkan seluruh mahasiswa
    public static void tampilkanMahasiswa() {

        System.out.println("\n--- DAFTAR MAHASISWA ---");

        if (daftarMahasiswa.isEmpty()) {
            System.out.println(
                "Belum ada data mahasiswa."
            );
        } else {

            for (Mahasiswa mahasiswa : daftarMahasiswa) {

                mahasiswa.tampilkanInfo();

                System.out.println("------------------------");
            }
        }
    }
}
