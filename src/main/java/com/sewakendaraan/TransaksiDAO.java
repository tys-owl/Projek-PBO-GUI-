/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sewakendaraan; 

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO (Data Access Object) untuk operasi database transaksi
 * Class ini menghandle semua operasi CRUD ke database
 */
public class TransaksiDAO {
    
    // ========================================
    // METHOD: SIMPAN TRANSAKSI KE DATABASE
    // ========================================
    
    //Menyimpan transaksi sewa ke database
    public static boolean simpanTransaksi(SewaKendaraan sewa, int totalBiaya) {
        String sql = "INSERT INTO transaksi " +
                     "(id_kendaraan, nama_kendaraan, lama_sewa, sewa_helm, " +
                     "tarif_per_hari, biaya_helm, total_bayar) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            int idKendaraan = getIdKendaraan(sewa.getNamaKendaraan());
            
            if (idKendaraan == 0) {
                System.err.println("❌ ID Kendaraan tidak ditemukan untuk: " + sewa.getNamaKendaraan());
                return false;
            }
            
            int biayaHelm = 0;
            boolean sewaHelm = false;
            if (sewa instanceof SewaMotor) {
                SewaMotor motor = (SewaMotor) sewa;
                sewaHelm = motor.isSewaHelm();
                if (sewaHelm) {
                    biayaHelm = sewa.getLamaSewa() * 10000;
                }
            }
            
            pstmt.setInt(1, idKendaraan);
            pstmt.setString(2, sewa.getNamaKendaraan());
            pstmt.setInt(3, sewa.getLamaSewa());
            pstmt.setBoolean(4, sewaHelm);
            pstmt.setDouble(5, sewa.getTarifPerHari());
            pstmt.setDouble(6, biayaHelm);
            pstmt.setDouble(7, totalBiaya);
            
            int rowsAffected = pstmt.executeUpdate();
            
            if (rowsAffected > 0) {
                System.out.println("✅ Transaksi berhasil disimpan ke database!");
                return true;
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Gagal menyimpan transaksi!");
            System.err.println("   Error: " + e.getMessage());
            e.printStackTrace();
        }
        
        return false;
    }
    
    // ========================================
    // METHOD: GET ID KENDARAAN BY NAMA
    // ========================================
    
    private static int getIdKendaraan(String namaKendaraan) {
        String sql = "SELECT id_kendaraan FROM kendaraan WHERE LOWER(nama_kendaraan) = LOWER(?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, namaKendaraan);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return rs.getInt("id_kendaraan");
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Gagal mendapatkan ID kendaraan!");
            e.printStackTrace();
        }
        
        return 0;
    }
    
    // ========================================
    // 🆕 METHOD: AMBIL SEMUA TRANSAKSI DARI DB
    // ========================================
    
    /**
     * Mengambil semua transaksi dari database
     * @return List berisi semua transaksi
     */
    public static List<TransaksiModel> ambilSemuaTransaksi() {
        List<TransaksiModel> transaksiList = new ArrayList<>();
        
        String sql = "SELECT id_transaksi, id_kendaraan, nama_kendaraan, lama_sewa, " +
                     "sewa_helm, tarif_per_hari, biaya_helm, total_bayar, tanggal_transaksi " +
                     "FROM transaksi " +
                     "ORDER BY tanggal_transaksi DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                TransaksiModel transaksi = new TransaksiModel(
                    rs.getInt("id_transaksi"),
                    rs.getInt("id_kendaraan"),
                    rs.getString("nama_kendaraan"),
                    rs.getInt("lama_sewa"),
                    rs.getBoolean("sewa_helm"),
                    rs.getDouble("tarif_per_hari"),
                    rs.getDouble("biaya_helm"),
                    rs.getDouble("total_bayar"),
                    rs.getTimestamp("tanggal_transaksi")
                );
                
                transaksiList.add(transaksi);
            }
            
            System.out.println("✅ Berhasil mengambil " + transaksiList.size() + " transaksi dari database");
            
        } catch (SQLException e) {
            System.err.println("❌ Gagal mengambil data transaksi!");
            e.printStackTrace();
        }
        
        return transaksiList;
    }
    
    // ========================================
    // 🆕 METHOD: HAPUS TRANSAKSI
    // ========================================
    
    /**
     * Menghapus transaksi berdasarkan ID
     * @param idTransaksi - ID transaksi yang akan dihapus
     * @return true jika berhasil, false jika gagal
     */
    public static boolean hapusTransaksi(int idTransaksi) {
        String sql = "DELETE FROM transaksi WHERE id_transaksi = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, idTransaksi);
            
            int rowsAffected = pstmt.executeUpdate();
            
            if (rowsAffected > 0) {
                System.out.println("✅ Transaksi ID " + idTransaksi + " berhasil dihapus!");
                return true;
            } else {
                System.out.println("⚠️ Transaksi ID " + idTransaksi + " tidak ditemukan!");
                return false;
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Gagal menghapus transaksi!");
            System.err.println("   Error: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    
    // ========================================
    // 🆕 METHOD: UPDATE TRANSAKSI
    // ========================================
    
    /**
     * Mengupdate transaksi yang sudah ada
     * @param transaksi - Object TransaksiModel dengan data baru
     * @return true jika berhasil, false jika gagal
     */
    public static boolean updateTransaksi(TransaksiModel transaksi) {
        String sql = "UPDATE transaksi SET " +
                     "nama_kendaraan = ?, " +
                     "lama_sewa = ?, " +
                     "sewa_helm = ?, " +
                     "tarif_per_hari = ?, " +
                     "biaya_helm = ?, " +
                     "total_bayar = ? " +
                     "WHERE id_transaksi = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, transaksi.getNamaKendaraan());
            pstmt.setInt(2, transaksi.getLamaSewa());
            pstmt.setBoolean(3, transaksi.isSewaHelm());
            pstmt.setDouble(4, transaksi.getTarifPerHari());
            pstmt.setDouble(5, transaksi.getBiayaHelm());
            pstmt.setDouble(6, transaksi.getTotalBayar());
            pstmt.setInt(7, transaksi.getIdTransaksi());
            
            int rowsAffected = pstmt.executeUpdate();
            
            if (rowsAffected > 0) {
                System.out.println("✅ Transaksi ID " + transaksi.getIdTransaksi() + " berhasil diupdate!");
                return true;
            } else {
                System.out.println("⚠️ Transaksi ID " + transaksi.getIdTransaksi() + " tidak ditemukan!");
                return false;
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Gagal mengupdate transaksi!");
            System.err.println("   Error: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
     
    // ========================================
    // METHOD: HITUNG TOTAL PENDAPATAN
    // ========================================
    
    public static double hitungTotalPendapatan() {
        String sql = "SELECT COALESCE(SUM(total_bayar), 0) AS total FROM transaksi";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            if (rs.next()) {
                return rs.getDouble("total");
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Gagal menghitung total pendapatan!");
            e.printStackTrace();
        }
        
        return 0;
    }
    
    // ========================================
    // METHOD: HITUNG JUMLAH TRANSAKSI
    // ========================================
    
    public static int hitungJumlahTransaksi() {
        String sql = "SELECT COUNT(*) AS jumlah FROM transaksi";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            if (rs.next()) {
                return rs.getInt("jumlah");
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Gagal menghitung jumlah transaksi!");
            e.printStackTrace();
        }
        
        return 0;
    }
}