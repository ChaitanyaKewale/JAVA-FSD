class Product {
    int id;
    String name;
    double price;

    Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }
    void show() {
        System.out.print(id + " " + name + " " + price); }
}
class Electronics extends Product {
    int warranty;

    Electronics(int id, String name, double price, int w) {
        super(id, name, price);
        this.warranty = w;
    }
    void show() {
        super.show();
        System.out.println(" Warranty: " + warranty); }
}
class Clothing extends Product {
    String size;

    Clothing(int id, String name, double price, String s) {
        super(id, name, price); this.size = s;
    }
    void show() {
        super.show();
        System.out.println(" Size: " + size); }
}
public class Pract5_1 {
    public static void main(String[] args) {
        new Electronics(101, "TV", 500, 12).show();
        new Clothing(102, "Shirt", 20, "M").show();
    }
}