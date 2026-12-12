package DSProject. src.main. java. com. mycompany .ds_project;

/**
 * Fixed-capacity FIFO circular queue holding pending customer orders.
 */
public class OrderQueue {

    public static final int CAPACITY = 5;

    private Order[] queue;
    private int front;
    private int rear;
    private int size;

    /**
     * Allocates the circular array and initializes queue pointers.
     */
    public OrderQueue() {
        queue = new Order[CAPACITY];
        front = 0;
        rear = -1;
        size = 0;
    }

    public boolean isFull() {
        return size == CAPACITY;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    /**
     * Enqueues a pending order at the rear of the circular queue.
     *
     * @param order the order to enqueue
     * @return true if added, false if the queue is full or order is null
     */
    public boolean enqueue(Order order) {
        if (isFull() || order == null) {
            return false;
        }
        rear = (rear + 1) % CAPACITY;
        queue[rear] = order;
        size++;
        return true;
    }

    /**
     * Removes and returns the oldest order at the front of the queue.
     *
     * @return the dequeued Order, or null if the queue is empty
     */
    public Order dequeue() {
        if (isEmpty()) {
            return null;
        }
        Order order = queue[front];
        queue[front] = null;
        front = (front + 1) % CAPACITY;
        size--;
        return order;
    }

    /**
     * Scans active orders in circular order to check if productId is pending.
     *
     * @param productId the product ID to search for
     * @return true if any pending order contains the product, false otherwise
     */
    public boolean containsProduct(int productId) {
        for (int i = 0; i < size; i++) {
            int index = (front + i) % CAPACITY;
            if (queue[index] != null && queue[index].containsProduct(productId)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Displays all pending orders from front to rear without dequeuing.
     */
    public void display() {
        if (isEmpty()) {
            System.out.println("No pending orders in queue.");
            return;
        }
        for (int i = 0; i < size; i++) {
            int index = (front + i) % CAPACITY;
            Order order = queue[index];
            if (order != null) {
                System.out.println("Order ID: " + order.getOrderId()
                        + " | Total Amount: " + order.getTotalAmount());
            }
        }
    }
}
