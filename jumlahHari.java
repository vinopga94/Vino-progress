/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modul5balpro;

import java.util.Scanner;
import javax.swing.InputMap;

/**
 *
 * @author HP
 */
public class jumlahHari {
    public static void main(String[] args) {
        Scanner bulan = new Scanner(System.in);
        System.out.println("masukkan Bulan : ");
        String month = bulan.nextLine();
        
        
        switch (month) {
            case "Januari", "Maret", "Mei", "Juli", "Agustus", "Oktober", "Desember" :
                System.out.println("31 hari");
                break;
                
                case "April", "Juni", "September", "November":
                    System.out.println("30 hari");
                    break;
                    
                case "Februari":
                    System.out.println("28/29 hari");
                    break;
            
        }
    }
    
}
