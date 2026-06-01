/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.vino.sdl_dp;

import java.util.Scanner;

/**
 *
 * @author HP
 */
public class Praktikum4 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        //membuat array berukuran 5
        int[] data = new int[5];
        //variabel untuk menyimpan total nilai
        int total = 0;

        //mengisi array dan menghitung total
        for (int i = 0; i < data.length; i++) {
            System.out.print("Masukkan nilai ke-" + (i + 1) + ": ");
            data[i] = input.nextInt();
            total += data[i];
        }
        //menghitung rata-rata
        double rerata = (double) total / data.length;

        //menampilkan isi array
        System.out.println("\nData dalam array:");
        for (int i = 0; i < data.length; i++) {
            System.out.print(data[i] + " ");
        }
        //menampilkan hasil
        System.out.println("\nTotal nilai = " + total);
        System.out.println("Rerata nilai = " + rerata);

        input.close();
    }

}
