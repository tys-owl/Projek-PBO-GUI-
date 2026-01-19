/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sewakendaraan;

import java.sql.Timestamp;

/**
 * MODEL class untuk transaksi
 * Merepresentasikan satu baris data dari tabel transaksi
 */
public class TransaksiModel {
    
    // Atribut sesuai kolom di database
    private int idTransaksi;
    private int idKendaraan;
    private String namaKendaraan;
    private int lamaSewa;
    private boolean sewaHelm;
    private double tarifPerHari;
    private double biayaHelm;
    private double totalBayar;
    private Timestamp tanggalTransaksi;
    
    
    // ========================================
    // CONSTRUCTOR
    // ========================================
    
    //Constructor dengan semua parameter
    public TransaksiModel(int idTransaksi, int idKendaraan, String namaKendaraan,
                         int lamaSewa, boolean sewaHelm, double tarifPerHari,
                         double biayaHelm, double totalBayar, Timestamp tanggalTransaksi) {
        this.idTransaksi = idTransaksi;
        this.idKendaraan = idKendaraan;
        this.namaKendaraan = namaKendaraan;
        this.lamaSewa = lamaSewa;
        this.sewaHelm = sewaHelm;
        this.tarifPerHari = tarifPerHari;
        this.biayaHelm = biayaHelm;
        this.totalBayar = totalBayar;
        this.tanggalTransaksi = tanggalTransaksi;
    }
    
    // ========================================
    // GETTER & SETTER
    // ========================================
    
    public int getIdTransaksi() {
        return idTransaksi;
    }
    
    public void setIdTransaksi(int idTransaksi) {
        this.idTransaksi = idTransaksi;
    }
    
    public int getIdKendaraan() {
        return idKendaraan;
    }
    
    public void setIdKendaraan(int idKendaraan) {
        this.idKendaraan = idKendaraan;
    }
    
    public String getNamaKendaraan() {
        return namaKendaraan;
    }
    
    public void setNamaKendaraan(String namaKendaraan) {
        this.namaKendaraan = namaKendaraan;
    }
    
    public int getLamaSewa() {
        return lamaSewa;
    }
    
    public void setLamaSewa(int lamaSewa) {
        this.lamaSewa = lamaSewa;
    }
    
    public boolean isSewaHelm() {
        return sewaHelm;
    }
    
    public void setSewaHelm(boolean sewaHelm) {
        this.sewaHelm = sewaHelm;
    }
    
    public double getTarifPerHari() {
        return tarifPerHari;
    }
    
    public void setTarifPerHari(double tarifPerHari) {
        this.tarifPerHari = tarifPerHari;
    }
    
    public double getBiayaHelm() {
        return biayaHelm;
    }
    
    public void setBiayaHelm(double biayaHelm) {
        this.biayaHelm = biayaHelm;
    }
    
    public double getTotalBayar() {
        return totalBayar;
    }
    
    public void setTotalBayar(double totalBayar) {
        this.totalBayar = totalBayar;
    }
    
    public Timestamp getTanggalTransaksi() {
        return tanggalTransaksi;
    }
    
    public void setTanggalTransaksi(Timestamp tanggalTransaksi) {
        this.tanggalTransaksi = tanggalTransaksi;
    }
    
    // ========================================
    // METHOD: TO STRING (untuk debugging)
    // ========================================
    
    @Override
    public String toString() {
        return "Transaksi #" + idTransaksi + ": " + namaKendaraan + 
               " - " + lamaSewa + " hari (Rp" + totalBayar + ")";
    }
}