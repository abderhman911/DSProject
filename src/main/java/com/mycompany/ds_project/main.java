package DSProject.src.main.java.com.mycompany.ds_project;

public class main {

    private static int passed = 0;
    private static int failed = 0;

    private static void check(String testName, boolean condition) {
        if (condition) {
            System.out.println("[PASS] " + testName);
            passed++;
        } else {
            System.out.println("[FAIL] " + testName);
            failed++;
        }
    }

    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("   Smart E-Commerce System - Full Test Suite");
        System.out.println("==================================================\n");

        testCatalogAndHashTable();
        testProductBSTQueries();
        testRecentHistoryStack();
        testShoppingCartAndCheckout();
        testOrderQueueCapacityAndProcessing();
        testDeletionRulesAndPriceUpdate();

        System.out.println("\n==================================================");
        System.out.println("Test Summary: " + passed + " passed, " + failed + " failed.");
        System.out.println("==================================================");
        if (failed > 0) {
            System.exit(1);
        }
    }

    private static void testCatalogAndHashTable() {
        System.out.println("--- 1. Catalog & Hash Table Tests ---");
        ECommerceStore store = new ECommerceStore();

        // Invalid product inputs
        check("Reject blank product name", store.addProduct("  ", "Tech", 100, 5) == null);
        check("Reject blank category", store.addProduct("Mouse", "", 100, 5) == null);
        check("Reject zero price", store.addProduct("Mouse", "Tech", 0, 5) == null);
        check("Reject negative stock", store.addProduct("Mouse", "Tech", 100, -1) == null);

        // Valid products (12 products to force hash collisions in 11-bucket table)
        Product p1 = store.addProduct("Laptop", "Electronics", 1200, 5);
        Product p2 = store.addProduct("Mouse", "Electronics", 25, 20);
        Product p3 = store.addProduct("Keyboard", "Electronics", 75, 10);
        Product p4 = store.addProduct("Monitor", "Electronics", 300, 4);
        Product p5 = store.addProduct("Desk", "Furniture", 450, 3);
        Product p6 = store.addProduct("Chair", "Furniture", 200, 6);
        Product p7 = store.addProduct("Lamp", "Home", 40, 15);
        Product p8 = store.addProduct("Notebook", "Stationery", 10, 50);
        Product p9 = store.addProduct("Pen", "Stationery", 5, 100);
        Product p10 = store.addProduct("Headphones", "Electronics", 150, 8);
        Product p11 = store.addProduct("Webcam", "Electronics", 80, 7);
        Product p12 = store.addProduct("USB Hub", "Electronics", 25, 12); // collides with p1 (1001 % 11 == 1012 % 11)

        check("First product ID starts at 1001", p1 != null && p1.getProductId() == 1001);
        check("Twelfth product ID is 1012", p12 != null && p12.getProductId() == 1012);
        check("Hash table size is 12", store.getCatalogTable().size() == 12);
        check("BST size is 12", store.getCatalogBST().size() == 12);
        check("Hash search finds colliding item p1", store.getCatalogTable().search(1001) == p1);
        check("Hash search finds colliding item p12", store.getCatalogTable().search(1012) == p12);
        check("Hash search returns null for missing ID", store.getCatalogTable().search(9999) == null);

        store.getCatalogTable().display();
        System.out.println();
    }

    private static void testProductBSTQueries() {
        System.out.println("--- 2. ProductBST Queries & Traversals ---");
        ECommerceStore store = new ECommerceStore();
        Product pen = store.addProduct("Pen", "Stationery", 5, 10);
        store.addProduct("Mouse", "Electronics", 25, 10);
        store.addProduct("USB Hub", "Electronics", 25, 10); // equal price tie-breaker by ID
        store.addProduct("Keyboard", "Electronics", 75, 10);
        store.addProduct("Headphones", "Electronics", 150, 10);
        Product laptop = store.addProduct("Laptop", "Electronics", 1200, 5);

        ProductBST bst = store.getCatalogBST();
        check("BST findMin returns cheapest (Pen)", bst.findMin() == pen);
        check("BST findMax returns most expensive (Laptop)", bst.findMax() == laptop);
        check("BST size is 6", bst.size() == 6);
        check("BST height >= 1", bst.height() >= 1);
        check("BST leaf count >= 1", bst.countLeaves() >= 1);

        Product closest = bst.findClosest(70);
        check("BST findClosest(70) returns Keyboard (75)", closest != null && closest.getName().equals("Keyboard"));

        Product closestTie = bst.findClosest(50);
        check("BST findClosest(50) tie-breaks to lower price (25) and lower ID (Mouse)",
                closestTie != null && closestTie.getPrice() == 25 && closestTie.getName().equals("Mouse"));

        System.out.println("Inorder (ascending):");
        bst.inorder();
        System.out.println("Top 2 Cheapest:");
        bst.topKCheapest(2);
        System.out.println("Top 2 Expensive:");
        bst.topKExpensive(2);
        System.out.println("Range [20, 100]:");
        bst.searchRange(20, 100);
        System.out.println("Exact price 25:");
        bst.searchPrice(25);
        System.out.println();
    }

    private static void testRecentHistoryStack() {
        System.out.println("--- 3. RecentHistoryStack Tests ---");
        ECommerceStore store = new ECommerceStore();
        for (int i = 1; i <= 11; i++) {
            store.addProduct("Item" + i, "General", i * 10, 5);
        }

        RecentHistoryStack history = store.getRecentHistory();
        check("Empty stack pop returns -1", history.pop() == -1);
        check("View missing product returns null and does not push", store.viewProductById(9999) == null && history.size() == 0);

        for (int id = 1001; id <= 1010; id++) {
            store.viewProductById(id);
        }
        check("Stack size reaches CAPACITY (10)", history.size() == RecentHistoryStack.CAPACITY);

        // 11th push should auto-clear first, then push 1011
        store.viewProductById(1011);
        check("11th view auto-clears and leaves size 1", history.size() == 1);
        check("Top of stack is 1011", history.pop() == 1011);

        // Push 1001 and 1002, then delete 1001 and verify display skips deleted product
        store.viewProductById(1001);
        store.viewProductById(1002);
        store.removeProduct(1001);
        System.out.println("Displaying recent history (should skip deleted 1001):");
        history.display(store.getCatalogTable());
        System.out.println();
    }

    private static void testShoppingCartAndCheckout() {
        System.out.println("--- 4. ShoppingCart & Atomic Checkout Tests ---");
        ECommerceStore store = new ECommerceStore();
        Product laptop = store.addProduct("Laptop", "Electronics", 1000, 3);
        Product mouse = store.addProduct("Mouse", "Electronics", 50, 2);

        check("Checkout fails on empty cart", store.checkout() == null);
        check("Add 0 quantity fails", !store.addToCart(laptop.getProductId(), 0));
        check("Add > stock fails", !store.addToCart(mouse.getProductId(), 3));

        check("Add 2 Laptops succeeds", store.addToCart(laptop.getProductId(), 2));
        check("Add 2 more Laptops exceeds stock (3) and fails", !store.addToCart(laptop.getProductId(), 2));
        check("Add 1 more Laptop succeeds (total 3)", store.addToCart(laptop.getProductId(), 1));
        check("Add 2 Mice succeeds", store.addToCart(mouse.getProductId(), 2));
        check("Cart distinct item count is 2", store.getCart().count() == 2);

        store.getCart().display(store.getCatalogTable());

        Order order = store.checkout();
        check("Checkout succeeds and returns Order #5001", order != null && order.getOrderId() == 5001);
        check("Order total is 3*1000 + 2*50 = 3100", order != null && order.getTotalAmount() == 3100);
        check("Laptop stock deducted to 0", laptop.getStock() == 0);
        check("Mouse stock deducted to 0", mouse.getStock() == 0);
        check("Cart is cleared after checkout", store.getCart().isEmpty());

        // Snapshot price protection: updating laptop price must not affect already checked-out order
        store.updatePrice(laptop.getProductId(), 1500);
        check("Snapshot order total remains 3100 after price update", order != null && order.getTotalAmount() == 3100);
        System.out.println();
    }

    private static void testOrderQueueCapacityAndProcessing() {
        System.out.println("--- 5. OrderQueue Capacity & Processing Tests ---");
        ECommerceStore store = new ECommerceStore();
        Product item = store.addProduct("SSD", "Storage", 100, 20);

        // Enqueue 5 orders (OrderQueue.CAPACITY == 5)
        for (int i = 1; i <= OrderQueue.CAPACITY; i++) {
            store.addToCart(item.getProductId(), 1);
            Order o = store.checkout();
            check("Order #" + (5000 + i) + " enqueued", o != null && o.getOrderId() == 5000 + i);
        }
        check("OrderQueue is full at 5", store.getPendingOrders().isFull());

        // 6th checkout must fail and NOT deduct stock or clear cart
        store.addToCart(item.getProductId(), 2);
        check("6th checkout fails when queue is full", store.checkout() == null);
        check("Stock remains 15 when checkout fails", item.getStock() == 15);
        check("Cart not cleared when checkout fails", !store.getCart().isEmpty());

        System.out.println("Pending orders before processing:");
        store.getPendingOrders().display();

        // Process 2 orders
        Order processed1 = store.processNextOrder();
        Order processed2 = store.processNextOrder();
        check("FIFO first processed is 5001", processed1 != null && processed1.getOrderId() == 5001);
        check("FIFO second processed is 5002", processed2 != null && processed2.getOrderId() == 5002);
        check("Stock not deducted again during processing", item.getStock() == 15);
        check("Pending queue size is now 3", store.getPendingOrders().size() == 3);

        store.displayDashboard();
        System.out.println();
    }

    private static void testDeletionRulesAndPriceUpdate() {
        System.out.println("--- 6. Deletion Blocking & Price/Stock Update Tests ---");
        ECommerceStore store = new ECommerceStore();
        Product p1 = store.addProduct("Tablet", "Electronics", 300, 5);
        Product p2 = store.addProduct("Case", "Accessories", 20, 5);

        // Block deletion while in cart
        store.addToCart(p1.getProductId(), 1);
        check("Cannot delete product while in cart", !store.removeProduct(p1.getProductId()));

        // Checkout moves p1 into pendingOrders
        store.checkout();
        check("Cannot delete product while in pending order", !store.removeProduct(p1.getProductId()));

        // Process order so p1 is no longer pending
        store.processNextOrder();
        check("Can delete product after pending order is processed", store.removeProduct(p1.getProductId()));
        check("Deleted product removed from hash table", store.getCatalogTable().search(p1.getProductId()) == null);
        check("BST size is 1 after deletion", store.getCatalogBST().size() == 1);

        // Stock & Price updates
        check("Reject negative stock update", !store.updateStock(p2.getProductId(), -5));
        check("Accept valid stock update", store.updateStock(p2.getProductId(), 12) && p2.getStock() == 12);
        check("Reject non-positive price update", !store.updatePrice(p2.getProductId(), 0));
        check("Accept valid price update", store.updatePrice(p2.getProductId(), 35) && p2.getPrice() == 35);
        check("BST still has size 1 after price update reinsertion", store.getCatalogBST().size() == 1);
    }
}
