/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projekmenejemenkendaraan;

/**
 *
 * @author lieflam
 */

// Subclass dari class kendaraan
public class Mobil extends Kendaraan {
    //Konstruktor memanggil konstruktor induk
    public Mobil(String merk, String pemilik, int tahunProduksi, int kecepatanMaksimum) {
        super(merk, pemilik, tahunProduksi, kecepatanMaksimum);
    }

    // override method untuk info khusus mobil
    @Override
    public void tampilkanInfo() {
        System.out.println("=== Info Mobil ===");
        super.tampilkanInfo(); // memanggil method induk untuk cetak info umum
    }

    //override cara mobil bergerak
    @Override
    public void bergerak() {
        System.out.println("Mobil bergerak dengan mesin.");
    }

}
