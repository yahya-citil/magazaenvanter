package datastructures;

import java.util.ArrayList;
import java.util.List;

/**
 * Kendi bağlı liste (LinkedList) implementasyonumuz
 */
public class CustomLinkedList<T> {
    private Node<T> head;
    private Node<T> tail;
    private int size;
    
    public CustomLinkedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }
    
    /**
     * Listenin sonuna eleman ekle
     */
    public void ekle(T data) {
        Node<T> newNode = new Node<>(data);
        if (bosmu()) {
            head = newNode;
            tail = newNode;
        } else {
            tail.setNext(newNode);
            tail = newNode;
        }
        size++;
    }
    
    /**
     * Listenin başına eleman ekle
     */
    public void basaEkle(T data) {
        Node<T> newNode = new Node<>(data);
        if (bosmu()) {
            head = newNode;
            tail = newNode;
        } else {
            newNode.setNext(head);
            head = newNode;
        }
        size++;
    }
    
    /**
     * Belirli bir indekse eleman ekle
     */
    public void indekseEkle(int index, T data) {
        if (index < 0 || index > size) {
            return;
        }
        if (index == 0) {
            basaEkle(data);
            return;
        }
        if (index == size) {
            ekle(data);
            return;
        }
        
        Node<T> newNode = new Node<>(data);
        Node<T> current = head;
        for (int i = 0; i < index - 1; i++) {
            current = current.getNext();
        }
        newNode.setNext(current.getNext());
        current.setNext(newNode);
        size++;
    }
    
    /**
     * Listenin başındaki elemanı çıkar
     */
    public T bastanCikar() {
        if (bosmu()) {
            return null;
        }
        T data = head.getData();
        head = head.getNext();
        if (head == null) {
            tail = null;
        }
        size--;
        return data;
    }
    
    /**
     * Listenin sonundaki elemanı çıkar
     */
    public T sondanCikar() {
        if (bosmu()) {
            return null;
        }
        if (head == tail) {
            T data = head.getData();
            head = null;
            tail = null;
            size--;
            return data;
        }
        
        Node<T> current = head;
        while (current.getNext() != tail) {
            current = current.getNext();
        }
        T data = tail.getData();
        tail = current;
        tail.setNext(null);
        size--;
        return data;
    }
    
    /**
     * Belirli bir elemanı sil
     */
    public boolean sil(T data) {
        if (bosmu()) {
            return false;
        }
        
        // İlk eleman ise
        if (head.getData().equals(data)) {
            head = head.getNext();
            if (head == null) {
                tail = null;
            }
            size--;
            return true;
        }
        
        Node<T> current = head;
        while (current.getNext() != null) {
            if (current.getNext().getData().equals(data)) {
                if (current.getNext() == tail) {
                    tail = current;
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
     * Belirli indeksteki elemanı getir
     */
    public T getir(int index) {
        if (index < 0 || index >= size) {
            return null;
        }
        Node<T> current = head;
        for (int i = 0; i < index; i++) {
            current = current.getNext();
        }
        return current.getData();
    }
    
    /**
     * Liste boş mu kontrol et
     */
    public boolean bosmu() {
        return head == null;
    }
    
    /**
     * Listedeki eleman sayısı
     */
    public int boyut() {
        return size;
    }
    
    /**
     * Tüm elemanları liste olarak döndür
     */
    public List<T> tumunuGetir() {
        List<T> list = new ArrayList<>();
        Node<T> current = head;
        while (current != null) {
            list.add(current.getData());
            current = current.getNext();
        }
        return list;
    }
    
    /**
     * Belirli bir elemanı içeriyor mu
     */
    public boolean icerir(T data) {
        Node<T> current = head;
        while (current != null) {
            if (current.getData().equals(data)) {
                return true;
            }
            current = current.getNext();
        }
        return false;
    }
    
    /**
     * Listeyi temizle
     */
    public void temizle() {
        head = null;
        tail = null;
        size = 0;
    }
}
