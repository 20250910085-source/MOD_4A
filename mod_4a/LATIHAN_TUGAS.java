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

public class LATIHAN_TUGAS {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double tugas, uts, uas, nilaiAkhir;
        String mutu;

        System.out.print("Masukkan Nilai Tugas: ");
        tugas = input.nextDouble();

        System.out.print("Masukkan Nilai UTS: ");
        uts = input.nextDouble();

        System.out.print("Masukkan Nilai UAS: ");
        uas = input.nextDouble();

        if (tugas < 0 || tugas > 100 ||
            uts < 0 || uts > 100 ||
            uas < 0 || uas > 100) {

            System.out.println("Nilai harus antara 0-100!");

        } else {

            nilaiAkhir = (tugas + uts + uas) / 3;

            if (nilaiAkhir <= 50) {
                mutu = "D";
            } else if (nilaiAkhir <= 70) {
                mutu = "C";
            } else if (nilaiAkhir <= 90) {
                mutu = "B";
            } else {
                mutu = "A";
            }

            System.out.println("\n=== HASIL PENILAIAN ===");
            System.out.println("Nilai Tugas : " + tugas);
            System.out.println("Nilai UTS   : " + uts);
            System.out.println("Nilai UAS   : " + uas);
            System.out.println("Nilai Akhir : " + nilaiAkhir);
            System.out.println("Mutu        : " + mutu);
        }

        input.close();
    }
}