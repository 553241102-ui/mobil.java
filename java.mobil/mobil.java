// Nama file: Mobil.java
public class mobil {
    // Atribut
    String merk;
    String model;
    int tahunPembuatan;

    // Constructor
    public mobil(String merk, String model, int tahunPembuatan) {
        this.merk = merk;
        this.model = model;
        this.tahunPembuatan = tahunPembuatan;
    }

    // Method untuk menampilkan informasi mobil
    public void tampilkanInformasi() {
        System.out.println("Merk Mobil        : " + merk);
        System.out.println("Model Mobil       : " + model);
        System.out.println("Tahun Pembuatan   : " + tahunPembuatan);
        System.out.println("-------------------------------");
    }

    // Method main untuk menjalankan program
    public static void main(String[] args) {
        // Membuat dua objek dari class Mobil
        mobil mobil1 = new mobil("Toyota", "Avanza", 2020);
        mobil mobil2 = new mobil("Honda", "Civic", 2022);

        // Menampilkan informasi masing-masing mobil
        mobil1.tampilkanInformasi();
        mobil2.tampilkanInformasi();
    }
}
