class Product {
<<<<<<< HEAD
=======

>>>>>>> a2f17a5 (Added Java lab programs)
    int pcode;
    String pname;
    double price;

<<<<<<< HEAD

    Product(int c, String n, double p) {
        pcode = c;
        pname = n;
        price = p;
    }


    void display() {
        System.out.println(pcode + "  " + pname + "  " + price);
    }
}

public class ProductMain {
    public static void main(String[] args) {

        Product p1 = new Product(201, "Laptop", 45000);
        Product p2 = new Product(202, "Mouse", 500);
        Product p3 = new Product(203, "Keyboard", 1200);

        Product lowest = p1;

        if (p2.price < lowest.price)
            lowest = p2;
        if (p3.price < lowest.price)
            lowest = p3;

        System.out.println("Product with lowest price:");
        lowest.display();
    }
}

=======
    Product(int pcode, String pname, double price) {
        this.pcode = pcode;
        this.pname = pname;
        this.price = price;
    }

    public static void main(String[] args) {

        Product p1 = new Product(1, "Product 1", 100.50);
        Product p2 = new Product(2, "Product 2", 150.75);
        Product p3 = new Product(3, "Product 3", 80.25);

        Product cheapest;

        if (p1.price < p2.price && p1.price < p3.price) {
            cheapest = p1;
        } else if (p2.price < p1.price && p2.price < p3.price) {
            cheapest = p2;
        } else {
            cheapest = p3;
        }

        System.out.println("Cheapest product is "
                + cheapest.pname
                + " with price "
                + cheapest.price);
    }
}
>>>>>>> a2f17a5 (Added Java lab programs)
