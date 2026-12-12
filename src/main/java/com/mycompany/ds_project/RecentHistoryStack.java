package DSProject.src.main.java.com.mycompany.ds_project;

public class RecentHistoryStack {

    public static final int CAPACITY = 10;
    private int[] stack;
    private int top;

    public RecentHistoryStack() {
        stack = new int[CAPACITY];
        top = -1;
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public boolean isFull() {
        return top == CAPACITY - 1;
    }

    public void push(int productId) {
        if (top == CAPACITY - 1) {
            clear();
        }
        stack[++top] = productId;
    }

    public int pop() {
        if (isEmpty()) {
            return -1;
        }
        return stack[top--];
    }

    public void clear() {
        top = -1;
    }

    public int size() {
        return top + 1;
    }

    public void display(ProductHashTable catalog) {
        if (isEmpty()) {
            System.out.println("Recent history is empty.");
            return;
        }
        System.out.println("=== Recently Viewed Products ===");
        boolean anyPrinted = false;
        for (int i = top; i >= 0; i--) {
            Product product = catalog.search(stack[i]);
            if (product != null) {
                System.out.println(product.toString());
                System.out.println("------------------------");
                anyPrinted = true;
            }
        }
        if (!anyPrinted) {
            System.out.println("No active products in recent history.");
        }
    }
}
