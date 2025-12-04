package models;

import java.util.Objects;

/**
 * Ürün modeli
 */
public class Product {
    private String id;
    private String name;
    private String description;
    private double price;
    private int quantity;
    private String categoryId;
    
    public Product() {
    }
    
    public Product(String id, String name, String description, double price, int quantity, String categoryId) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.quantity = quantity;
        this.categoryId = categoryId;
    }
    
    public String getId() {
        return id;
    }
    
    public void setId(String id) {
        this.id = id;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public double getPrice() {
        return price;
    }
    
    public void setPrice(double price) {
        this.price = price;
    }
    
    public int getQuantity() {
        return quantity;
    }
    
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    
    public String getCategoryId() {
        return categoryId;
    }
    
    public void setCategoryId(String categoryId) {
        this.categoryId = categoryId;
    }
    
    /**
     * Dosyaya kaydetmek için string formatı
     */
    public String toFileString() {
        return id + ";" + name + ";" + description + ";" + price + ";" + quantity + ";" + categoryId;
    }
    
    /**
     * Dosyadan okumak için string'den nesne oluştur
     */
    public static Product fromFileString(String line) {
        String[] parts = line.split(";");
        if (parts.length >= 6) {
            return new Product(
                parts[0],
                parts[1],
                parts[2],
                Double.parseDouble(parts[3]),
                Integer.parseInt(parts[4]),
                parts[5]
            );
        }
        return null;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return Objects.equals(id, product.id);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
    
    @Override
    public String toString() {
        return name + " - " + price + " TL (Stok: " + quantity + ")";
    }
}
