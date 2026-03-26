class Product {
    int pcode;
    String pname;
    double price;

    // Constructor
    Product(int c, String n, double p) {
        pcode = c;
        pname = n;
        price = p;
    }

    // Method to display product
    void display() {
        System.out.println(pcode + "  " + pname + "  " + price);
    }
}

public class ProductMain {
    public static void main(String[] args) {

        Product p1 = new Product(201, "Laptop", 45000);
        Product p2 = new Product(202, "Mouse", 500);
        Product p3 = new Product(203, "Keyboard", 1200);

        // Assume p1 has lowest price initially
        Product lowest = p1;

        if (p2.price < lowest.price)
            lowest = p2;
        if (p3.price < lowest.price)
            lowest = p3;

        System.out.println("Product with lowest price:");
        lowest.display();
    }
}

