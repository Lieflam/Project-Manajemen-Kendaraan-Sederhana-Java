/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projekmenejemenkendaraan;

/**
 *
 * @author lieflam
 */
public class Sepeda extends Kendaraan {
    
    //Konstruktor memanggil konstruktor induk
    public Sepeda(String merk, String pemilik, int tahunProduksi, int kecepatanMaksimum) {
        super(merk, pemilik, tahunProduksi, kecepatanMaksimum);
    }
    @Override
    public void tampilkanInfo() {
        System.out.println("=== Info Sepeda ===");
        super.tampilkanInfo();
    }

    @Override
    public void bergerak() {
        System.out.println("Sepeda bergerak dengan dikayuh.");
    }

}
