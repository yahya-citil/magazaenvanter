package ui;

import javafx.application.Application;
import javafx.stage.Stage;

/**
 * JavaFX Ana Uygulama Sınıfı
 */
public class MainApp extends Application {
    
    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Ürün Yönetim Sistemi - Veri Yapıları");
        
        // Giriş ekranını göster
        LoginScreen loginScreen = new LoginScreen(primaryStage);
        primaryStage.setScene(loginScreen.createScene());
        
        primaryStage.setMinWidth(500);
        primaryStage.setMinHeight(500);
        primaryStage.show();
    }
    
    public static void main(String[] args) {
        launch(args);
    }
}
