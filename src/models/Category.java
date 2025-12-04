package models;

import datastructures.DataStructureType;
import java.util.Objects;

/**
 * Kategori modeli
 */
public class Category {
    private String id;
    private String name;
    private String description;
    private DataStructureType dataStructureType;
    
    public Category() {
    }
    
    public Category(String id, String name, String description, DataStructureType dataStructureType) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.dataStructureType = dataStructureType;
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
    
    public DataStructureType getDataStructureType() {
        return dataStructureType;
    }
    
    public void setDataStructureType(DataStructureType dataStructureType) {
        this.dataStructureType = dataStructureType;
    }
    
    /**
     * Dosyaya kaydetmek için string formatı
     */
    public String toFileString() {
        return id + ";" + name + ";" + description + ";" + dataStructureType.name();
    }
    
    /**
     * Dosyadan okumak için string'den nesne oluştur
     */
    public static Category fromFileString(String line) {
        String[] parts = line.split(";");
        if (parts.length >= 4) {
            DataStructureType type = DataStructureType.valueOf(parts[3]);
            return new Category(parts[0], parts[1], parts[2], type);
        }
        return null;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Category category = (Category) o;
        return Objects.equals(id, category.id);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
    
    @Override
    public String toString() {
        return name + " [" + dataStructureType.getDisplayName() + "]";
    }
}
