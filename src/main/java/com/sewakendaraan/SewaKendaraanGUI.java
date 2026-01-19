/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sewakendaraan; 

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;

/**
 * GUI UTAMA Aplikasi Sewa Kendaraan menggunakan JavaFX
 * Class ini berisi semua komponen visual (tampilan) aplikasi:
 * - Form input (ComboBox, Spinner, CheckBox)
 * - Tombol aksi (Hitung, Reset, Riwayat)
 * - Area tampilan struk 
 */
public class SewaKendaraanGUI extends Application {
    
    // ========================================
    // DEKLARASI KOMPONEN GUI
    // ========================================
    
    //Dropdown untuk pilih jenis kendaraan
    private ComboBox<String> comboKendaraan;
    
    //Spinner (input angka dengan tombol +/-) untuk lama sewa
    private Spinner<Integer> spinnerLamaSewa;
    
    //CheckBox untuk opsi sewa helm (khusus motor)
    private CheckBox checkBoxHelm;
    
    //Tombol-tombol aksi
    private Button btnHitung, btnReset, btnRiwayat;
    
    //Area teks untuk menampilkan struk 
    private TextArea textAreaStruk;
    
    //Label untuk info tarif 
    private Label lblTarifInfo;
    
    // DATA COLLECTION (untuk riwayat)
    //ArrayList untuk menyimpan semua transaksi 
    private ArrayList<String> riwayatTransaksi = new ArrayList<>();
    
    //HashSet untuk menyimpan jenis kendaraan yang pernah disewa (tanpa duplikat) 
    private HashSet<String> jenisPernahDisewa = new HashSet<>();
    
