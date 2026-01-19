/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sewakendaraan;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

/**
 * DIALOG untuk menampilkan riwayat transaksi dari database
 * Dengan fitur HAPUS dan EDIT
 */
public class RiwayatDatabaseDialog extends Stage {
    
    private TableView<TransaksiModel> tableView;
    private ObservableList<TransaksiModel> dataTransaksi;
    private NumberFormat rupiahFormat = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));
    
    
    //Constructor
    public RiwayatDatabaseDialog() {
        // Konfigurasi stage
        setTitle("🗄️ Riwayat Transaksi Database");
        initModality(Modality.APPLICATION_MODAL);
        setWidth(900);
        setHeight(600);
        setResizable(false);
        
        // Buat UI
        VBox root = createUI();
        
        // Set scene
        Scene scene = new Scene(root);
        setScene(scene);
        
        // Load data dari database
        loadDataFromDatabase();
    }
    
    // Membuat UI dialog
    private VBox createUI() {
        VBox root = new VBox(15);
        root.setPadding(new Insets(20));
        root.setStyle("-fx-background-color: #FFC0CB;");
        
        // ===== HEADER =====
        Label titleLabel = new Label("🗄️ RIWAYAT TRANSAKSI DATABASE");
        titleLabel.setFont(Font.font("Cooper Black", FontWeight.BOLD, 20));
        titleLabel.setStyle("-fx-text-fill: #FCFFFF;");
        
        // ===== TABLE VIEW =====
        tableView = createTableView();
        
        // ===== INFO PANEL =====
        HBox infoPanel = createInfoPanel();
        
        // ===== BUTTON PANEL =====
        HBox buttonPanel = createButtonPanel();
        
        root.getChildren().addAll(titleLabel, tableView, infoPanel, buttonPanel);
        
        return root;
    }
    
    //Membuat TableView
    @SuppressWarnings("unchecked")
    private TableView<TransaksiModel> createTableView() {
        TableView<TransaksiModel> table = new TableView<>();
        table.setPrefHeight(350);
        
        // Kolom ID
        TableColumn<TransaksiModel, Integer> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(new PropertyValueFactory<>("idTransaksi"));
        colId.setPrefWidth(50);
        
        // Kolom Kendaraan
        TableColumn<TransaksiModel, String> colKendaraan = new TableColumn<>("Kendaraan");
        colKendaraan.setCellValueFactory(new PropertyValueFactory<>("namaKendaraan"));
        colKendaraan.setPrefWidth(120);
        
        // Kolom Lama Sewa
        TableColumn<TransaksiModel, Integer> colLamaSewa = new TableColumn<>("Lama Sewa");
        colLamaSewa.setCellValueFactory(new PropertyValueFactory<>("lamaSewa"));
        colLamaSewa.setPrefWidth(90);
        
        // Kolom Helm
        TableColumn<TransaksiModel, Boolean> colHelm = new TableColumn<>("Helm");
        colHelm.setCellValueFactory(new PropertyValueFactory<>("sewaHelm"));
        colHelm.setPrefWidth(60);
        
        // Custom cell untuk boolean (Ya/Tidak)
        colHelm.setCellFactory(column -> new TableCell<TransaksiModel, Boolean>() {
            @Override
            protected void updateItem(Boolean item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                } else {
                    setText(item ? "✅ Ya" : "❌ Tidak");
                }
            }
        });
        
        // Kolom Tarif
        TableColumn<TransaksiModel, Double> colTarif = new TableColumn<>("Tarif/Hari");
        colTarif.setCellValueFactory(new PropertyValueFactory<>("tarifPerHari"));
        colTarif.setPrefWidth(120);
        
        // Format Rupiah
        colTarif.setCellFactory(column -> new TableCell<TransaksiModel, Double>() {
            @Override
            protected void updateItem(Double item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                } else {
                    setText(rupiahFormat.format(item));
                }
            }
        });
        
        // Kolom Total
        TableColumn<TransaksiModel, Double> colTotal = new TableColumn<>("Total Bayar");
        colTotal.setCellValueFactory(new PropertyValueFactory<>("totalBayar"));
        colTotal.setPrefWidth(130);
        
        // Format Rupiah
        colTotal.setCellFactory(column -> new TableCell<TransaksiModel, Double>() {
            @Override
            protected void updateItem(Double item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                } else {
                    setText(rupiahFormat.format(item));
                }
            }
        });
        
        // Kolom Tanggal
        TableColumn<TransaksiModel, String> colTanggal = new TableColumn<>("Tanggal");
        colTanggal.setCellValueFactory(new PropertyValueFactory<>("tanggalTransaksi"));
        colTanggal.setPrefWidth(180);
        
        table.getColumns().addAll(colId, colKendaraan, colLamaSewa, colHelm, 
                                  colTarif, colTotal, colTanggal);
        
        return table;
    }
    
    //Membuat info panel (jumlah transaksi & total pendapatan)
    private HBox createInfoPanel() {
        HBox panel = new HBox(30);
        panel.setAlignment(Pos.CENTER);
        panel.setPadding(new Insets(10));
        panel.setStyle(
            "-fx-background-color: white;" +
            "-fx-border-color: #BDC3C7;" +
            "-fx-border-width: 2;" +
            "-fx-border-radius: 5;" +
            "-fx-background-radius: 5;"
        );
        
        // Label jumlah transaksi
        Label lblJumlah = new Label("📊 Jumlah Transaksi: " + TransaksiDAO.hitungJumlahTransaksi());
        lblJumlah.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        
        // Label total pendapatan
        double totalPendapatan = TransaksiDAO.hitungTotalPendapatan();
        Label lblTotal = new Label("💰 Total Pendapatan: " + rupiahFormat.format(totalPendapatan));
        lblTotal.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        lblTotal.setStyle("-fx-text-fill: #27AE60;");
        
        panel.getChildren().addAll(lblJumlah, lblTotal);
        
        return panel;
    }
    
    // Membuat button panel
    private HBox createButtonPanel() {
        HBox panel = new HBox(10);
        panel.setAlignment(Pos.CENTER);
        
        // Tombol Refresh
        Button btnRefresh = new Button("🔄 Refresh");
        btnRefresh.setPrefSize(120, 40);
        btnRefresh.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        btnRefresh.setStyle(
            "-fx-background-color: #337382;" +
            "-fx-text-fill: white;" +
            "-fx-cursor: hand;"
        );
        btnRefresh.setOnAction(e -> loadDataFromDatabase());
        
        // Tombol Edit
        Button btnEdit = new Button("✏️ Edit");
        btnEdit.setPrefSize(120, 40);
        btnEdit.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        btnEdit.setStyle(
            "-fx-background-color: #6C4370;" +
            "-fx-text-fill: white;" +
            "-fx-cursor: hand;"
        );
        btnEdit.setOnAction(e -> editTransaksi());
        
        // Tombol Hapus
        Button btnHapus = new Button("🗑️ Hapus");
        btnHapus.setPrefSize(120, 40);
        btnHapus.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        btnHapus.setStyle(
            "-fx-background-color: #A8635B;" +
            "-fx-text-fill: white;" +
            "-fx-cursor: hand;"
        );
        btnHapus.setOnAction(e -> hapusTransaksi());
        
        // Tombol Tutup
        Button btnTutup = new Button("❌ Tutup");
        btnTutup.setPrefSize(120, 40);
        btnTutup.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        btnTutup.setStyle(
            "-fx-background-color: #679171;" +
            "-fx-text-fill: white;" +
            "-fx-cursor: hand;"
        );
        btnTutup.setOnAction(e -> close());
        
        panel.getChildren().addAll(btnRefresh, btnEdit, btnHapus, btnTutup);
        
        return panel;
    }
    
    // Load data dari database
    private void loadDataFromDatabase() {
        List<TransaksiModel> transaksiList = TransaksiDAO.ambilSemuaTransaksi();
        dataTransaksi = FXCollections.observableArrayList(transaksiList);
        tableView.setItems(dataTransaksi);
        
        // Update info panel
        System.out.println("✅ Data tabel di-refresh!");
    }
    
    // Hapus transaksi yang dipilih
    private void hapusTransaksi() {
        TransaksiModel selected = tableView.getSelectionModel().getSelectedItem();
        
        if (selected == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Peringatan");
            alert.setHeaderText(null);
            alert.setContentText("⚠️ Pilih transaksi yang ingin dihapus!");
            alert.showAndWait();
            return;
        }
        
        // Konfirmasi hapus
        Alert confirmAlert = new Alert(Alert.AlertType.CONFIRMATION);
        confirmAlert.setTitle("Konfirmasi Hapus");
        confirmAlert.setHeaderText("Hapus Transaksi #" + selected.getIdTransaksi() + "?");
        confirmAlert.setContentText("Transaksi: " + selected.getNamaKendaraan() + 
                                    " - " + selected.getLamaSewa() + " hari\n" +
                                    "Total: " + rupiahFormat.format(selected.getTotalBayar()) + 
                                    "\n\nData yang dihapus tidak bisa dikembalikan!");
        
        Optional<ButtonType> result = confirmAlert.showAndWait();
        
        if (result.isPresent() && result.get() == ButtonType.OK) {
            boolean berhasil = TransaksiDAO.hapusTransaksi(selected.getIdTransaksi());
            
            if (berhasil) {
                Alert successAlert = new Alert(Alert.AlertType.INFORMATION);
                successAlert.setTitle("Sukses");
                successAlert.setHeaderText(null);
                successAlert.setContentText("✅ Transaksi berhasil dihapus!");
                successAlert.showAndWait();
                
                // Refresh data
                loadDataFromDatabase();
            } else {
                Alert errorAlert = new Alert(Alert.AlertType.ERROR);
                errorAlert.setTitle("Error");
                errorAlert.setHeaderText(null);
                errorAlert.setContentText("❌ Gagal menghapus transaksi!");
                errorAlert.showAndWait();
            }
        }
    }
    
    // Edit transaksi yang dipilih
    private void editTransaksi() {
        TransaksiModel selected = tableView.getSelectionModel().getSelectedItem();
        
        if (selected == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Peringatan");
            alert.setHeaderText(null);
            alert.setContentText("⚠️ Pilih transaksi yang ingin diedit!");
            alert.showAndWait();
            return; 
        } 
        
        // Buka dialog edit
        EditTransaksiDialog dialog = new EditTransaksiDialog(selected);
        dialog.showAndWait();

        // Refresh data setelah edit
        loadDataFromDatabase();
    } 
}