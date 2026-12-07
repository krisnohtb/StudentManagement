
public class MahasiswaBeasiswa extends Mahasiswa {

    public MahasiswaBeasiswa(String nama, String nim, double nilai) {
        super(nama, nim, nilai);
        this.jenisMahasiswa = "Beasiswa";
    }

    // Overriding method dari class Mahasiswa
    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Status : Penerima Beasiswa");
    }
}