    // FORMAT MATA UANG
    //Format untuk tampilkan angka dalam format Rupiah 
    private NumberFormat rupiahFormat = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));
    
    // ========================================
    // METHOD START (Entry Point JavaFX)
    // ========================================
    
    /** Method start() dipanggil otomatis saat aplikasi JavaFX dijalankan
     * Di sini kita buat semua komponen GUI dan tampilkan window **/
    @Override
    public void start(Stage primaryStage) {
        
        // ===== CONTAINER UTAMA (BorderPane) =====
        BorderPane root = new BorderPane();
        
        // UBAH WARNA BACKGROUND UTAMA DI SINI
        root.setStyle("-fx-background-color: #FFC0CB;"); // pink
        
        // ===== BAGIAN ATAS: HEADER =====
        VBox header = createHeader();
        root.setTop(header);
        
        // ===== BAGIAN TENGAH: FORM INPUT =====
        VBox formPanel = createFormPanel();
        root.setCenter(formPanel);
        
        // ===== BAGIAN BAWAH: TOMBOL AKSI =====
        HBox buttonPanel = createButtonPanel();
        root.setBottom(buttonPanel);
        
        // ===== BUAT SCENE (Layar) =====
        Scene scene = new Scene(root, 600, 700);
        
        // ===== KONFIGURASI STAGE (Window) =====
        primaryStage.setTitle("🚗 Sistem Sewa Kendaraan");  // Judul window
        primaryStage.setScene(scene);          // Set scene ke window
        primaryStage.setResizable(false);      // Tidak bisa di-resize
        primaryStage.show();                   // Tampilkan window
    }
    
    // ========================================
    // METHOD: CREATE HEADER
    // ========================================
    
    // Membuat header (bagian atas) dengan judul aplikasi
    private VBox createHeader() {
        VBox header = new VBox();
        header.setAlignment(Pos.CENTER);
        header.setPadding(new Insets(20));
        
        // UBAH WARNA BACKGROUND HEADER DI SINI
        header.setStyle("-fx-background-color: #FFC0CB;"); // pink
        
        Label title = new Label("🚗 SISTEM SEWA KENDARAAN 🏍️");
        
        // UBAH FONT & WARNA TEKS JUDUL DI SINI
        title.setFont(Font.font("Cooper Black", FontWeight.BOLD, 24));
        title.setTextFill(Color.WHITE);
        
        header.getChildren().add(title);
        return header;
    }
    
    // ========================================
    // METHOD: CREATE FORM PANEL
    // ========================================
    
    // Membuat panel form input dengan semua komponen
    private VBox createFormPanel() {
        // Buat container vertikal dengan jarak 15px antar komponen
        VBox formPanel = new VBox(15);
        formPanel.setPadding(new Insets(20));
        formPanel.setAlignment(Pos.TOP_LEFT);
        
        // UBAH WARNA & BORDER FORM DI SINI
        formPanel.setStyle(
            "-fx-background-color: #242E4F;" +  //latar navy 
            "-fx-border-color: #BDC3C7;" +    //garis pinggir 
            "-fx-border-width: 2;" +          //ketebalan garis
            "-fx-border-radius: 5;" +         //lengkungan garis 
            "-fx-background-radius: 5;"       //lengkungan latar belakang
        );
        
        // 1. LABEL & COMBOBOX PILIH KENDARAAN 
        Label lblKendaraan = new Label("Pilih Jenis Kendaraan:"); 
        lblKendaraan.setFont(Font.font("Cooper Black", FontWeight.BOLD, 14)); // UBAH FONT LABEL DI SINI 
        lblKendaraan.setTextFill(Color.web("#FAFAFA"));
        
        comboKendaraan = new ComboBox<>();
        comboKendaraan.getItems().addAll("Motor", "Mobil", "Mobil Sport", "Sepeda");
        comboKendaraan.setValue("Motor");
        comboKendaraan.setMaxWidth(Double.MAX_VALUE);
        
        // Event: Update info tarif saat pilihan berubah
        comboKendaraan.setOnAction(e -> updateTarifInfo());
        
        // 2. LABEL INFO TARIF 
        lblTarifInfo = new Label();
        
        //UBAH FONT & WARNA INFO TARIF DI SINI
        lblTarifInfo.setFont(Font.font("Arial", FontWeight.NORMAL, 12));
        lblTarifInfo.setStyle("-fx-text-fill: #FAFAFA;"); // putih 
        
        //3. CHECKBOX SEWA HELM 
        checkBoxHelm = new CheckBox("Sewa Helm? (+Rp 10.000/hari)");
        checkBoxHelm.setFont(Font.font("Arial", 13)); 
        checkBoxHelm.setTextFill(Color.web("#FAFAFA"));
        
        // 4. LABEL & SPINNER LAMA SEWA 
        Label lblLamaSewa = new Label("Lama Sewa (hari):");
        lblLamaSewa.setFont(Font.font("Cooper Black", FontWeight.BOLD, 14));
        lblLamaSewa.setTextFill(Color.web("#FAFAFA"));
        
        spinnerLamaSewa = new Spinner<>(1, 365, 1);
        spinnerLamaSewa.setEditable(false);
        spinnerLamaSewa.setMaxWidth(Double.MAX_VALUE);
        
        // 5. LABEL & TEXTAREA STRUK
        Label lblStruk = new Label("📄 Struk Pembayaran:");
        lblStruk.setFont(Font.font("Cooper Black", FontWeight.BOLD, 14)); 
        lblStruk.setTextFill(Color.web("#FAFAFA"));
        
        textAreaStruk = new TextArea();
        textAreaStruk.setEditable(false);
        textAreaStruk.setPrefRowCount(12);
        
        // UBAH FONT & WARNA STRUK DI SINI
        textAreaStruk.setFont(Font.font("Monospaced", 12));
        textAreaStruk.setStyle(
            "-fx-control-inner-background: #FFF8DC;" + // cream 
            "-fx-border-color: #BDC3C7;" +
            "-fx-border-width: 1;"
        );
        
        //TAMBAHKAN SEMUA KOMPONEN KE FORM
        formPanel.getChildren().addAll(
            lblKendaraan, comboKendaraan,
            lblTarifInfo,
            checkBoxHelm,
            lblLamaSewa, spinnerLamaSewa,
            lblStruk, textAreaStruk
        );
        
        // Update info tarif pertama kali
        updateTarifInfo();
        
        return formPanel;
    } 
    
    // ========================================
    // METHOD: CREATE BUTTON PANEL
    // ========================================
    
    /**
 * Membuat panel dengan tombol-tombol aksi
 */
