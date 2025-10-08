/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modul5balpro;

import java.util.Scanner;

/**
 *
 * @author HP
 */
public class SoalNomor3 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String ukuranKaos;
        int jumlah, harga = 0, total;
        System.out.println("Masukkan ukuran kaos S/M/L/XL/XXL : ");
        ukuranKaos = input.nextLine();
        System.out.println("Masukkan jumlah kaos : ");
        jumlah = input.nextInt();
        
        switch (ukuranKaos.toUpperCase()) {
            case "S":
               harga = jumlah * 30000;
                break;

            case "M":
                harga = jumlah * 38000;
                break;

            case "L":
                harga = jumlah * 45000;
                break;

            case "XL":
               harga = jumlah * 50000;
                break;

            case "XXL":
               harga = jumlah * 60000;
                break;
        }
                System.out.println("total harga:"+harga);
        
    }
}
