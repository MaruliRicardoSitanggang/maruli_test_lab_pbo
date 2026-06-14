package com.CareVibe;

import com.CareVibe.view.MainWindow;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication // Anotasi wajib agar kelas ini dikenali sebagai backend Spring Boot
public class Main extends Application {

    // Menyimpan konteks Spring Boot agar bisa dimatikan nanti
    private ConfigurableApplicationContext springContext;

    @Override
    public void init() throws Exception {
        // 1. Menjalankan server Spring Boot & H2 Database di latar belakang sebelum UI muncul
        springContext = SpringApplication.run(Main.class);
    }

    @Override
    public void start(Stage primaryStage) {
        // 2. Kode asli JavaFX Anda tetap berjalan seperti biasa
        MainWindow mainLayout = new MainWindow();
        Scene scene = new Scene(mainLayout, 1200, 680);

        // Memuat berkas CSS dari folder resources secara aman
        try {
            String cssPath = getClass().getResource("/style.css").toExternalForm();
            scene.getStylesheets().add(cssPath);
        } catch (Exception e) {
            System.out.println("Berkas style.css belum dimuat di folder resources.");
        }

        primaryStage.setTitle("VibeCare - Aplikasi Kesehatan Mental");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    @Override
    public void stop() throws Exception {
        // 3. Mematikan server Spring Boot dengan aman saat jendela aplikasi disilang (Close)
        if (springContext != null) {
            springContext.close();
        }
    }

    public static void main(String[] args) {
        // Method launch() akan memicu urutan: init() -> start() -> (saat ditutup) -> stop()
        launch(args);
    }
}