/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projekmenejemenkendaraan;

/**
 *
 * @author lieflam
 */
public class Kendaraan {
    
    /**
     */
        // Kelas Induk
    protected String merk;
    protected String pemilik;
    protected int tahunProduksi;
    protected int kecepatanMaksimum;

    public Kendaraan(String merk, String pemilik, int tahunProduksi, int kecepatanMaksimum) {
        this.merk = merk;
        this.pemilik = pemilik;
        this.tahunProduksi = tahunProduksi;
        this.kecepatanMaksimum = kecepatanMaksimum;
    }

    public void tampilkanInfo() {
        System.out.println("Merk: " + merk);
        System.out.println("Pemilik Kendaraan: " + pemilik);
        System.out.println("Tahun Produksi: " + tahunProduksi);
        System.out.println("Kecepatan Maksimum: " + kecepatanMaksimum + " km/h");
    }

    public void bergerak() {
        System.out.println("Kendaraan sedang bergerak.");
    }
}