private HBox createButtonPanel() {
    HBox buttonPanel = new HBox(10);
    buttonPanel.setPadding(new Insets(15));
    buttonPanel.setAlignment(Pos.CENTER);
    
    // ===== TOMBOL HITUNG =====
    btnHitung = new Button("💰 Hitung Biaya");
    btnHitung.setPrefSize(130, 40);
    btnHitung.setFont(Font.font("Arial", FontWeight.BOLD, 13));
    btnHitung.setStyle(
        "-fx-background-color: #399E64;" +
        "-fx-text-fill: white;" +
        "-fx-cursor: hand;"
    );
    btnHitung.setOnAction(e -> hitungBiaya());
    
    // ===== TOMBOL RESET =====
    btnReset = new Button("🔄 Reset");
    btnReset.setPrefSize(100, 40);
    btnReset.setFont(Font.font("Arial", FontWeight.BOLD, 13));
    btnReset.setStyle(
        "-fx-background-color: #9C1E11;" +
        "-fx-text-fill: white;" +
        "-fx-cursor: hand;"
    );
    btnReset.setOnAction(e -> resetForm());
    
    // ===== TOMBOL RIWAYAT (LAMA - dari ArrayList) =====
    btnRiwayat = new Button("📋 Riwayat");
    btnRiwayat.setPrefSize(100, 40);
    btnRiwayat.setFont(Font.font("Arial", FontWeight.BOLD, 13));
    btnRiwayat.setStyle(
        "-fx-background-color: #0B3A59;" +
        "-fx-text-fill: white;" +
        "-fx-cursor: hand;"
    );
    btnRiwayat.setOnAction(e -> tampilkanRiwayat());
    
    // ===== TOMBOL RIWAYAT DB (BARU - dari Database) 🆕 =====
    Button btnRiwayatDB = new Button("🗄️ Riwayat DB");
    btnRiwayatDB.setPrefSize(120, 40);
    btnRiwayatDB.setFont(Font.font("Arial", FontWeight.BOLD, 13));
    btnRiwayatDB.setStyle(
        "-fx-background-color: #9B59B6;" +  // Ungu
        "-fx-text-fill: white;" +
        "-fx-cursor: hand;"
    );
    btnRiwayatDB.setOnAction(e -> tampilkanRiwayatDatabase());
    
    buttonPanel.getChildren().addAll(btnHitung, btnReset, btnRiwayat, btnRiwayatDB);
    
    return buttonPanel;
}
   
    // ========================================
    // METHOD: UPDATE TARIF INFO
    // ========================================
    
    //Update label info tarif berdasarkan pilihan kendaraan
    private void updateTarifInfo() {
        String jenis = comboKendaraan.getValue();
        String info = "";
        
        // Tampilkan/sembunyikan checkbox helm (hanya untuk motor)
        checkBoxHelm.setVisible("Motor".equals(jenis));
        
        switch (jenis) {
            case "Motor":
                info = "💵 Tarif: Rp 50.000/hari";
                break;
            case "Mobil":
                info = "💵 Tarif: Rp 150.000/hari";
                break;
            case "Mobil Sport":
                info = "💵 Tarif: Rp 300.000/hari + Biaya Premium Rp 200.000";
                break;
            case "Sepeda":
                info = "💵 Tarif: Rp 30.000/hari";
                break;
        }
        
        lblTarifInfo.setText(info);
    }
    
    // ========================================
    // METHOD: HITUNG BIAYA (LOGIKA UTAMA)
    // ========================================
    
    /* Method untuk menghitung biaya sewa
     * Dipanggil saat tombol "Hitung Biaya" diklik **/

