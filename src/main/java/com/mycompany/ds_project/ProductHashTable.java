package DSProject.src.main.java.com.mycompany.ds_project;

public class ProductHashTable {

    public static final int CAPACITY = 11;

    private HashNode[] buckets;
    private int count;

    public ProductHashTable() {
        this.buckets = new HashNode[CAPACITY];
        this.count = 0;
    }

    private int hash(int productId) {
        return Math.abs(productId) % CAPACITY;
    }

    public void insert(Product product) {
        if (product == null) {
            return;
        }
        int index = hash(product.getProductId());
        HashNode newNode = new HashNode(product);
        newNode.next = buckets[index];
        buckets[index] = newNode;
        count++;
    }

    public Product search(int productId) {
        int index = hash(productId);
        HashNode current = buckets[index];
        while (current != null) {
            if (current.product.getProductId() == productId) {
                return current.product;
            }
            current = current.next;
        }
        return null;
    }

    public boolean remove(int productId) {
        int index = hash(productId);
        HashNode current = buckets[index];
        HashNode prev = null;

        while (current != null) {
            if (current.product.getProductId() == productId) {
                if (prev == null) {
                    buckets[index] = current.next;
                } else {
                    prev.next = current.next;
                }
                count--;
                return true;
            }
            prev = current;
            current = current.next;
        }
        return false;
    }

    public int size() {
        return count;
    }

    public void display() {
        System.out.println("=== Product Hash Table (Capacity: " + CAPACITY + ", Size: " + count + ") ===");
        for (int i = 0; i < CAPACITY; i++) {
            System.out.print("Bucket [" + i + "]: ");
            HashNode current = buckets[i];
            if (current == null) {
                System.out.println("empty");
            } else {
                while (current != null) {
                    System.out.print("[" + current.product.getProductId() + ": " + current.product.getName() + "]");
                    if (current.next != null) {
                        System.out.print(" -> ");
                    }
                    current = current.next;
                }
                System.out.println();
            }
        }
    }
}
