package services;

import datastructures.CustomLinkedList;
import models.User;
import models.Category;
import models.Product;

import java.io.*;
import java.nio.file.*;

/**
 * TXT dosya işlemleri için servis sınıfı
 */
public class FileService {
    
    private static final String DATA_FOLDER = "data";
    private static final String USERS_FILE = DATA_FOLDER + "/users.txt";
    private static final String CATEGORIES_FILE = DATA_FOLDER + "/categories.txt";
    private static final String PRODUCTS_FILE = DATA_FOLDER + "/products.txt";
    
    public FileService() {
        // Data klasörünü oluştur
        createDataFolder();
    }
    
    /**
     * Data klasörünü oluştur
     */
    private void createDataFolder() {
        try {
            Files.createDirectories(Paths.get(DATA_FOLDER));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    // ==================== KULLANICI İŞLEMLERİ ====================
    
    /**
     * Tüm kullanıcıları dosyadan oku
     */
    public CustomLinkedList<User> loadUsers() {
        CustomLinkedList<User> users = new CustomLinkedList<>();
        try {
            File file = new File(USERS_FILE);
            if (!file.exists()) {
                return users;
            }
            
            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    User user = User.fromFileString(line);
                    if (user != null) {
                        users.ekle(user);
                    }
                }
            }
            reader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return users;
    }
    
    /**
     * Tüm kullanıcıları dosyaya kaydet
     */
    public void saveUsers(CustomLinkedList<User> users) {
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(USERS_FILE));
            for (User user : users.tumunuGetir()) {
                writer.write(user.toFileString());
                writer.newLine();
            }
            writer.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    /**
     * Yeni kullanıcı ekle
     */
    public void addUser(User user) {
        CustomLinkedList<User> users = loadUsers();
        users.ekle(user);
        saveUsers(users);
    }
    
    /**
     * Kullanıcı sil
     */
    public void deleteUser(User user) {
        CustomLinkedList<User> users = loadUsers();
        users.sil(user);
        saveUsers(users);
    }
    
    /**
     * Kullanıcı adı ve şifre ile giriş kontrolü
     */
    public User login(String username, String password) {
        CustomLinkedList<User> users = loadUsers();
        for (User user : users.tumunuGetir()) {
            if (user.getUsername().equals(username) && user.getPassword().equals(password)) {
                return user;
            }
        }
        return null;
    }
    
    /**
     * Kullanıcı adı mevcut mu kontrol et
     */
    public boolean usernameExists(String username) {
        CustomLinkedList<User> users = loadUsers();
        for (User user : users.tumunuGetir()) {
            if (user.getUsername().equals(username)) {
                return true;
            }
        }
        return false;
    }
    
    // ==================== KATEGORİ İŞLEMLERİ ====================
    
    /**
     * Tüm kategorileri dosyadan oku
     */
    public CustomLinkedList<Category> loadCategories() {
        CustomLinkedList<Category> categories = new CustomLinkedList<>();
        try {
            File file = new File(CATEGORIES_FILE);
            if (!file.exists()) {
                return categories;
            }
            
            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    Category category = Category.fromFileString(line);
                    if (category != null) {
                        categories.ekle(category);
                    }
                }
            }
            reader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return categories;
    }
    
    /**
     * Tüm kategorileri dosyaya kaydet
     */
    public void saveCategories(CustomLinkedList<Category> categories) {
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(CATEGORIES_FILE));
            for (Category category : categories.tumunuGetir()) {
                writer.write(category.toFileString());
                writer.newLine();
            }
            writer.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    /**
     * Yeni kategori ekle
     */
    public void addCategory(Category category) {
        CustomLinkedList<Category> categories = loadCategories();
        categories.ekle(category);
        saveCategories(categories);
    }
    
    /**
     * Kategori sil
     */
    public void deleteCategory(Category category) {
        CustomLinkedList<Category> categories = loadCategories();
        categories.sil(category);
        saveCategories(categories);
        
        // Kategoriye ait ürünleri de sil
        deleteProductsByCategory(category.getId());
    }
    
