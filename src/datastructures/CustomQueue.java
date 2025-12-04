package datastructures;

import java.util.ArrayList;
import java.util.List;

/**
 * Kendi kuyruk (Queue) implementasyonumuz - FIFO (İlk Giren İlk Çıkar)
 * Enqueue/Dequeue yerine basit metodlar kullanıyoruz
 */
public class CustomQueue<T> {
    private Node<T> front;
    private Node<T> rear;
    private int size;
    
    public CustomQueue() {
        this.front = null;
        this.rear = null;
        this.size = 0;
    }
    
    /**
     * Kuyruğun sonuna eleman ekle
     */
    public void ekle(T data) {
        Node<T> newNode = new Node<>(data);
        if (bosmu()) {
            front = newNode;
            rear = newNode;
        } else {
            rear.setNext(newNode);
            rear = newNode;
        }
        size++;
    }
    
    /**
     * Kuyruğun başındaki elemanı çıkar ve döndür
     */
    public T cikar() {
        if (bosmu()) {
            return null;
        }
        T data = front.getData();
        front = front.getNext();
        if (front == null) {
            rear = null;
        }
        size--;
        return data;
    }
    
    /**
     * Kuyruğun başındaki elemanı göster (çıkarmadan)
     */
    public T goster() {
        if (bosmu()) {
            return null;
        }
        return front.getData();
    }
    
    /**
     * Kuyruk boş mu kontrol et
     */
    public boolean bosmu() {
        return front == null;
    }
    
    /**
     * Kuyruktaki eleman sayısı
     */
    public int boyut() {
        return size;
    }
    
    /**
     * Tüm elemanları liste olarak döndür
     */
    public List<T> tumunuGetir() {
        List<T> list = new ArrayList<>();
        Node<T> current = front;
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
        if (front.getData().equals(data)) {
            front = front.getNext();
            if (front == null) {
                rear = null;
            }
            size--;
            return true;
        }
        
        Node<T> current = front;
        while (current.getNext() != null) {
            if (current.getNext().getData().equals(data)) {
                if (current.getNext() == rear) {
                    rear = current;
                }
                current.setNext(current.getNext().getNext());
                size--;
                return true;
            }
            current = current.getNext();
        }
        return false;
    }
    
    /**
     * Kuyruğu temizle
     */
    public void temizle() {
        front = null;
        rear = null;
        size = 0;
    }
}
