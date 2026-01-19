/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.sewakendaraan;

/** CLASS INDUK untuk semua jenis kendaraan yang bisa disewa
 * Menggunakan konsep OOP: Inheritance dan Polymorphism **/
public class SewaKendaraan {
    
    // ========================================
    // ATRIBUT PROTECTED
    // Bisa diakses oleh class turunan (child class)
    // ========================================
    
    //Nama jenis kendaraan (Motor, Mobil, Mobil Sport, Sepeda)
    protected String namaKendaraan;
    
    //Tarif sewa per hari dalam Rupiah
    protected int tarifPerHari;
    
    //Durasi sewa dalam hari
    protected int lamaSewa;
    
    // ========================================
    // SETTER dengan VALIDASI
    // ========================================
    
    /**
     * Set lama sewa dengan validasi
     * Memastikan lama sewa tidak boleh 0 atau negatif
     * @param lama - jumlah hari sewa
     * @throws IllegalArgumentException jika lama <= 0
     */
    public void setLamaSewa(int lama) {
        // VALIDASI: Lama sewa harus lebih dari 0
        if (lama <= 0) {
            throw new IllegalArgumentException("Lama sewa harus lebih dari 0 hari!");
        }
        this.lamaSewa = lama;
    }
      
    // ========================================
    // GETTER (untuk mengambil nilai atribut)
    // ========================================
    
    /** Mendapatkan nama kendaraan
     * @return nama kendaraan **/
    public String getNamaKendaraan() { 
        return namaKendaraan; 
    }
    
    /** Mendapatkan lama sewa
     * @return lama sewa dalam hari **/
    public int getLamaSewa() { 
        return lamaSewa; 
    }
    
    /** Mendapatkan tarif per hari
     * @return tarif per hari dalam Rupiah **/
    public int getTarifPerHari() {
        return tarifPerHari;
    }
    
    // ========================================
    // METHOD HITUNG BIAYA (akan di-override)
    // ========================================
    
    /**
     * Menghitung total biaya sewa
     * Method ini akan di-override oleh class turunan
     * Rumus dasar: Tarif Per Hari x Lama Sewa 
     * @return total biaya sewa
     */
    public int hitungBiaya() {
        return tarifPerHari * lamaSewa;
    }
}

// CLASS TURUNAN: SEWA MOTOR
// Mewarisi (extends) dari SewaKendaraan

/** Class untuk sewa motor
 * Punya fitur tambahan: sewa helm **/
class SewaMotor extends SewaKendaraan {
    
    // Atribut khusus motor: apakah sewa helm?
    private boolean sewaHelm;
    
    /** CONSTRUCTOR
     * Langsung set nama kendaraan dan tarif **/
    public SewaMotor() {
        this.namaKendaraan = "Motor";
        this.tarifPerHari = 50000;  // Rp 50.000 per hari
    }
    
    /** Set apakah customer sewa helm atau tidak
     * @param sewa - true jika sewa helm, false jika tidak **/
    public void setSewaHelm(boolean sewa) { 
        this.sewaHelm = sewa; 
    }
    
    /** Cek apakah sewa helm
     * @return true jika sewa helm **/
    public boolean isSewaHelm() {
        return sewaHelm;
    }
    
    /**
     * OVERRIDE method hitungBiaya()
     * Jika sewa helm, tambahkan biaya Rp 10.000 per hari
     * @return total biaya (sewa motor + helm jika ada)
     */
    @Override
    public int hitungBiaya() {
        // Hitung biaya helm: Rp 10.000 per hari jika sewa helm
        int biayaHelm = sewaHelm ? (lamaSewa * 10000) : 0;
        
        // Total = (tarif motor x lama sewa) + biaya helm
        return (tarifPerHari * lamaSewa) + biayaHelm;
    }
}

// CLASS TURUNAN: SEWA MOBIL
//Class untuk sewa mobil biasa
class SewaMobil extends SewaKendaraan {
    
    //CONSTRUCTOR
    public SewaMobil() {
        this.namaKendaraan = "Mobil";
        this.tarifPerHari = 150000;  // Rp 150.000 per hari
    }
}

// CLASS TURUNAN: SEWA MOBIL SPORT
// Mewarisi dari SewaMobil (bukan SewaKendaraan)
//Class untuk sewa mobil sport (Punya biaya tambahan premium Rp 200.000)
class SewaMobilSport extends SewaMobil {
    
    //CONSTRUCTOR
    public SewaMobilSport() {
        this.namaKendaraan = "Mobil Sport";
        this.tarifPerHari = 300000;  // Rp 300.000 per hari
    }
    
    /**
     * OVERRIDE: Mobil sport ada biaya premium Rp 200.000
     * Biaya ini bisa untuk asuransi premium, bensin, dll 
     * @return total biaya (sewa mobil sport + premium)
     */
    @Override
    public int hitungBiaya() {
        // Panggil method parent (SewaMobil) dulu
        // Lalu tambahkan biaya premium
        return super.hitungBiaya() + 200000;
    }
}

// CLASS TURUNAN: SEWA SEPEDA
//Class untuk sewa sepeda
class SewaSepeda extends SewaKendaraan {
    
    //CONSTRUCTOR
    public SewaSepeda() {
        this.namaKendaraan = "Sepeda";
        this.tarifPerHari = 30000;  // Rp 30.000 per hari
    } 
}
