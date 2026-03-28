public class ComplexNumber {
<<<<<<< HEAD
=======

>>>>>>> a2f17a5 (Added Java lab programs)
    double real, img;

    ComplexNumber(double r, double i) {
        this.real = r;
        this.img = i;
    }
<<<<<<< HEAD
    ComplexNumber() { }
=======

    ComplexNumber() {
    }
>>>>>>> a2f17a5 (Added Java lab programs)

    ComplexNumber sum(ComplexNumber c1, ComplexNumber c2) {
        ComplexNumber temp = new ComplexNumber();
        temp.real = c1.real + c2.real;
        temp.img = c1.img + c2.img;
        return temp;
    }

    public static void main(String args[]) {
<<<<<<< HEAD
        ComplexNumber c1 = new ComplexNumber(2.3, 5.2);
        ComplexNumber c2 = new ComplexNumber(3.2, 3.5);
        ComplexNumber temp1 = new ComplexNumber();

=======

        ComplexNumber c1 = new ComplexNumber(2.3, 5.2);
        ComplexNumber c2 = new ComplexNumber(3.2, 3.5);

        ComplexNumber temp1 = new ComplexNumber();
>>>>>>> a2f17a5 (Added Java lab programs)
        temp1 = temp1.sum(c1, c2);

        System.out.println("Sum is " + temp1.real + " + i" + temp1.img);
    }
}
<<<<<<< HEAD

=======
>>>>>>> a2f17a5 (Added Java lab programs)
