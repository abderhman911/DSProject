package DSProject. src.main. java. com. mycompany .ds_project;

public class ProductBST {

    private BSTNode root;

    public ProductBST() {
        root = null;
    }

    private int compare(Product a, Product b) {

        if (a.getPrice() < b.getPrice()) {
            return -1;
        }

        if (a.getPrice() > b.getPrice()) {
            return 1;
        }

        if (a.getProductId() < b.getProductId()) {
            return -1;
        }

        if (a.getProductId() > b.getProductId()) {
            return 1;
        }

        return 0;
    }

    public void insert(Product product) {
        root = insertRecursive(root, product);
    }

    private BSTNode insertRecursive(BSTNode current, Product product) {

        if (current == null) {
            return new BSTNode(product);
        }

        int result = compare(product, current.product);

        if (result < 0) {
            current.left = insertRecursive(current.left, product);
        } else if (result > 0) {
            current.right = insertRecursive(current.right, product);
        }

        return current;
    }

    public void delete(int price, int productId) {

        Product target = new Product(productId, "", "", price, 0);

        root = deleteRecursive(root, target);
    }

    private BSTNode deleteRecursive(BSTNode current, Product target) {

        if (current == null) {
            return null;
        }

        int result = compare(target, current.product);

        if (result < 0) {

            current.left = deleteRecursive(current.left, target);

        } else if (result > 0) {

            current.right = deleteRecursive(current.right, target);

        } else {

            if (current.left == null && current.right == null) {
                return null;
            }

            if (current.left == null) {
                return current.right;
            }

            if (current.right == null) {
                return current.left;
            }

            BSTNode successor = findMinNode(current.right);

            current.product = successor.product;

            Product successorProduct = successor.product;

            current.right = deleteRecursive(current.right, successorProduct);
        }

        return current;
    }

    private BSTNode findMinNode(BSTNode current) {

        while (current.left != null) {
            current = current.left;
        }

        return current;
    }

    public void searchPrice(int targetPrice) {
        searchPriceRecursive(root, targetPrice);
    }

    private void searchPriceRecursive(BSTNode current, int targetPrice) {

        if (current == null) {
            return;
        }

        int price = current.product.getPrice();

        if (targetPrice < price) {

            searchPriceRecursive(current.left, targetPrice);

        } else if (targetPrice > price) {

            searchPriceRecursive(current.right, targetPrice);

        } else {

            searchPriceRecursive(current.left, targetPrice);

            System.out.println(current.product);

            searchPriceRecursive(current.right, targetPrice);
        }
    }

    public void searchRange(int minPrice, int maxPrice) {

        searchRangeRecursive(root, minPrice, maxPrice);
    }

    private void searchRangeRecursive(BSTNode current, int minPrice, int maxPrice) {

        if (current == null) {
            return;
        }

        int price = current.product.getPrice();

        if (price > minPrice) {
            searchRangeRecursive(current.left, minPrice, maxPrice);
        }

        if (price >= minPrice && price <= maxPrice) {
            System.out.println(current.product);
        }

        if (price < maxPrice) {
            searchRangeRecursive(current.right, minPrice, maxPrice);
        }
    }

    public Product findClosest(int budget) {

        return findClosestRecursive(root, budget, null);
    }

    private Product findClosestRecursive(BSTNode current, int budget, Product best) {

        if (current == null) {
            return best;
        }

        Product candidate = current.product;

        if (best == null) {

            best = candidate;

        } else {

            long currentDifference = Math.abs((long) candidate.getPrice() - budget);

            long bestDifference = Math.abs((long) best.getPrice() - budget);

            if (currentDifference < bestDifference
                    || (currentDifference == bestDifference
                    && (candidate.getPrice() < best.getPrice()
                    || (candidate.getPrice() == best.getPrice()
                    && candidate.getProductId() < best.getProductId())))) {

                best = candidate;
            }
        }

        if (budget < candidate.getPrice()) {

            return findClosestRecursive(current.left, budget, best);

        } else if (budget > candidate.getPrice()) {

            return findClosestRecursive(current.right, budget, best);

        } else {

            return candidate;
        }
    }