private void hitungBiaya() {
    try {
        String jenis = comboKendaraan.getValue();
        int lamaSewa = spinnerLamaSewa.getValue();
        
        SewaKendaraan sewa;
        
        switch (jenis) {
            case "Motor":
                SewaMotor motor = new SewaMotor();
                motor.setSewaHelm(checkBoxHelm.isSelected());
                sewa = motor;
                break;
            case "Mobil":
                sewa = new SewaMobil();
                break;
            case "Mobil Sport":
                sewa = new SewaMobilSport();
                break;
            case "Sepeda":
                sewa = new SewaSepeda();
                break;
            default:
                throw new IllegalArgumentException("Pilihan tidak valid!");
        }
        
        sewa.setLamaSewa(lamaSewa);
        int totalBiaya = sewa.hitungBiaya();
        
        tampilkanStruk(sewa, totalBiaya);
        
        // ========================================
        // TAMBAHKAN KODE INI: SIMPAN KE DATABASE
        // ========================================
        boolean berhasilSimpan = TransaksiDAO.simpanTransaksi(sewa, totalBiaya);
        
        if (berhasilSimpan) {
            System.out.println("✅ Data tersimpan di database!");
        } else {
            System.out.println("⚠️ Data tidak tersimpan, tapi transaksi tetap jalan.");
        }
        // ========================================
        
        // Simpan ke riwayat (ArrayList tetap ada)
        String transaksi = jenis + " - " + lamaSewa + " hari (" + 
                         rupiahFormat.format(totalBiaya) + ")";
        riwayatTransaksi.add(transaksi);
        jenisPernahDisewa.add(jenis);
        
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Sukses");
        alert.setHeaderText(null);
        alert.setContentText("✅ Transaksi berhasil!\nTotal: " + 
                           rupiahFormat.format(totalBiaya));
        alert.showAndWait();
        
    } catch (Exception ex) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText("❌ Error: " + ex.getMessage());
        alert.showAndWait();
    }
}
    
    // ========================================
    // METHOD: TAMPILKAN STRUK
    // ========================================
    
    //Menampilkan struk pembayaran di TextArea 
    private void tampilkanStruk(SewaKendaraan sewa, int totalBiaya) {
        StringBuilder struk = new StringBuilder();
        
        struk.append("╔════════════════════════════════════════╗\n");
        struk.append("║        STRUK PEMBAYARAN SEWA           ║\n");
        struk.append("╠════════════════════════════════════════╣\n");
        struk.append(String.format("║ Kendaraan  : %-25s ║\n", sewa.getNamaKendaraan()));
        struk.append(String.format("║ Lama Sewa  : %-25s ║\n", sewa.getLamaSewa() + " hari"));
        struk.append(String.format("║ Tarif/Hari : %-25s ║\n", 
            rupiahFormat.format(sewa.getTarifPerHari())));
        
        // Jika motor dan sewa helm
        if (sewa instanceof SewaMotor) {
            SewaMotor motor = (SewaMotor) sewa;
            if (motor.isSewaHelm()) {
                struk.append("║ Sewa Helm  : Ya (+Rp 10.000/hari)      ║\n");
            }
        }
        
        // Jika mobil sport
        if (sewa instanceof SewaMobilSport) {
            struk.append("║ Biaya Premium : Rp 200.000             ║\n");
        }
        
        struk.append("╠════════════════════════════════════════╣\n");
        struk.append(String.format("║ TOTAL BAYAR: %-25s ║\n", 
            rupiahFormat.format(totalBiaya)));
        struk.append("╚════════════════════════════════════════╝\n");
        struk.append("\n   Terima kasih telah menggunakan layanan kami!\n");
        
        textAreaStruk.setText(struk.toString());
    }
    
    // ========================================
    // METHOD: RESET FORM
    // ========================================
    
    //Reset form ke kondisi awal
    private void resetForm() {
        comboKendaraan.setValue("Motor");
        spinnerLamaSewa.getValueFactory().setValue(1);
        checkBoxHelm.setSelected(false);
        textAreaStruk.setText("");
        updateTarifInfo();
    }
    
    // ========================================
    // METHOD: TAMPILKAN RIWAYAT
    // ========================================
    
    //Menampilkan riwayat transaksi dalam Alert dialog
    private void tampilkanRiwayat() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Riwayat Transaksi");
        alert.setHeaderText("📋 Riwayat Transaksi Anda");
        
        StringBuilder content = new StringBuilder();
        
        // ===== DAFTAR TRANSAKSI =====
        content.append("═══════════════════════════════════════════\n");
        content.append("  DAFTAR TRANSAKSI\n");
        content.append("═══════════════════════════════════════════\n\n");
        
        if (riwayatTransaksi.isEmpty()) {
            content.append("  Belum ada transaksi.\n");
        } else {
            for (int i = 0; i < riwayatTransaksi.size(); i++) {
                content.append(String.format("%2d. %s\n", (i + 1), riwayatTransaksi.get(i)));
            }
            
        }
        
        // ===== JENIS KENDARAAN YANG PERNAH DISEWA =====
        content.append("\n═══════════════════════════════════════════\n");
        content.append("  JENIS KENDARAAN YANG PERNAH DISEWA\n");
        content.append("═══════════════════════════════════════════\n\n");
        
        if (jenisPernahDisewa.isEmpty()) {
            content.append("  Belum ada jenis yang disewa.\n");
        } else {
            for (String jenis : jenisPernahDisewa) {
                content.append("  • " + jenis + "\n");
            }
        }
        
        // Buat TextArea untuk konten riwayat
        TextArea textArea = new TextArea(content.toString());
        textArea.setEditable(false);
        textArea.setWrapText(true);
        textArea.setFont(Font.font("Monospaced", 12));
        textArea.setPrefSize(450, 350);
        
        alert.getDialogPane().setContent(textArea);
        alert.showAndWait();
    }
/**
 * 🆕 Tampilkan riwayat dari database
 */
private void tampilkanRiwayatDatabase() {
    RiwayatDatabaseDialog dialog = new RiwayatDatabaseDialog();
    dialog.show();
} 
}  
