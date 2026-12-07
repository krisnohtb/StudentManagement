
public class Mahasiswa {

    private String nama;
    private String nim;
    private double nilai;

    // Atribut protected dapat diakses oleh class turunan
    protected String jenisMahasiswa;

    // Variabel static untuk menghitung jumlah mahasiswa
    static int jumlahMahasiswa = 0;

    // Constructor
    public Mahasiswa(String nama, String nim, double nilai) {
        this.nama = nama;
        this.nim = nim;
        this.nilai = nilai;
        this.jenisMahasiswa = "Umum";

        jumlahMahasiswa++;
    }

    // Method menampilkan informasi
    public void tampilkanInfo() {
        System.out.println("Nama   : " + nama);
        System.out.println("NIM    : " + nim);
        System.out.println("Nilai  : " + nilai);
        System.out.println("Grade  : " + hitungGrade());
        System.out.println("Jenis  : " + jenisMahasiswa);
    }

    // Method menghitung grade
    public String hitungGrade() {
        if (nilai >= 85) {
            return "A";
        } else if (nilai >= 75) {
            return "B";
        } else if (nilai >= 65) {
            return "C";
        } else if (nilai >= 50) {
            return "D";
        } else {
            return "E";
        }
    }
}
