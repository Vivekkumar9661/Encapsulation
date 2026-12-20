
public class ProductManagement {

    private int productId;
    private String productName;
    private double price;
    private int quantity;

    public ProductManagement(int productId, String productName, double price, int quantity) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public String getproductName() {
        return productName;
    }

    public void setproductName(String productName) {
        this.productName = productName;
    }

    public double getprice() {
        return price;
    }

    public void setprice(double price) {
        this.price = price;
    }

    public int getquantity() {
        return quantity;
    }

    public void setquantity(int quantity) {
        if (quantity > 0) {
            this.quantity = quantity;
        } else {
            System.out.println("shop more ");
        }
    }

    public double calculateTotal() {
        return price * quantity;
    }

    public double calculateDiscount() {
        double total = calculateTotal();

        if (total >= 5000) {
            return total * 10 / 100;
        } else {
            return 0;
        }
    }

    public double calculateFinalAmount() {
        return calculateTotal() - calculateDiscount();
    }

    public void displayDetails() {
        System.out.println("Product ID :-" + this.productId);
        System.out.println("Product Name :-" + this.productName);
        System.out.println("Price :- " + this.price);
        System.out.println("product Quantity :- " + this.quantity);
        System.out.println("Total Amount :- " + calculateTotal());
        System.out.println("Discount :- " + calculateDiscount());
        System.out.println("Final Amount :- " + calculateFinalAmount());
    }

    public static void main(String[] args) {
        ProductManagement p1 = new ProductManagement(102, "Headphone", 2000, 3);

        p1.displayDetails();
    }
}
