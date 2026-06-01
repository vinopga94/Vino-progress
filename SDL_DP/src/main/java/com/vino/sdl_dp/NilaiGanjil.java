/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.vino.sdl_dp;

/**
 *
 * @author HP
 */
public class NilaiGanjil {
    public static void main(String[] args) {

        // Membuat array dengan 10 data integer
        int[] data = {12, 7, 15, 8, 21, 10, 5, 14, 9, 18};

        int jumlahGanjil = 0;
        int banyakGanjil = 0;

        // Mencari bilangan ganjil dan menjumlahkannya
        for (int i = 0; i < data.length; i++) {
            if (data[i] % 2 != 0) {
                jumlahGanjil += data[i];
                banyakGanjil++;
            }
        }

        // Menghitung rerata bilangan ganjil
        double rerata = (double) jumlahGanjil / banyakGanjil;

        // Menampilkan hasil
        System.out.println("Data dalam array:");
        for (int i = 0; i < data.length; i++) {
            System.out.print(data[i] + " ");
        }

        System.out.println("\nJumlah bilangan ganjil = " + jumlahGanjil);
        System.out.println("Banyak bilangan ganjil = " + banyakGanjil);
        System.out.println("Rerata bilangan ganjil = " + rerata);
    }

}
