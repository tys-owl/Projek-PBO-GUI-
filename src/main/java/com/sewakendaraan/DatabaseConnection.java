/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sewakendaraan; 

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**  CLASS untuk mengelola koneksi ke database PostgreSQL
 * Menggunakan pattern yang membuat koneksi baru setiap kali dibutuhkan **/
public class DatabaseConnection {
    
    // ========================================
    // KONFIGURASI DATABASE
    // ========================================
    
    /** URL koneksi ke PostgreSQL
     * Format: jdbc:postgresql://host:port/nama_database **/
    private static final String URL = "jdbc:postgresql://localhost:5432/sewakendaraanpbo";
    
    //Username PostgreSQL (default: postgres)
    private static final String USER = "postgres";
    
    /** Password PostgreSQL
     * GANTI dengan password yang kamu buat saat install PostgreSQL! */
    private static final String PASSWORD = "Hujan115";  //pw
    
    // ========================================
    // METHOD: GET CONNECTION (BUAT KONEKSI BARU)
    // ========================================
    
    /**
     * Membuat koneksi BARU ke database setiap kali dipanggil
     * Ini lebih aman daripada singleton pattern untuk aplikasi GUI
     * @return Connection object baru
     * @throws SQLException jika gagal koneksi
     */
    public static Connection getConnection() throws SQLException {
        try {
            // Load PostgreSQL JDBC Driver
            Class.forName("org.postgresql.Driver");
            
            // Buat koneksi BARU
            Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
            
            System.out.println("Koneksi database dibuat!");
            
            return connection;
            
        } catch (ClassNotFoundException e) {
            System.err.println("❌ PostgreSQL Driver tidak ditemukan!");
            System.err.println("   Pastikan dependency postgresql sudah ada di pom.xml");
            throw new SQLException("Driver tidak ditemukan: " + e.getMessage());
            
        } catch (SQLException e) {
            System.err.println("❌ Gagal koneksi ke database!");
            System.err.println("   URL: " + URL);
            System.err.println("   User: " + USER);
            System.err.println("   Error: " + e.getMessage());
            System.err.println("\n Troubleshooting:");
            System.err.println("   1. Cek apakah PostgreSQL service sudah running");
            System.err.println("   2. Cek password di variable PASSWORD");
            System.err.println("   3. Cek nama database: sewakendaraanpbo");
            System.err.println("   4. Cek port: 5432 (default PostgreSQL)");
            throw e;
        }
    } 
    
    // ========================================
    // METHOD: TEST CONNECTION
    // ========================================
    
    /** Method untuk test koneksi database
     * Jalankan method ini untuk cek apakah koneksi berhasil **/
    public static void testConnection() {
        Connection conn = null;
        try {
            conn = getConnection();
            
            if (conn != null && !conn.isClosed()) {
                System.out.println("========================================");
                System.out.println("   TEST KONEKSI BERHASIL!");
                System.out.println("   Database: " + conn.getCatalog());
                System.out.println("   URL: " + URL);
                System.out.println("   User: " + USER);
                System.out.println("========================================");
            }
            
        } catch (SQLException e) {
            System.err.println("========================================");
            System.err.println("❌ TEST KONEKSI GAGAL!");
            System.err.println("   Error: " + e.getMessage());
            System.err.println("========================================");
        } finally {
            // PENTING: Tutup koneksi setelah selesai
            if (conn != null) {
                try {
                    conn.close();
                    System.out.println(" Koneksi test ditutup.");
                } catch (SQLException e) {
                    System.err.println(" Gagal tutup koneksi: " + e.getMessage());
                }
            }
        }
    }
    
    // ========================================
    // METHOD MAIN (untuk testing)
    // ========================================
    
    /** Main method untuk test koneksi
     * Run file ini untuk cek koneksi database **/
    public static void main(String[] args) {
        testConnection();
    }
}
   