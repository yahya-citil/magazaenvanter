package datastructures;

import java.util.ArrayList;
import java.util.List;

/**
 * Kendi yığın (Stack) implementasyonumuz - LIFO (Son Giren İlk Çıkar)
 * Push/Pop yerine basit metodlar kullanıyoruz
 */
public class CustomStack<T> {
    private Node<T> top;
    private int size;
    
    public CustomStack() {
        this.top = null;
        this.size = 0;
    }
    
    /**
     * Yığının en üstüne eleman ekle
     */
    public void ekle(T data) {
        Node<T> newNode = new Node<>(data);
        newNode.setNext(top);
        top = newNode;
        size++;
    }
    
    /**
     * Yığının en üstündeki elemanı çıkar ve döndür
     */
    public T cikar() {
        if (bosmu()) {
            return null;
        }
        T data = top.getData();
        top = top.getNext();
        size--;
        return data;
    }
    
    /**
     * Yığının en üstündeki elemanı göster (çıkarmadan)
     */
    public T goster() {
        if (bosmu()) {
            return null;
        }
        return top.getData();
    }
    
    /**
     * Yığın boş mu kontrol et
     */
    public boolean bosmu() {
        return top == null;
    }
    
    /**
     * Yığındaki eleman sayısı
     */
    public int boyut() {
        return size;
    }
    
    /**
     * Tüm elemanları liste olarak döndür
     */
    public List<T> tumunuGetir() {
        List<T> list = new ArrayList<>();
        Node<T> current = top;
        while (current != null) {
            list.add(current.getData());
            current = current.getNext();
        }
        return list;
    }
    
    /**
     * Belirli bir elemanı sil
     */
    public boolean sil(T data) {
        if (bosmu()) {
            return false;
        }
        
        // İlk eleman ise
        if (top.getData().equals(data)) {
            top = top.getNext();
            size--;
            return true;
        }
        
        Node<T> current = top;
        while (current.getNext() != null) {
            if (current.getNext().getData().equals(data)) {
                current.setNext(current.getNext().getNext());
                size--;
                return true;
            }
            current = current.getNext();
        }
        return false;
    }
    
    /**
     * Yığını temizle
     */
    public void temizle() {
        top = null;
        size = 0;
    }
}
