package DSProject.src.main.java.com.mycompany.ds_project;

// شكل نود مختلفه بنسخدمه جوا كلاس الكارت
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
