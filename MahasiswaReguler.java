
public class MahasiswaReguler extends Mahasiswa {

    public MahasiswaReguler(String nama, String nim, double nilai) {
        super(nama, nim, nilai);
        this.jenisMahasiswa = "Reguler";
    }

    // Overriding method dari class Mahasiswa
    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Status : Mahasiswa Reguler");
    }
}
