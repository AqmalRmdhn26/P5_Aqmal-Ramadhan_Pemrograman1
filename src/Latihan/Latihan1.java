/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Latihan;

import java.util.Scanner;

/**
 *
 * @author HYPE AMD
 */
public class Latihan1 {
     public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // input
        System.out.print("Input kehadiran: ");
        int kehadiran = input.nextInt();

        System.out.print("Input Nilai Total: ");
        int N = input.nextInt();

        // validasi 75%
        int total = 21;
        double validasi = total * 75 / 100.0;

        String grade;

        // kondisi
        if (kehadiran >= validasi) {

            if (N >= 80) {
                grade = "A";
            } else if (N >= 70) {
                grade = "B";
            } else if (N >= 60) {
                grade = "C";
            } else if (N >= 55) {
                grade = "D";
            } else {
                grade = "E";
            }

        } else {
            grade = "E";
        }

        // output
        System.out.println("Nilai: " + N);
        System.out.println("Grade: " + grade);
    }
}