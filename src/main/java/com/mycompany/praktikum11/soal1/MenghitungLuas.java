/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.praktikum11.soal1;

import javax.swing.JOptionPane;

/**
 *
 * @author Alghifari Ramadhan
 */
public class MenghitungLuas {
    public static void main(String[] args) {
        String panjang = JOptionPane.showInputDialog("Masukkan panjang: ");
        String lebar = JOptionPane.showInputDialog("Masukkan lebar: ");

        int p = Integer.parseInt(panjang);
        int l = Integer.parseInt(lebar);

        int luas = p * l;
        JOptionPane.showMessageDialog(null, "Luas persegi panjang adalah: " +luas, "Hasil", JOptionPane.PLAIN_MESSAGE);
    }
}