    public void topKCheapest(int k) {

        int[] printed = {0};

        topKCheapestRecursive(root, k, printed);
    }

    private void topKCheapestRecursive(BSTNode current, int k, int[] printed) {

        if (current == null || printed[0] >= k) {
            return;
        }

        topKCheapestRecursive(current.left, k, printed);

        if (printed[0] < k) {
            System.out.println(current.product);
            printed[0]++;
        }

        topKCheapestRecursive(current.right, k, printed);
    }

    public void topKExpensive(int k) {

        int[] printed = {0};

        topKExpensiveRecursive(root, k, printed);
    }

    private void topKExpensiveRecursive(BSTNode current, int k, int[] printed) {

        if (current == null || printed[0] >= k) {
            return;
        }

        topKExpensiveRecursive(current.right, k, printed);

        if (printed[0] < k) {
            System.out.println(current.product);
            printed[0]++;
        }

        topKExpensiveRecursive(current.left, k, printed);
    }

    public void inorder() {
        inorderRecursive(root);
    }

    private void inorderRecursive(BSTNode current) {

        if (current == null) {
            return;
        }

        inorderRecursive(current.left);

        System.out.println(current.product);

        inorderRecursive(current.right);
    }

    public void inorderDescending() {
        inorderDescendingRecursive(root);
    }

    private void inorderDescendingRecursive(BSTNode current) {

        if (current == null) {
            return;
        }

        inorderDescendingRecursive(current.right);

        System.out.println(current.product);

        inorderDescendingRecursive(current.left);
    }

    public void preorder() {
        preorderRecursive(root);
    }

    private void preorderRecursive(BSTNode current) {

        if (current == null) {
            return;
        }

        System.out.println(current.product);

        preorderRecursive(current.left);

        preorderRecursive(current.right);
    }

    public void postorder() {
        postorderRecursive(root);
    }

    private void postorderRecursive(BSTNode current) {

        if (current == null) {
            return;
        }

        postorderRecursive(current.left);

        postorderRecursive(current.right);

        System.out.println(current.product);
    }

    public Product findMin() {

        if (root == null) {
            return null;
        }

        BSTNode current = root;

        while (current.left != null) {
            current = current.left;
        }

        return current.product;
    }

    public Product findMax() {

        if (root == null) {
            return null;
        }

        BSTNode current = root;

        while (current.right != null) {
            current = current.right;
        }

        return current.product;
    }

    public int height() {
        return heightRecursive(root);
    }

    private int heightRecursive(BSTNode current) {

        if (current == null) {
            return 0;
        }

        int leftHeight = heightRecursive(current.left);

        int rightHeight = heightRecursive(current.right);

        return 1 + Math.max(leftHeight, rightHeight);
    }

    public int size() {
        return sizeRecursive(root);
    }

    private int sizeRecursive(BSTNode current) {

        if (current == null) {
            return 0;
        }

        return 1 + sizeRecursive(current.left) + sizeRecursive(current.right);
    }

    public int countLeaves() {
        return countLeavesRecursive(root);
    }

    private int countLeavesRecursive(BSTNode current) {

        if (current == null) {
            return 0;
        }

        if (current.left == null && current.right == null) {
            return 1;
        }

        return countLeavesRecursive(current.left)
                + countLeavesRecursive(current.right);
    }

    public void display() {

        if (root == null) {
            System.out.println("Tree is empty.");
            return;
        }

        displayRecursive(root, 0);
    }

    private void displayRecursive(BSTNode current, int level) {

        if (current == null) {
            return;
        }

        displayRecursive(current.right, level + 1);

        for (int i = 0; i < level; i++) {
            System.out.print("    ");
        }

        System.out.println(
                current.product.getProductId()
                + " - " + current.product.getName()
                + " ($" + current.product.getPrice() + ")"
        );

        displayRecursive(current.left, level + 1);
    }
}