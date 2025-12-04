package models;

import java.util.Objects;

/**
 * Kullanıcı modeli
 */
public class User {
    private String id;
    private String username;
    private String password;
    
    public User() {
    }
    
    public User(String id, String username, String password) {
        this.id = id;
        this.username = username;
        this.password = password;
    }
    
    public String getId() {
        return id;
    }
    
    public void setId(String id) {
        this.id = id;
    }
    
    public String getUsername() {
        return username;
    }
    
    public void setUsername(String username) {
        this.username = username;
    }
    
    public String getPassword() {
        return password;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }
    
    /**
     * Dosyaya kaydetmek için string formatı
     */
    public String toFileString() {
        return id + ";" + username + ";" + password;
    }
    
    /**
     * Dosyadan okumak için string'den nesne oluştur
     */
    public static User fromFileString(String line) {
        String[] parts = line.split(";");
        if (parts.length >= 3) {
            return new User(parts[0], parts[1], parts[2]);
        }
        return null;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return Objects.equals(id, user.id);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
    
    @Override
    public String toString() {
        return username;
    }
}
