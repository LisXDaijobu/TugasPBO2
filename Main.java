public class Main {
    public static void main(String[] args) {

        Mahasiswa mhs1 = new Mahasiswa();
        mhs1.tampilkanData();
        System.out.println(mhs1.getInfo());

        Mahasiswa mhs2 = new Mahasiswa("Muhammad Rizky Khalis", 20, "Informatika");
        mhs2.tampilkanData();
        System.out.println(mhs2.getInfo());
    }
}
