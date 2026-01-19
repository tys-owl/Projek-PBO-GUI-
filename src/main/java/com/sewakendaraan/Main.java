/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sewakendaraan;

import javafx.application.Application;
import javafx.stage.Stage;

/** CLASS UTAMA untuk menjalankan aplikasi JavaFX 
 * Class ini HARUS extends Application (syarat JavaFX), Method start() akan otomatis dipanggil saat aplikasi jalan **/
public class Main extends Application {
    
    /** Method start() - Entry point JavaFX
     * Method ini otomatis dipanggil oleh JavaFX runtime, Window utama aplikasi **/
    @Override
    public void start(Stage primaryStage) {
        // Buat object GUI dan jalankan
        SewaKendaraanGUI gui = new SewaKendaraanGUI();
        gui.start(primaryStage);
    }
    
    /** Method main() - Titik awal program
     * Ini method yang pertama kali dipanggil saat aplikasi dijalankan
     * args - arguments dari command line
     */
    public static void main(String[] args) {
        // Launch aplikasi JavaFX
        // Method ini akan memanggil start() secara otomatis
        launch(args);
    }
}
 