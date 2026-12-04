/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mod_4;

/**
 *
 * @author ASUS
 */
import java.util.Scanner;
public class MOD_4A {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String hari;
        int angka;
        System.out.print("Masukkan angka (1-7) : ");
        hari = input.nextLine();
        angka = Integer.parseInt(hari);
        if (angka == 1) hari = "SENIN";
        else if (angka == 2) hari = "SELASA";
        else if (angka == 3) hari = "RABU";
        else if (angka == 4) hari = "KAMIS";
        else if (angka == 5) hari = "JUMAT";
        else if (angka == 6) hari = "SABTU";
        else if (angka == 7) hari = "MINGGU";
        else hari = "Angka yang anda masukkan salah !";
        System.out.println("Angka yang Anda masukkan adalah : " + angka
                + " yang mewakili hari : " + hari);
    }
}
