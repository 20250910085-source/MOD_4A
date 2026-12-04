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
public class POST_TEST {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int nilai;
        String mutu;

        System.out.print("Masukkan Nilai Akhir: ");
        nilai = input.nextInt();

        if (nilai >= 0 && nilai <= 50) {
            mutu = "D";
        } else if (nilai <= 70 && nilai >= 51) {
            mutu = "C";
        } else if (nilai <= 90 && nilai >= 71) {
            mutu = "B";
        } else if (nilai <= 100 && nilai >= 91) {
            mutu = "A";
        } else {
            mutu = "Nilai tidak valid";
        }

        System.out.println("Nilai Akhir: " + nilai);
        System.out.println("Mutu: " + mutu);

        input.close();
    }
}