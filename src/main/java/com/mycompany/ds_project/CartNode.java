package DSProject.src.main.java.com.mycompany.ds_project;

public class CartNode {

    int productId;
    int quantity;
    CartNode next;

    public CartNode(int productId, int quantity) {
        this.productId = productId;
        this.quantity = quantity;
        this.next = null;
    }
}
