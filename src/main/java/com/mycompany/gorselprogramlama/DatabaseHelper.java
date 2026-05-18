package com.mycompany.gorselprogramlama;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.SQLException;

public class DatabaseHelper {
    
    // SQLite veritabanı bağlantı adresi (Proje klasörüne gym_database.db adında bir dosya açar)
    private static final String URL = "jdbc:sqlite:gym_database.db";

    // Veritabanına bağlantı açan temel metod
    public static Connection connect() {
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(URL);
        } catch (SQLException e) {
            System.out.println("Veritabanı bağlantı hatası: " + e.getMessage());
        }
        return conn;
    }

    // Program ilk çalıştığında 'uyeler' tablosu yoksa oluşturan metod
    public static void createMembersTable() {
        // İleride lazım olacak temel sütunları şimdiden tasarlıyoruz (Ad, Telefon, Üyelik Tipi)
        String sql = "CREATE TABLE IF NOT EXISTS members (\n"
                + " id INTEGER PRIMARY KEY AUTOINCREMENT,\n"
                + " ad_soyad TEXT NOT NULL,\n"
                + " telefon TEXT,\n"
                + " uyelik_tipi TEXT,\n"
                + " baslangic_tarihi DATE DEFAULT CURRENT_DATE\n"
                + ");";

        try (Connection conn = connect();
             Statement stmt = conn.createStatement()) {
            
            // Tablo oluşturma kodunu çalıştır
            stmt.execute(sql);
            System.out.println("Veritabanı ve Üyeler tablosu hazır.");
            
        } catch (SQLException e) {
            System.out.println("Tablo oluşturma hatası: " + e.getMessage());
        }
    }
    
    // PreparedStatement kullanıyoruz. Neden? SQL Injection saldırılarını önlemek için.
    public static boolean uyeEkle(String adSoyad, String telefon, String uyelikTipi) {
        // 'id' otomatik artar, 'baslangic_tarihi' otomatik o günün tarihi olur.
        String sql = "INSERT INTO members (ad_soyad, telefon, uyelik_tipi) VALUES (?, ?, ?)";
        
        // try-with-resources yapısı: İşlem bitince veritabanı bağlantısını otomatik kapatır (Bellek dostudur).
        try (Connection conn = connect();
             java.sql.PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            // Soru işaretlerinin (?) yerlerine verileri güvenli şekilde yerleştiriyoruz
            pstmt.setString(1, adSoyad);
            pstmt.setString(2, telefon);
            pstmt.setString(3, uyelikTipi);
            
            pstmt.executeUpdate(); // Sorguyu çalıştır
            return true; // Başarılı
            
        } catch (SQLException e) {
            System.out.println("Üye ekleme hatası: " + e.getMessage());
            return false; // Başarısız
        }
    }
    
    // Veritabanından verileri çekip liste halinde döndüren metot
    public static java.util.ArrayList<Object[]> getUyelerListesi() {
        java.util.ArrayList<Object[]> liste = new java.util.ArrayList<>();
        String sql = "SELECT id, ad_soyad, telefon, uyelik_tipi, baslangic_tarihi FROM members";

        // try-with-resources: ResultSet ve Statement da işi bitince otomatik kapanır.
        try (Connection conn = connect();
             Statement stmt = conn.createStatement();
             java.sql.ResultSet rs = stmt.executeQuery(sql)) {

            // Veritabanındaki her bir satırı (kaydı) tek tek dön
            while (rs.next()) {
                Object[] satir = {
                    rs.getInt("id"),
                    rs.getString("ad_soyad"),
                    rs.getString("telefon"),
                    rs.getString("uyelik_tipi"),
                    rs.getString("baslangic_tarihi")
                };
                liste.add(satir); // Satırı listeye ekle
            }
        } catch (SQLException e) {
            System.out.println("Veri çekme hatası: " + e.getMessage());
        }
        
        return liste;
    }
    
    // Üye Güncelleme Metodu
    public static boolean uyeGuncelle(int id, String adSoyad, String telefon, String uyelikTipi) {
        String sql = "UPDATE members SET ad_soyad = ?, telefon = ?, uyelik_tipi = ? WHERE id = ?";
        try (Connection conn = connect();
             java.sql.PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, adSoyad);
            pstmt.setString(2, telefon);
            pstmt.setString(3, uyelikTipi);
            pstmt.setInt(4, id); // Hangi ID'ye sahip kişiyi güncelleyeceğini belirtir
            
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Güncelleme hatası: " + e.getMessage());
            return false;
        }
    }

    // Üye Silme Metodu
    public static boolean uyeSil(int id) {
        String sql = "DELETE FROM members WHERE id = ?";
        try (Connection conn = connect();
             java.sql.PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Silme hatası: " + e.getMessage());
            return false;
        }
    }
}