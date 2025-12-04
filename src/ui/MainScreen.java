package ui;

import datastructures.*;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import models.Category;
import models.Product;
import models.User;
import services.FileService;
import services.ProductDataStructureService;

import java.util.List;
import java.util.Optional;

/**
 * Ana Uygulama Ekranı
 */
public class MainScreen {
    
    private Stage stage;
    private User currentUser;
    private FileService fileService;
    private ProductDataStructureService dataStructureService;
    
    // UI Bileşenleri
    private ListView<Category> categoryListView;
    private ListView<Product> productListView;
    private TextArea visualizationArea;
    private Label statusLabel;
    private VBox actionButtonsBox;
    private Label structureTypeLabel;
    
    // Mevcut seçili kategori ve veri yapısı
    private Category selectedCategory;
    private CustomStack<Product> currentStack;
    private CustomQueue<Product> currentQueue;
    private CustomLinkedList<Product> currentLinkedList;
    
    public MainScreen(Stage stage, User currentUser) {
        this.stage = stage;
        this.currentUser = currentUser;
        this.fileService = new FileService();
        this.dataStructureService = new ProductDataStructureService();
    }
    
    public Scene createScene() {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: #f5f5f5;");
        
        // Üst menü
        root.setTop(createHeader());
        
        // Sol panel - Kategoriler
        root.setLeft(createCategoryPanel());
        
        // Orta panel - Ürünler
        root.setCenter(createProductPanel());
        
        // Sağ panel - Görselleştirme
        root.setRight(createVisualizationPanel());
        
        // Alt durum çubuğu
        root.setBottom(createStatusBar());
        
        return new Scene(root, 1200, 700);
    }
    
    private HBox createHeader() {
        HBox header = new HBox(20);
        header.setPadding(new Insets(15, 20, 15, 20));
        header.setAlignment(Pos.CENTER_LEFT);
        header.setStyle("-fx-background-color: linear-gradient(to right, #667eea, #764ba2);");
        
        Label titleLabel = new Label("📦 Ürün Yönetim Sistemi");
        titleLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: white;");
        
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        
        Label userLabel = new Label("👤 " + currentUser.getUsername());
        userLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: white;");
        
        Button logoutButton = new Button("Çıkış");
        logoutButton.setStyle("-fx-background-color: rgba(255,255,255,0.2); -fx-text-fill: white; -fx-cursor: hand;");
        logoutButton.setOnAction(e -> {
            LoginScreen loginScreen = new LoginScreen(stage);
            stage.setScene(loginScreen.createScene());
        });
        
        Button manageUsersButton = new Button("Kullanıcılar");
        manageUsersButton.setStyle("-fx-background-color: rgba(255,255,255,0.2); -fx-text-fill: white; -fx-cursor: hand;");
        manageUsersButton.setOnAction(e -> showUserManagement());
        
        header.getChildren().addAll(titleLabel, spacer, userLabel, manageUsersButton, logoutButton);
        
        return header;
    }
    
    private VBox createCategoryPanel() {
        VBox panel = new VBox(10);
        panel.setPadding(new Insets(15));
        panel.setPrefWidth(280);
        panel.setStyle("-fx-background-color: white; -fx-border-color: #e0e0e0; -fx-border-width: 0 1 0 0;");
        
        Label titleLabel = new Label("📁 Kategoriler");
        titleLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");
        
        // Kategori listesi
        categoryListView = new ListView<>();
        categoryListView.setPrefHeight(400);
        VBox.setVgrow(categoryListView, Priority.ALWAYS);
        
        categoryListView.setCellFactory(lv -> new ListCell<Category>() {
            @Override
            protected void updateItem(Category item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                    setGraphic(null);
                } else {
                    String icon = getDataStructureIcon(item.getDataStructureType());
                    setText(icon + " " + item.getName());
                    setStyle("-fx-padding: 8;");
                }
            }
        });
        
