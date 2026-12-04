/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mod_4;

/**
 *
 * @author ASUS
 */
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import javax.swing.JOptionPane;
public class MOD_4B {
    public static void main(String[] args) throws IOException {
        BufferedReader input = new BufferedReader(new
InputStreamReader(System.in));
        String hari = null;
        int angka;
        hari = JOptionPane.showInputDialog("Masukkan angka (1-7) : ");

        angka = Integer.parseInt(hari);
        switch (angka) {
            case 1: hari="SENIN"; break;
            case 2: hari="SELASA"; break;
            case 3: hari="RABU"; break;
            case 4: hari="KAMIS"; break;
            case 5: hari="JUMAT"; break;
            case 6: hari="SABTU"; break;
            case 7: hari="MINGGU"; break;
            default: hari="Angka yang anda masukan salah !";
                break;
        }
        JOptionPane.showMessageDialog(null, "Angka yang anda masukkan adalah "+ angka
                +" yang mewakili hari "+ hari );
    }
}