import java.util.*;

class MyClass {

    void area(int x, int y) {
        int a = x * y;
        System.out.println("Area of rectangle: " + a);
    }

    void area(int x) {
        int a = x * x;
        System.out.println("Area of square: " + a);
    }

    void area(double x) {
        double a = Math.PI * x * x;
        System.out.println("Area of circle: " + a);
    }

    void area(double x, double y) {
        double a = 0.5 * x * y;
        System.out.println("Area of triangle: " + a);
    }
}

public class Area {
    public static void main(String args[]) {

        int l, b, ch, wish, s;
        double r, h, b1;

        Scanner sc = new Scanner(System.in);
        MyClass myObj = new MyClass();

        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Area of rectangle");
            System.out.println("2. Area of circle");
            System.out.println("3. Area of square");
            System.out.println("4. Area of triangle");

            System.out.print("Enter your choice: ");
            ch = sc.nextInt();

            switch (ch) {
                case 1:
                    System.out.print("Enter the length of rectangle: ");
                    l = sc.nextInt();
                    System.out.print("Enter the breadth of rectangle: ");
                    b = sc.nextInt();
                    myObj.area(l, b);
                    break;

                case 2:
                    System.out.print("Enter the radius of circle: ");
                    r = sc.nextDouble();
                    myObj.area(r);
                    break;

                case 3:
                    System.out.print("Enter the side of square: ");
                    s = sc.nextInt();
                    myObj.area(s);
                    break;

                case 4:
                    System.out.print("Enter the base of triangle: ");
                    b1 = sc.nextDouble();
                    System.out.print("Enter the height of triangle: ");
                    h = sc.nextDouble();
                    myObj.area(b1, h);
                    break;

                default:
                    System.out.println("Wrong choice..");
            }

            System.out.print("Do you wish to continue (1/0): ");
            wish = sc.nextInt();

        } while (wish == 1);

        sc.close();
    }
}
