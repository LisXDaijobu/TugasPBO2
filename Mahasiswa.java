public class Mahasiswa {
    String nama;
    int umur;
    String jurusan;

    public Mahasiswa() {
        nama = "Tidak diketahui";
        umur = 0;
        jurusan = "Tidak diketahui";
    }

    public Mahasiswa(String nama, int umur, String jurusan) {
        this.nama = nama;
        this.umur = umur;
        this.jurusan = jurusan;
    }

    public void tampilkanData() {
        System.out.println("Nama     : " + nama);
        System.out.println("Umur     : " + umur);
        System.out.println("Jurusan  : " + jurusan);
        System.out.println("------------------------");
    }

    public String getInfo() {
        return nama + " adalah mahasiswa jurusan " + jurusan;
    }
}
