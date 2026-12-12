
public class ECommerceStore {

    private ProductBST catalogBST;
    private ProductHashTable catalogTable;
    private ShoppingCart cart;
    private OrderQueue pendingOrders;
    private RecentHistoryStack recentHistory;

    private int nextProductId;
    private int nextOrderId;
    private int processedOrdersCount;
    private int totalRevenue;

    /**
     * Instantiates all five data structure modules and initializes ID sequences
     * and admin dashboard metrics.
     */
    public ECommerceStore() {
        this.catalogBST = new ProductBST();
        this.catalogTable = new ProductHashTable();
        this.cart = new ShoppingCart();
        this.pendingOrders = new OrderQueue();
        this.recentHistory = new RecentHistoryStack();

        this.nextProductId = 1001;
        this.nextOrderId = 5001;
        this.processedOrdersCount = 0;
        this.totalRevenue = 0;
    }

    // ==================== Admin Operations ====================

    /**
     * Validates inputs, creates a new Product with an auto-generated ID,
     * and inserts it into both the BST and the hash table.
     *
     * @return the created Product, or null if validation fails
     */
    public Product addProduct(String name, String category, int price, int stock) {
        if (name == null || name.trim().isEmpty()) {
            return null;
        }
        if (category == null || category.trim().isEmpty()) {
            return null;
        }
        if (price <= 0 || stock < 0) {
            return null;
        }

        Product product = new Product(nextProductId++, name.trim(), category.trim(), price, stock);
        catalogBST.insert(product);
        catalogTable.insert(product);
        return product;
    }

    /**
     * Removes a product from both catalog structures unless it is currently
     * in the active shopping cart or a pending order.
     *
     * @return true if removed, false if not found or blocked
     */
    public boolean removeProduct(int productId) {
        Product product = catalogTable.search(productId);
        if (product == null) {
            return false;
        }
        if (cart.contains(productId) || pendingOrders.containsProduct(productId)) {
            return false;
        }

        catalogBST.delete(product.getPrice(), productId);
        return catalogTable.remove(productId);
    }

    /**
     * Updates a product's price while preserving BST ordering by deleting
     * the old node, updating the price, and reinserting into the BST.
     *
     * @return true if updated, false if product not found or price invalid
     */
    public boolean updatePrice(int productId, int newPrice) {
        if (newPrice <= 0) {
            return false;
        }
        Product product = catalogTable.search(productId);
        if (product == null) {
            return false;
        }

        catalogBST.delete(product.getPrice(), productId);
        product.setPrice(newPrice);
        catalogBST.insert(product);
        return true;
    }

    /**
     * Updates a product's stock on the shared Product reference.
     *
     * @return true if updated, false if product not found or stock is negative
     */
    public boolean updateStock(int productId, int newStock) {
        if (newStock < 0) {
            return false;
        }
        Product product = catalogTable.search(productId);
        if (product == null) {
            return false;
        }

        product.setStock(newStock);
        return true;
    }

    /**
     * Dequeues the next pending order, prints its receipt, and updates
     * dashboard metrics (stock was already deducted at checkout).
     *
     * @return the processed Order, or null if the queue is empty
     */
    public Order processNextOrder() {
        if (pendingOrders.isEmpty()) {
            return null;
        }
        Order order = pendingOrders.dequeue();
        if (order == null) {
            return null;
        }

        order.printReceipt();
        processedOrdersCount++;
        totalRevenue += order.getTotalAmount();
        return order;
    }

    /**
     * Displays catalog count, BST height and leaf count, pending queue size,
     * processed order count, and total revenue.
     */
    public void displayDashboard() {
        System.out.println("=== Store Admin Dashboard ===");
        System.out.println("Catalog Products   : " + catalogBST.size());
        System.out.println("BST Height (levels): " + catalogBST.height());
        System.out.println("BST Leaf Count     : " + catalogBST.countLeaves());
        System.out.println("Pending Orders     : " + pendingOrders.size());
        System.out.println("Processed Orders   : " + processedOrdersCount);
        System.out.println("Total Revenue      : $" + totalRevenue);
    }

    // ==================== Customer Operations ====================

    /**
     * Looks up a product by ID in the hash table; if found, records it in
     * the recent history stack.
     *
     * @return the matching Product, or null if not found
     */
    public Product viewProductById(int productId) {
        Product product = catalogTable.search(productId);
        if (product != null) {
            recentHistory.push(productId);
        }
        return product;
    }

    /**
     * Finds a product by ID and adds the requested quantity to the cart
     * if available stock allows.
     *
     * @return true if added, false if not found, invalid quantity, or insufficient stock
     */
    public boolean addToCart(int productId, int quantity) {
        if (quantity <= 0) {
            return false;
        }
        Product product = catalogTable.search(productId);
        if (product == null) {
            return false;
        }
        return cart.addItem(product, quantity);
    }

    /**
     * Two-phase atomic checkout:
     * (1) Validates non-empty cart, queue capacity, product existence, and stock for all items.
     * (2) Builds Order snapshot, deducts stock, enqueues order, and clears the cart.
     *
     * @return the created Order, or null if any validation fails
     */
    public Order checkout() {
        if (cart.isEmpty() || pendingOrders.isFull()) {
            return null;
        }

        // Phase 1: Validate all cart items before mutating any state
        CartNode current = cart.getHead();
        while (current != null) {
            Product product = catalogTable.search(current.productId);
            if (product == null || current.quantity <= 0 || product.getStock() < current.quantity) {
                return null;
            }
            current = current.next;
        }

        // Phase 2: Build order snapshot, deduct stock, enqueue, and clear cart
        Order order = new Order(nextOrderId++, cart.count());
        current = cart.getHead();
        int index = 0;
        while (current != null) {
            Product product = catalogTable.search(current.productId);
            order.addItem(index++, product.getProductId(), product.getName(), current.quantity, product.getPrice());
            product.setStock(product.getStock() - current.quantity);
            current = current.next;
        }

        pendingOrders.enqueue(order);
        cart.clear();
        return order;
    }

    // ==================== Module Getters ====================

    public ProductBST getCatalogBST() {
        return catalogBST;
    }

    public ProductHashTable getCatalogTable() {
        return catalogTable;
    }

    public ShoppingCart getCart() {
        return cart;
    }

    public OrderQueue getPendingOrders() {
        return pendingOrders;
    }

    public RecentHistoryStack getRecentHistory() {
        return recentHistory;
    }
}
