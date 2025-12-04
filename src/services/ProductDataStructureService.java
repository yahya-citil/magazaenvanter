package services;

import datastructures.*;
import models.Product;

import java.util.List;

/**
 * Ürünleri veri yapısı tipine göre yöneten servis sınıfı
 */
public class ProductDataStructureService {
    
    /**
     * Ürünleri Stack (Yığın) yapısına ekle
     */
    public CustomStack<Product> createStack(List<Product> products) {
        CustomStack<Product> stack = new CustomStack<>();
        for (Product product : products) {
            stack.ekle(product);
        }
        return stack;
    }
    
    /**
     * Ürünleri Queue (Kuyruk) yapısına ekle
     */
    public CustomQueue<Product> createQueue(List<Product> products) {
        CustomQueue<Product> queue = new CustomQueue<>();
        for (Product product : products) {
            queue.ekle(product);
        }
        return queue;
    }
    
    /**
     * Ürünleri LinkedList (Bağlı Liste) yapısına ekle
     */
    public CustomLinkedList<Product> createLinkedList(List<Product> products) {
        CustomLinkedList<Product> list = new CustomLinkedList<>();
        for (Product product : products) {
            list.ekle(product);
        }
        return list;
    }
    
    /**
     * Stack'ten ürün çıkar ve görselleştir
     */
    public String stackDemoRemove(CustomStack<Product> stack) {
        if (stack.bosmu()) {
            return "Yığın boş! Çıkarılacak ürün yok.";
        }
        Product removed = stack.cikar();
        return "Yığından çıkarılan (en üstteki): " + removed.getName() + 
               "\nKalan eleman sayısı: " + stack.boyut();
    }
    
    /**
     * Queue'dan ürün çıkar ve görselleştir
     */
    public String queueDemoRemove(CustomQueue<Product> queue) {
        if (queue.bosmu()) {
            return "Kuyruk boş! Çıkarılacak ürün yok.";
        }
        Product removed = queue.cikar();
        return "Kuyruktan çıkarılan (ilk giren): " + removed.getName() + 
               "\nKalan eleman sayısı: " + queue.boyut();
    }
    
    /**
     * LinkedList'ten ürün çıkar ve görselleştir
     */
    public String linkedListDemoRemove(CustomLinkedList<Product> list, boolean fromHead) {
        if (list.bosmu()) {
            return "Liste boş! Çıkarılacak ürün yok.";
        }
        Product removed;
        String position;
        if (fromHead) {
            removed = list.bastanCikar();
            position = "baştan";
        } else {
            removed = list.sondanCikar();
            position = "sondan";
        }
        return "Listeden çıkarılan (" + position + "): " + removed.getName() + 
               "\nKalan eleman sayısı: " + list.boyut();
    }
    
    /**
     * Stack durumunu görselleştir
     */
    public String visualizeStack(CustomStack<Product> stack) {
        StringBuilder sb = new StringBuilder();
        sb.append("═══════════════════════════\n");
        sb.append("      YIĞIN (STACK)        \n");
        sb.append("    Son Giren İlk Çıkar    \n");
        sb.append("═══════════════════════════\n");
        
        List<Product> products = stack.tumunuGetir();
        if (products.isEmpty()) {
            sb.append("      [Yığın Boş]          \n");
        } else {
            sb.append("         ↓ TOP             \n");
            for (int i = 0; i < products.size(); i++) {
                sb.append("  ┌─────────────────┐\n");
                sb.append("  │ ").append(String.format("%-15s", products.get(i).getName())).append(" │\n");
                sb.append("  └─────────────────┘\n");
            }
            sb.append("       ═══════════         \n");
        }
        sb.append("Toplam: ").append(stack.boyut()).append(" ürün\n");
        return sb.toString();
    }
    
    /**
     * Queue durumunu görselleştir
     */
    public String visualizeQueue(CustomQueue<Product> queue) {
        StringBuilder sb = new StringBuilder();
        sb.append("═══════════════════════════════════════════════\n");
        sb.append("              KUYRUK (QUEUE)                   \n");
        sb.append("           İlk Giren İlk Çıkar                 \n");
        sb.append("═══════════════════════════════════════════════\n");
        
        List<Product> products = queue.tumunuGetir();
        if (products.isEmpty()) {
            sb.append("              [Kuyruk Boş]                    \n");
        } else {
            sb.append("ÇIKIŞ ← ");
            for (int i = 0; i < products.size(); i++) {
                sb.append("[").append(products.get(i).getName()).append("]");
                if (i < products.size() - 1) {
                    sb.append(" ← ");
                }
            }
            sb.append(" ← GİRİŞ\n");
        }
        sb.append("Toplam: ").append(queue.boyut()).append(" ürün\n");
        return sb.toString();
    }
    
    /**
     * LinkedList durumunu görselleştir
     */
    public String visualizeLinkedList(CustomLinkedList<Product> list) {
        StringBuilder sb = new StringBuilder();
        sb.append("═══════════════════════════════════════════════\n");
        sb.append("           BAĞLI LİSTE (LINKED LIST)           \n");
        sb.append("═══════════════════════════════════════════════\n");
        
        List<Product> products = list.tumunuGetir();
        if (products.isEmpty()) {
            sb.append("              [Liste Boş]                     \n");
        } else {
            sb.append("HEAD → ");
            for (int i = 0; i < products.size(); i++) {
                sb.append("[").append(products.get(i).getName()).append("]");
                if (i < products.size() - 1) {
                    sb.append(" → ");
                }
            }
            sb.append(" → NULL\n");
        }
        sb.append("Toplam: ").append(list.boyut()).append(" ürün\n");
        return sb.toString();
    }
}
