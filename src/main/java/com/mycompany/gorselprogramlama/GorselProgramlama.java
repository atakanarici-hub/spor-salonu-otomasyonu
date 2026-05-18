/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.gorselprogramlama;

import com.formdev.flatlaf.FlatDarkLaf;
import javax.swing.UnsupportedLookAndFeelException;

/**
 *
 * @author atakan
 */
public class GorselProgramlama {

    public static void main(String[] args) {
        
        
        try {
            // Uygulamayı modern karanlık tema ile başlatır
            javax.swing.UIManager.setLookAndFeel(new FlatDarkLaf());
        } catch (UnsupportedLookAndFeelException ex) {
            System.err.println("Tema yüklenemedi: " + ex.getMessage());
        }

        // 2. SONRA GİRİŞ EKRANINI AÇ
        LoginView login = new LoginView();
        login.setVisible(true);
    }
}
