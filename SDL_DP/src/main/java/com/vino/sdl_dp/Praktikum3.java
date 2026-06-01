/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.vino.sdl_dp;

/**
 *
 * @author HP
 */
public class Praktikum3 {
    public static void main(String[] args) {
        //membuat array integer dengan ukuran 5 elemen
        int[] angka = new int[5];
        //mengisi elemen
        angka[0] = 10;
        angka[1] = 20;
        angka[2] = 30;
        angka[3] = 40;
        angka[4] = 50;
        //membuat variabel untuk menyimpan jumlah seluruh nilai
        int jumlah = 0;

        //perulangan for-each untuk mengakses setiap elemen array
        for (int nilai : angka) {
            //menambahkan nilai array ke variabel jumlah
            jumlah += nilai;
        }
        //menghitung rata-rata dari seluruh elemen array
        double rataRata = (double) jumlah / angka.length;
        //menampilkan judul isi array
        System.out.println("Isi array:");

        //perulangan untuk menampilkan setiap elemen array
        for (int nilai : angka) {
            //menampilkan nilai array pada satu baris
            System.out.print(nilai + " ");
        } 
        //menampilkan jumlah seluruh nilai array
        System.out.println("\nJumlah = " + jumlah);
        //menampilkan hasil rata-rata array
        System.out.println("Rata-rata = " + rataRata);

    } 
}
