package ui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import models.User;
import services.FileService;

/**
 * Giriş ve Kayıt Ekranı
 */
public class LoginScreen {
    
    private Stage stage;
    private FileService fileService;
    
    public LoginScreen(Stage stage) {
        this.stage = stage;
        this.fileService = new FileService();
    }
    
    public Scene createScene() {
        // Ana konteyner
        VBox mainContainer = new VBox(20);
        mainContainer.setAlignment(Pos.CENTER);
        mainContainer.setPadding(new Insets(40));
        mainContainer.setStyle("-fx-background-color: linear-gradient(to bottom, #667eea, #764ba2);");
        
        // Başlık
        Label titleLabel = new Label("📦 Ürün Yönetim Sistemi");
        titleLabel.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-text-fill: white;");
        
        Label subtitleLabel = new Label("Veri Yapıları ile Ürün Takibi");
        subtitleLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: #e0e0e0;");
        
        // TabPane (Giriş / Kayıt)
        TabPane tabPane = new TabPane();
        tabPane.setMaxWidth(400);
        tabPane.setStyle("-fx-background-color: white; -fx-background-radius: 10;");
        
        // Giriş Tab
        Tab loginTab = new Tab("Giriş Yap");
        loginTab.setClosable(false);
        loginTab.setContent(createLoginPane());
        
        // Kayıt Tab
        Tab registerTab = new Tab("Kayıt Ol");
        registerTab.setClosable(false);
        registerTab.setContent(createRegisterPane());
        
        tabPane.getTabs().addAll(loginTab, registerTab);
        
        mainContainer.getChildren().addAll(titleLabel, subtitleLabel, tabPane);
        
        return new Scene(mainContainer, 500, 500);
    }
    
    private VBox createLoginPane() {
        VBox pane = new VBox(15);
        pane.setPadding(new Insets(30));
        pane.setAlignment(Pos.CENTER);
        
        TextField usernameField = new TextField();
        usernameField.setPromptText("Kullanıcı Adı");
        usernameField.setMaxWidth(250);
        usernameField.setStyle("-fx-padding: 10; -fx-font-size: 14px;");
        
        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Şifre");
        passwordField.setMaxWidth(250);
        passwordField.setStyle("-fx-padding: 10; -fx-font-size: 14px;");
        
        Label errorLabel = new Label();
        errorLabel.setStyle("-fx-text-fill: red; -fx-font-size: 12px;");
        
        Button loginButton = new Button("Giriş Yap");
        loginButton.setStyle("-fx-background-color: #667eea; -fx-text-fill: white; -fx-font-size: 14px; " +
                            "-fx-padding: 10 40; -fx-cursor: hand;");
        
        loginButton.setOnAction(e -> {
            String username = usernameField.getText().trim();
            String password = passwordField.getText().trim();
            
            if (username.isEmpty() || password.isEmpty()) {
                errorLabel.setText("Lütfen tüm alanları doldurun!");
                return;
            }
            
            User user = fileService.login(username, password);
            if (user != null) {
                // Giriş başarılı - Ana ekrana geç
                MainScreen mainScreen = new MainScreen(stage, user);
                stage.setScene(mainScreen.createScene());
            } else {
                errorLabel.setText("Kullanıcı adı veya şifre hatalı!");
            }
        });
        
        pane.getChildren().addAll(
            new Label("Hoş Geldiniz") {{ setStyle("-fx-font-size: 18px; -fx-font-weight: bold;"); }},
            usernameField,
            passwordField,
            errorLabel,
            loginButton
        );
        
        return pane;
    }
    
    private VBox createRegisterPane() {
        VBox pane = new VBox(15);
        pane.setPadding(new Insets(30));
        pane.setAlignment(Pos.CENTER);
        
        TextField usernameField = new TextField();
        usernameField.setPromptText("Kullanıcı Adı");
        usernameField.setMaxWidth(250);
        usernameField.setStyle("-fx-padding: 10; -fx-font-size: 14px;");
        
        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Şifre");
        passwordField.setMaxWidth(250);
        passwordField.setStyle("-fx-padding: 10; -fx-font-size: 14px;");
        
        PasswordField confirmPasswordField = new PasswordField();
        confirmPasswordField.setPromptText("Şifre Tekrar");
        confirmPasswordField.setMaxWidth(250);
        confirmPasswordField.setStyle("-fx-padding: 10; -fx-font-size: 14px;");
        
        Label messageLabel = new Label();
        messageLabel.setStyle("-fx-font-size: 12px;");
        
        Button registerButton = new Button("Kayıt Ol");
        registerButton.setStyle("-fx-background-color: #764ba2; -fx-text-fill: white; -fx-font-size: 14px; " +
                               "-fx-padding: 10 40; -fx-cursor: hand;");
        
        registerButton.setOnAction(e -> {
            String username = usernameField.getText().trim();
            String password = passwordField.getText().trim();
            String confirmPassword = confirmPasswordField.getText().trim();
            
            if (username.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
                messageLabel.setStyle("-fx-text-fill: red; -fx-font-size: 12px;");
                messageLabel.setText("Lütfen tüm alanları doldurun!");
                return;
            }
            
            if (!password.equals(confirmPassword)) {
                messageLabel.setStyle("-fx-text-fill: red; -fx-font-size: 12px;");
                messageLabel.setText("Şifreler eşleşmiyor!");
                return;
            }
            
            if (fileService.usernameExists(username)) {
                messageLabel.setStyle("-fx-text-fill: red; -fx-font-size: 12px;");
                messageLabel.setText("Bu kullanıcı adı zaten kullanılıyor!");
                return;
            }
            
            // Yeni kullanıcı oluştur
            User newUser = new User(fileService.generateUserId(), username, password);
            fileService.addUser(newUser);
            
            messageLabel.setStyle("-fx-text-fill: green; -fx-font-size: 12px;");
            messageLabel.setText("Kayıt başarılı! Giriş yapabilirsiniz.");
            
            // Alanları temizle
            usernameField.clear();
            passwordField.clear();
            confirmPasswordField.clear();
        });
        
        pane.getChildren().addAll(
            new Label("Yeni Hesap Oluştur") {{ setStyle("-fx-font-size: 18px; -fx-font-weight: bold;"); }},
            usernameField,
            passwordField,
            confirmPasswordField,
            messageLabel,
            registerButton
        );
        
        return pane;
    }
}