        categoryListView.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                selectedCategory = newVal;
                loadProducts();
                updateVisualization();
            }
        });
        
        // Butonlar
        HBox buttonBox = new HBox(10);
        Button addButton = new Button("➕ Ekle");
        Button deleteButton = new Button("🗑️ Sil");
        
        addButton.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-cursor: hand;");
        deleteButton.setStyle("-fx-background-color: #f44336; -fx-text-fill: white; -fx-cursor: hand;");
        
        addButton.setOnAction(e -> showAddCategoryDialog());
        deleteButton.setOnAction(e -> deleteSelectedCategory());
        
        buttonBox.getChildren().addAll(addButton, deleteButton);
        
        panel.getChildren().addAll(titleLabel, categoryListView, buttonBox);
        
        // Kategorileri yükle
        refreshCategories();
        
        return panel;
    }
    
    private VBox createProductPanel() {
        VBox panel = new VBox(10);
        panel.setPadding(new Insets(15));
        panel.setStyle("-fx-background-color: #fafafa;");
        
        Label titleLabel = new Label("📦 Ürünler");
        titleLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");
        
        // Ürün listesi
        productListView = new ListView<>();
        productListView.setPrefHeight(400);
        VBox.setVgrow(productListView, Priority.ALWAYS);
        
        productListView.setCellFactory(lv -> new ListCell<Product>() {
            @Override
            protected void updateItem(Product item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                } else {
                    setText(String.format("📦 %s - %.2f TL (Stok: %d)", 
                        item.getName(), item.getPrice(), item.getQuantity()));
                    setStyle("-fx-padding: 8;");
                }
            }
        });
        
        // Butonlar
        HBox buttonBox = new HBox(10);
        Button addButton = new Button("➕ Ürün Ekle");
        Button deleteButton = new Button("🗑️ Ürün Sil");
        
        addButton.setStyle("-fx-background-color: #2196F3; -fx-text-fill: white; -fx-cursor: hand;");
        deleteButton.setStyle("-fx-background-color: #f44336; -fx-text-fill: white; -fx-cursor: hand;");
        
        addButton.setOnAction(e -> showAddProductDialog());
        deleteButton.setOnAction(e -> deleteSelectedProduct());
        
        buttonBox.getChildren().addAll(addButton, deleteButton);
        
        panel.getChildren().addAll(titleLabel, productListView, buttonBox);
        
        return panel;
    }
    
    private VBox createVisualizationPanel() {
        VBox panel = new VBox(10);
        panel.setPadding(new Insets(15));
        panel.setPrefWidth(350);
        panel.setStyle("-fx-background-color: white; -fx-border-color: #e0e0e0; -fx-border-width: 0 0 0 1;");
        
        Label titleLabel = new Label("🔍 Veri Yapısı Görselleştirme");
        titleLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");
        
        // Veri yapısı tipi etiketi
        structureTypeLabel = new Label("Kategori seçin...");
        structureTypeLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: #666; -fx-padding: 5 0 10 0;");
        
        // Görselleştirme alanı
        visualizationArea = new TextArea();
        visualizationArea.setEditable(false);
        visualizationArea.setStyle("-fx-font-family: 'Consolas', 'Courier New', monospace; -fx-font-size: 12px;");
        visualizationArea.setPrefHeight(250);
        VBox.setVgrow(visualizationArea, Priority.ALWAYS);
        
        // İşlem butonları (kategoriye göre dinamik olarak değişecek)
        Label actionLabel = new Label("İşlemler:");
        actionLabel.setStyle("-fx-font-weight: bold; -fx-padding: 10 0 5 0;");
        
        actionButtonsBox = new VBox(8);
        actionButtonsBox.setStyle("-fx-padding: 5 0 0 0;");
        
        Button refreshButton = new Button("🔄 Yenile");
        refreshButton.setStyle("-fx-background-color: #607D8B; -fx-text-fill: white; -fx-cursor: hand;");
        refreshButton.setMaxWidth(Double.MAX_VALUE);
        refreshButton.setOnAction(e -> {
            loadProducts();
            updateVisualization();
        });
        
        panel.getChildren().addAll(titleLabel, structureTypeLabel, visualizationArea, actionLabel, actionButtonsBox, refreshButton);
        
        return panel;
    }
    
    private HBox createStatusBar() {
        HBox statusBar = new HBox(10);
        statusBar.setPadding(new Insets(10, 20, 10, 20));
        statusBar.setStyle("-fx-background-color: #e0e0e0;");
        
        statusLabel = new Label("Hazır");
        statusLabel.setStyle("-fx-font-size: 12px;");
        
        statusBar.getChildren().add(statusLabel);
        
        return statusBar;
    }
    
    // ==================== YARDIMCI METODLAR ====================
    
    private String getDataStructureIcon(DataStructureType type) {
        switch (type) {
            case STACK: return "📚";
            case QUEUE: return "🔄";
            case LINKED_LIST: return "🔗";
            default: return "📁";
        }
    }
    
    private void refreshCategories() {
        categoryListView.getItems().clear();
        CustomLinkedList<Category> categories = fileService.loadCategories();
        categoryListView.getItems().addAll(categories.tumunuGetir());
    }
    
    private void loadProducts() {
        productListView.getItems().clear();
        if (selectedCategory == null) return;
        
        CustomLinkedList<Product> products = fileService.getProductsByCategory(selectedCategory.getId());
        List<Product> productList = products.tumunuGetir();
        productListView.getItems().addAll(productList);
        
        // Veri yapısına göre yapıları oluştur
        switch (selectedCategory.getDataStructureType()) {
            case STACK:
                currentStack = dataStructureService.createStack(productList);
                currentQueue = null;
                currentLinkedList = null;
                break;
            case QUEUE:
                currentQueue = dataStructureService.createQueue(productList);
                currentStack = null;
                currentLinkedList = null;
                break;
            case LINKED_LIST:
                currentLinkedList = dataStructureService.createLinkedList(productList);
                currentStack = null;
                currentQueue = null;
                break;
        }
        
        // Veri yapısı tipine göre butonları güncelle
        updateActionButtons();
        
        statusLabel.setText("Kategori: " + selectedCategory.getName() + " | " + 
                           productList.size() + " ürün | " + 
                           selectedCategory.getDataStructureType().getDisplayName());
    }
    
    private void updateActionButtons() {
        actionButtonsBox.getChildren().clear();
        
        if (selectedCategory == null) {
            structureTypeLabel.setText("Kategori seçin...");
            return;
        }
        
        DataStructureType type = selectedCategory.getDataStructureType();
        String icon = getDataStructureIcon(type);
        structureTypeLabel.setText(icon + " " + type.getDisplayName());
        
        switch (type) {
            case STACK:
                Button stackRemoveBtn = new Button("📤 Üstten Çıkar (LIFO)");
                stackRemoveBtn.setStyle("-fx-background-color: #E91E63; -fx-text-fill: white; -fx-cursor: hand;");
                stackRemoveBtn.setMaxWidth(Double.MAX_VALUE);
                stackRemoveBtn.setOnAction(e -> {
                    String result = dataStructureService.stackDemoRemove(currentStack);
                    showOperationResult(result);
                });
                
                Label stackInfo = new Label("Son eklenen ilk çıkar");
                stackInfo.setStyle("-fx-text-fill: #888; -fx-font-size: 11px;");
                
                actionButtonsBox.getChildren().addAll(stackRemoveBtn, stackInfo);
                break;
                
            case QUEUE:
                Button queueRemoveBtn = new Button("📤 Baştan Çıkar (FIFO)");
                queueRemoveBtn.setStyle("-fx-background-color: #FF9800; -fx-text-fill: white; -fx-cursor: hand;");
                queueRemoveBtn.setMaxWidth(Double.MAX_VALUE);
                queueRemoveBtn.setOnAction(e -> {
                    String result = dataStructureService.queueDemoRemove(currentQueue);
                    showOperationResult(result);
                });
                
                Label queueInfo = new Label("İlk eklenen ilk çıkar");
                queueInfo.setStyle("-fx-text-fill: #888; -fx-font-size: 11px;");
                
                actionButtonsBox.getChildren().addAll(queueRemoveBtn, queueInfo);
                break;
                
            case LINKED_LIST:
                Button listRemoveHeadBtn = new Button("📤 Baştan Çıkar");
                listRemoveHeadBtn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-cursor: hand;");
                listRemoveHeadBtn.setMaxWidth(Double.MAX_VALUE);
                listRemoveHeadBtn.setOnAction(e -> {
                    String result = dataStructureService.linkedListDemoRemove(currentLinkedList, true);
                    showOperationResult(result);
                });
                
                Button listRemoveTailBtn = new Button("📤 Sondan Çıkar");
                listRemoveTailBtn.setStyle("-fx-background-color: #2196F3; -fx-text-fill: white; -fx-cursor: hand;");
                listRemoveTailBtn.setMaxWidth(Double.MAX_VALUE);
                listRemoveTailBtn.setOnAction(e -> {
                    String result = dataStructureService.linkedListDemoRemove(currentLinkedList, false);
                    showOperationResult(result);
                });
                
                Label listInfo = new Label("Her iki uçtan da çıkarılabilir");
                listInfo.setStyle("-fx-text-fill: #888; -fx-font-size: 11px;");
                
                actionButtonsBox.getChildren().addAll(listRemoveHeadBtn, listRemoveTailBtn, listInfo);
                break;
        }
    }
    
    private void showOperationResult(String result) {
        updateVisualization();
        visualizationArea.setText("Son İşlem:\n" + result + "\n\n" + "─".repeat(40) + "\n\n" + visualizationArea.getText());
    }
    
    private void updateVisualization() {
        if (selectedCategory == null) {
            visualizationArea.setText("Lütfen bir kategori seçin.");
            return;
        }
        
        String visualization = "";
        switch (selectedCategory.getDataStructureType()) {
            case STACK:
                if (currentStack != null) {
                    visualization = dataStructureService.visualizeStack(currentStack);
                }
                break;
            case QUEUE:
                if (currentQueue != null) {
                    visualization = dataStructureService.visualizeQueue(currentQueue);
                }
                break;
            case LINKED_LIST:
                if (currentLinkedList != null) {
                    visualization = dataStructureService.visualizeLinkedList(currentLinkedList);
                }
                break;
        }
        visualizationArea.setText(visualization);
    }
    
    // ==================== DİYALOGLAR ====================
    
    private void showAddCategoryDialog() {
        Dialog<Category> dialog = new Dialog<>();
        dialog.setTitle("Yeni Kategori Ekle");
        dialog.setHeaderText("Kategori bilgilerini girin");
        
        ButtonType addButtonType = new ButtonType("Ekle", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(addButtonType, ButtonType.CANCEL);
        
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20));
        
        TextField nameField = new TextField();
        nameField.setPromptText("Kategori Adı");
        
        TextField descField = new TextField();
        descField.setPromptText("Açıklama");
        
        ComboBox<DataStructureType> typeCombo = new ComboBox<>();
        typeCombo.getItems().addAll(DataStructureType.values());
        typeCombo.setValue(DataStructureType.LINKED_LIST);
        
        grid.add(new Label("Kategori Adı:"), 0, 0);
        grid.add(nameField, 1, 0);
        grid.add(new Label("Açıklama:"), 0, 1);
        grid.add(descField, 1, 1);
        grid.add(new Label("Veri Yapısı:"), 0, 2);
        grid.add(typeCombo, 1, 2);
        
        dialog.getDialogPane().setContent(grid);
        
        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == addButtonType) {
                String name = nameField.getText().trim();
                String desc = descField.getText().trim();
                DataStructureType type = typeCombo.getValue();
                
                if (!name.isEmpty()) {
                    return new Category(fileService.generateCategoryId(), name, desc, type);
                }
            }
            return null;
        });
        
        Optional<Category> result = dialog.showAndWait();
        result.ifPresent(category -> {
            fileService.addCategory(category);
            refreshCategories();
            statusLabel.setText("Kategori eklendi: " + category.getName());
        });
    }
    
    private void deleteSelectedCategory() {
        Category selected = categoryListView.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Uyarı", "Lütfen silmek için bir kategori seçin!", Alert.AlertType.WARNING);
            return;
        }
        
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Onay");
        confirm.setHeaderText("Kategori Silme");
        confirm.setContentText("'" + selected.getName() + "' kategorisini ve tüm ürünlerini silmek istediğinize emin misiniz?");
        
        Optional<ButtonType> result = confirm.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            fileService.deleteCategory(selected);
            refreshCategories();
            productListView.getItems().clear();
            visualizationArea.clear();
            selectedCategory = null;
            statusLabel.setText("Kategori silindi: " + selected.getName());
        }
    }
    
    private void showAddProductDialog() {
        if (selectedCategory == null) {
            showAlert("Uyarı", "Lütfen önce bir kategori seçin!", Alert.AlertType.WARNING);
            return;
        }
        
        Dialog<Product> dialog = new Dialog<>();
        dialog.setTitle("Yeni Ürün Ekle");
        dialog.setHeaderText("Ürün bilgilerini girin\nKategori: " + selectedCategory.getName());
        
        ButtonType addButtonType = new ButtonType("Ekle", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(addButtonType, ButtonType.CANCEL);
        
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20));
        
        TextField nameField = new TextField();
        nameField.setPromptText("Ürün Adı");
        
        TextField descField = new TextField();
        descField.setPromptText("Açıklama");
        
        TextField priceField = new TextField();
        priceField.setPromptText("Fiyat (örn: 99.99)");
        
        TextField quantityField = new TextField();
        quantityField.setPromptText("Stok Adedi");
        
        grid.add(new Label("Ürün Adı:"), 0, 0);
        grid.add(nameField, 1, 0);
        grid.add(new Label("Açıklama:"), 0, 1);
        grid.add(descField, 1, 1);
        grid.add(new Label("Fiyat (TL):"), 0, 2);
        grid.add(priceField, 1, 2);
        grid.add(new Label("Stok Adedi:"), 0, 3);
        grid.add(quantityField, 1, 3);
        
        dialog.getDialogPane().setContent(grid);
        
        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == addButtonType) {
                try {
                    String name = nameField.getText().trim();
                    String desc = descField.getText().trim();
                    double price = Double.parseDouble(priceField.getText().trim());
                    int quantity = Integer.parseInt(quantityField.getText().trim());
                    
                    if (!name.isEmpty()) {
                        return new Product(fileService.generateProductId(), name, desc, price, quantity, selectedCategory.getId());
                    }
                } catch (NumberFormatException e) {
                    showAlert("Hata", "Fiyat ve stok adedi sayısal olmalı!", Alert.AlertType.ERROR);
                }
            }
            return null;
        });
        
        Optional<Product> result = dialog.showAndWait();
        result.ifPresent(product -> {
            fileService.addProduct(product);
            loadProducts();
            updateVisualization();
            statusLabel.setText("Ürün eklendi: " + product.getName());
        });
    }
    
    private void deleteSelectedProduct() {
        Product selected = productListView.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Uyarı", "Lütfen silmek için bir ürün seçin!", Alert.AlertType.WARNING);
            return;
        }
        
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Onay");
        confirm.setHeaderText("Ürün Silme");
        confirm.setContentText("'" + selected.getName() + "' ürününü silmek istediğinize emin misiniz?");
        
        Optional<ButtonType> result = confirm.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            fileService.deleteProduct(selected);
            loadProducts();
            updateVisualization();
            statusLabel.setText("Ürün silindi: " + selected.getName());
        }
    }
    
    private void showUserManagement() {
        Dialog<Void> dialog = new Dialog<>();
        dialog.setTitle("Kullanıcı Yönetimi");
        dialog.setHeaderText("Sistemdeki Kullanıcılar");
        
        dialog.getDialogPane().getButtonTypes().add(ButtonType.CLOSE);
        
        VBox content = new VBox(10);
        content.setPadding(new Insets(20));
        content.setPrefWidth(400);
        
        ListView<User> userList = new ListView<>();
        userList.setPrefHeight(200);
        
        CustomLinkedList<User> users = fileService.loadUsers();
        userList.getItems().addAll(users.tumunuGetir());
        
        // Yeni kullanıcı ekleme
        HBox addBox = new HBox(10);
        TextField usernameField = new TextField();
        usernameField.setPromptText("Kullanıcı adı");
        TextField passwordField = new TextField();
        passwordField.setPromptText("Şifre");
        Button addBtn = new Button("Ekle");
        addBtn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white;");
        
        addBtn.setOnAction(e -> {
            String username = usernameField.getText().trim();
            String password = passwordField.getText().trim();
            if (!username.isEmpty() && !password.isEmpty()) {
                if (!fileService.usernameExists(username)) {
                    User newUser = new User(fileService.generateUserId(), username, password);
                    fileService.addUser(newUser);
                    userList.getItems().add(newUser);
                    usernameField.clear();
                    passwordField.clear();
                }
            }
        });
        
        addBox.getChildren().addAll(usernameField, passwordField, addBtn);
        
        // Kullanıcı silme
        Button deleteBtn = new Button("Seçili Kullanıcıyı Sil");
        deleteBtn.setStyle("-fx-background-color: #f44336; -fx-text-fill: white;");
        deleteBtn.setOnAction(e -> {
            User selected = userList.getSelectionModel().getSelectedItem();
            if (selected != null && !selected.getId().equals(currentUser.getId())) {
                fileService.deleteUser(selected);
                userList.getItems().remove(selected);
            } else if (selected != null && selected.getId().equals(currentUser.getId())) {
                showAlert("Uyarı", "Kendinizi silemezsiniz!", Alert.AlertType.WARNING);
            }
        });
        
        content.getChildren().addAll(
            new Label("Mevcut Kullanıcılar:"),
            userList,
            new Label("Yeni Kullanıcı Ekle:"),
            addBox,
            deleteBtn
        );
        
        dialog.getDialogPane().setContent(content);
        dialog.showAndWait();
    }
    
    private void showAlert(String title, String message, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