    /**
     * Kategori ID'sine göre kategori bul
     */
    public Category findCategoryById(String id) {
        CustomLinkedList<Category> categories = loadCategories();
        for (Category category : categories.tumunuGetir()) {
            if (category.getId().equals(id)) {
                return category;
            }
        }
        return null;
    }
    
    // ==================== ÜRÜN İŞLEMLERİ ====================
    
    /**
     * Tüm ürünleri dosyadan oku
     */
    public CustomLinkedList<Product> loadProducts() {
        CustomLinkedList<Product> products = new CustomLinkedList<>();
        try {
            File file = new File(PRODUCTS_FILE);
            if (!file.exists()) {
                return products;
            }
            
            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    Product product = Product.fromFileString(line);
                    if (product != null) {
                        products.ekle(product);
                    }
                }
            }
            reader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return products;
    }
    
    /**
     * Tüm ürünleri dosyaya kaydet
     */
    public void saveProducts(CustomLinkedList<Product> products) {
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(PRODUCTS_FILE));
            for (Product product : products.tumunuGetir()) {
                writer.write(product.toFileString());
                writer.newLine();
            }
            writer.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    /**
     * Yeni ürün ekle
     */
    public void addProduct(Product product) {
        CustomLinkedList<Product> products = loadProducts();
        products.ekle(product);
        saveProducts(products);
    }
    
    /**
     * Ürün sil
     */
    public void deleteProduct(Product product) {
        CustomLinkedList<Product> products = loadProducts();
        products.sil(product);
        saveProducts(products);
    }
    
    /**
     * Kategoriye göre ürünleri getir
     */
    public CustomLinkedList<Product> getProductsByCategory(String categoryId) {
        CustomLinkedList<Product> allProducts = loadProducts();
        CustomLinkedList<Product> categoryProducts = new CustomLinkedList<>();
        
        for (Product product : allProducts.tumunuGetir()) {
            if (product.getCategoryId().equals(categoryId)) {
                categoryProducts.ekle(product);
            }
        }
        return categoryProducts;
    }
    
    /**
     * Kategoriye ait tüm ürünleri sil
     */
    public void deleteProductsByCategory(String categoryId) {
        CustomLinkedList<Product> allProducts = loadProducts();
        CustomLinkedList<Product> remainingProducts = new CustomLinkedList<>();
        
        for (Product product : allProducts.tumunuGetir()) {
            if (!product.getCategoryId().equals(categoryId)) {
                remainingProducts.ekle(product);
            }
        }
        saveProducts(remainingProducts);
    }
    
    /**
     * Kullanıcılar için yeni ID oluştur
     */
    public String generateUserId() {
        CustomLinkedList<User> users = loadUsers();
        int maxId = 0;
        for (User user : users.tumunuGetir()) {
            try {
                int id = Integer.parseInt(user.getId());
                if (id > maxId) maxId = id;
            } catch (NumberFormatException ignored) {}
        }
        return String.valueOf(maxId + 1);
    }
    
    /**
     * Kategoriler için yeni ID oluştur
     */
    public String generateCategoryId() {
        CustomLinkedList<Category> categories = loadCategories();
        int maxId = 0;
        for (Category category : categories.tumunuGetir()) {
            try {
                int id = Integer.parseInt(category.getId());
                if (id > maxId) maxId = id;
            } catch (NumberFormatException ignored) {}
        }
        return String.valueOf(maxId + 1);
    }
    
    /**
     * Ürünler için yeni ID oluştur
     */
    public String generateProductId() {
        CustomLinkedList<Product> products = loadProducts();
        int maxId = 0;
        for (Product product : products.tumunuGetir()) {
            try {
                int id = Integer.parseInt(product.getId());
                if (id > maxId) maxId = id;
            } catch (NumberFormatException ignored) {}
        }
        return String.valueOf(maxId + 1);
    }
}
