/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sewakendaraan; 

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Modality;
import javafx.stage.Stage;

//DIALOG untuk edit transaksi
public class EditTransaksiDialog extends Stage {
    
    private TransaksiModel transaksi;
    private ComboBox<String> comboKendaraan;
    private Spinner<Integer> spinnerLamaSewa;
    private CheckBox checkBoxHelm;
    
    //Constructor
    public EditTransaksiDialog(TransaksiModel transaksi) {
        this.transaksi = transaksi;
        
        // Konfigurasi stage
        setTitle("✏️ Edit Transaksi #" + transaksi.getIdTransaksi());
        initModality(Modality.APPLICATION_MODAL);
        setWidth(500);
        setHeight(400);
        setResizable(false);
        
        // Buat UI
        VBox root = createUI();
        
        // Set scene
        Scene scene = new Scene(root);
        setScene(scene);
    }
    
    //Membuat UI dialog
    private VBox createUI() {
        VBox root = new VBox(15);
        root.setPadding(new Insets(20));
        root.setStyle("-fx-background-color: #ECF0F1;");
        
        // ===== HEADER =====
        Label titleLabel = new Label("✏️ EDIT TRANSAKSI");
        titleLabel.setFont(Font.font("Cooper Black", FontWeight.BOLD, 18));
        titleLabel.setStyle("-fx-text-fill: #2C3E50;");
        
        // ===== FORM PANEL =====
        VBox formPanel = new VBox(15);
        formPanel.setPadding(new Insets(20));
        formPanel.setStyle(
            "-fx-background-color: white;" +
            "-fx-border-color: #BDC3C7;" +
            "-fx-border-width: 2;" +
            "-fx-border-radius: 5;" +
            "-fx-background-radius: 5;"
        );
        
        // Pilih Kendaraan
        Label lblKendaraan = new Label("Jenis Kendaraan:");
        lblKendaraan.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        
        comboKendaraan = new ComboBox<>();
        comboKendaraan.getItems().addAll("Motor", "Mobil", "Mobil Sport", "Sepeda");
        comboKendaraan.setValue(transaksi.getNamaKendaraan());
        comboKendaraan.setMaxWidth(Double.MAX_VALUE);
        comboKendaraan.setOnAction(e -> updateHelm());
        
        // Checkbox Helm
        checkBoxHelm = new CheckBox("Sewa Helm? (+Rp 10.000/hari)");
        checkBoxHelm.setFont(Font.font("Arial", 13));
        checkBoxHelm.setSelected(transaksi.isSewaHelm());
        checkBoxHelm.setVisible("Motor".equals(transaksi.getNamaKendaraan()));
        
        // Lama Sewa
        Label lblLamaSewa = new Label("Lama Sewa (hari):");
        lblLamaSewa.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        
        spinnerLamaSewa = new Spinner<>(1, 365, transaksi.getLamaSewa());
        spinnerLamaSewa.setEditable(false);
        spinnerLamaSewa.setMaxWidth(Double.MAX_VALUE);
        
        formPanel.getChildren().addAll(
            lblKendaraan, comboKendaraan,
            checkBoxHelm,
            lblLamaSewa, spinnerLamaSewa
        );
        
        // ===== BUTTON PANEL =====
        HBox buttonPanel = new HBox(10);
        buttonPanel.setAlignment(Pos.CENTER);
        
        Button btnSimpan = new Button("💾 Simpan");
        btnSimpan.setPrefSize(120, 40);
        btnSimpan.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        btnSimpan.setStyle(
            "-fx-background-color: #27AE60;" +
            "-fx-text-fill: white;" +
            "-fx-cursor: hand;"
        );
        btnSimpan.setOnAction(e -> simpanPerubahan());
        
        Button btnBatal = new Button("❌ Batal");
        btnBatal.setPrefSize(120, 40);
        btnBatal.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        btnBatal.setStyle(
            "-fx-background-color: #95A5A6;" +
            "-fx-text-fill: white;" +
            "-fx-cursor: hand;"
        );
        btnBatal.setOnAction(e -> close());
        
        buttonPanel.getChildren().addAll(btnSimpan, btnBatal);
        
        root.getChildren().addAll(titleLabel, formPanel, buttonPanel);
        
        return root;
    }
    
    //Update visibility checkbox helm
    private void updateHelm() {
        String jenis = comboKendaraan.getValue();
        checkBoxHelm.setVisible("Motor".equals(jenis));
    }
    
    //Simpan perubahan
    private void simpanPerubahan() {
        try {
            // Ambil data baru dari form
            String jenisKendaraan = comboKendaraan.getValue();
            int lamaSewa = spinnerLamaSewa.getValue();
            boolean sewaHelm = checkBoxHelm.isSelected() && "Motor".equals(jenisKendaraan);
            
            // Tentukan tarif berdasarkan jenis kendaraan
            double tarifPerHari = 0;
            switch (jenisKendaraan) {
                case "Motor":
                    tarifPerHari = 50000;
                    break;
                case "Mobil":
                    tarifPerHari = 150000;
                    break;
                case "Mobil Sport":
                    tarifPerHari = 300000;
                    break;
                case "Sepeda":
                    tarifPerHari = 30000;
                    break;
            }
            
            // Hitung ulang biaya
            double biayaHelm = sewaHelm ? (lamaSewa * 10000) : 0;
            double totalBayar = (tarifPerHari * lamaSewa) + biayaHelm;
            
            // Tambahan biaya premium untuk Mobil Sport
            if ("Mobil Sport".equals(jenisKendaraan)) {
                totalBayar += 200000;
            }
            
            // Update object transaksi
            transaksi.setNamaKendaraan(jenisKendaraan);
            transaksi.setLamaSewa(lamaSewa);
            transaksi.setSewaHelm(sewaHelm);
            transaksi.setTarifPerHari(tarifPerHari);
            transaksi.setBiayaHelm(biayaHelm);
            transaksi.setTotalBayar(totalBayar);
            
            // Update ke database
            boolean berhasil = TransaksiDAO.updateTransaksi(transaksi);
            
            if (berhasil) {
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Sukses");
                alert.setHeaderText(null);
                alert.setContentText("✅ Transaksi berhasil diupdate!");
                alert.showAndWait();
                
                close();
            } else {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText(null);
                alert.setContentText("❌ Gagal mengupdate transaksi!");
                alert.showAndWait();
            }
            
        } catch (Exception ex) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText("❌ Error: " + ex.getMessage());
            alert.showAndWait();
        }
    }
}
