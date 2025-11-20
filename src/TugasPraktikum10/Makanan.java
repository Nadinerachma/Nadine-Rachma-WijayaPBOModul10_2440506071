/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TugasPraktikum10;

/**
 *
 * @author user
 */
public class Makanan implements Pembayaran {
    private final double PAJAK = 0.05; // 5%

    @Override
    public double hitungPajak(double harga) {
        return harga * PAJAK;
    }
}