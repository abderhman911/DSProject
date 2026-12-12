package DSProject.src.main.java.com.mycompany.ds_project;

public class Product {

    //  الvariables اللي بنخزن فيها بيانات كل منتج
    private int productId;  // رقم المنتج
    private String name;    // اسم المنتج
    private String category; // نوع المنتج
    private int price;     // سعر المنتج
    private int stock;     // الكمية في المخزن

    // constructor بيشتغل أول ما نعمل Object جديد
    // وبياخد بيانات المنتج ويحطها في الvariables
    public Product(int productId, String name, String category, int price, int stock) {
        this.productId = productId; 
        this.name = name;
        this.category = category;
        this.price = price;
        this.stock = stock;
    }

    // getter بترجع رقم المنتج
    public int getProductId() {
        return productId;
    }

    // getter بترجع الاسم 
    public String getName() {
        return name;
    }

    // getter بترجع النوع
    public String getCategory() {
        return category;
    }

    // getter بترجع السعر
    public int getPrice() {
        return price;
    }

    // getterبترجع الكميه الموجوده في المخزن
    public int getStock() {
        return stock;
    }

    // setter بتغير سعر المنتج لازم يكون اكبر من صفر
    public void setPrice(int price) {
        if (price > 0) {
            this.price = price;
        }
    }

    // setter بتغير الكميه لازم تكون صفر أو اكبر
    public void setStock(int stock) {
        if (stock >= 0) {
            this.stock = stock;
        }
    }

    // tostring بتحول بيانات المنتج ل string عشان اقدر اعرضها
    @Override
    public String toString() {
        return "Product ID: " + productId +
                "\nName: " + name +
                "\nCategory: " + category +
                "\nPrice: " + price +
                "\nStock: " + stock +
                (stock == 0 ? "\nOut of Stock" : "");
    }
}
