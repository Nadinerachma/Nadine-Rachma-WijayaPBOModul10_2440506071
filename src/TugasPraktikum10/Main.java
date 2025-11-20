/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TugasPraktikum10;

/**
 *
 * @author user
 */
public class Main {
    public static void main(String[] args) {
        double hargaProduk = 1000.0; // Contoh harga

        // Objek Elektronik
        Pembayaran elektronik = new Elektronik();
        double pajakElektronik = elektronik.hitungPajak(hargaProduk);
        System.out.println("Harga Produk: " + hargaProduk);
        System.out.println("Pajak Elektronik (10%): " + pajakElektronik);
        System.out.println("Total Bayar Elektronik: " + (hargaProduk + pajakElektronik));
        
        System.out.println("---------------------------------");

        // Objek Makanan
        Pembayaran makanan = new Makanan();
        double pajakMakanan = makanan.hitungPajak(hargaProduk);
        System.out.println("Harga Produk: " + hargaProduk);
        System.out.println("Pajak Makanan (5%): " + pajakMakanan);
        System.out.println("Total Bayar Makanan: " + (hargaProduk + pajakMakanan));
    }
}
