package datastructures;

/**
 * Veri yapısı türlerini tanımlayan enum
 */
public enum DataStructureType {
    STACK("Yığın (Stack)"),
    QUEUE("Kuyruk (Queue)"),
    LINKED_LIST("Bağlı Liste (Linked List)");
    
    private final String displayName;
    
    DataStructureType(String displayName) {
        this.displayName = displayName;
    }
    
    public String getDisplayName() {
        return displayName;
    }
    
    @Override
    public String toString() {
        return displayName;
    }
}
