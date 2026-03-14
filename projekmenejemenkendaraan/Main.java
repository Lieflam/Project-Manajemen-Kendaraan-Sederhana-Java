/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projekmenejemenkendaraan;

/**
 *
 * @author lieflam
 */
public class Main {
    
    public static void main(String[] args) {
        
        // membuat Array/list dari objek turunan kendaraan 
        Kendaraan[] daftarKendaraan = new Kendaraan[3];
        daftarKendaraan[0] = new Mobil("Toyota", "Lieflam", 2020, 180);
        daftarKendaraan[1] = new Motor("Honda", "Alief", 2022, 120);
        daftarKendaraan[2] = new Sepeda("Polygon", "Ruswandi", 2021, 40);

        // menggunakan polymorpism untuk memanggil method yang sesuai dengan objeknya
        for (Kendaraan k : daftarKendaraan) {
            k.tampilkanInfo();     // akan menampilkan objek sesuai dengan jenis kendaraan 
            k.bergerak();           //akan menampilkan cara bergerak sesuai objek
            System.out.println();   //spasi antar kendaraan
        }
    }

}
