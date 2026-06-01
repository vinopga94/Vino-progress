/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.vino.sdl_dp;

/**
 *
 * @author HP
 */
//mendefinisikan class 
public class NilaiArray {
    public static void main(String[] args) {

        //membuat array integer dan mengisi dengan beberapa nilai
        int[] nilai = {80, 75, 90, 85, 70};
        //variabel untuk menyimpan total seluruh nilai
        int total = 0;

        //perulangan untuk mengakses setiap elemen array
        for (int i = 0; i < nilai.length; i++) {
            //menambahkan nilai array ke variabel total
            total += nilai[i];
        }
        //menghitung rata-rata nilai array
        double rerata = (double) total / nilai.length;
        //menampilkan judul output
        System.out.println("Nilai dalam array:");

        //perulangan untuk menampilkan seluruh isi array
        for (int i = 0; i < nilai.length; i++) {
            //menampilkan elemen array pada indeks ke-i
            System.out.print(nilai[i] + " ");
        }
        //menampilkan total seluruh nilai
        System.out.println("\nTotal nilai = " + total);
        //menampilkan hasil rata-rata nilai
        System.out.println("Rerata nilai = " + rerata);
    }
}