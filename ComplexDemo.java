import java.util.Scanner;
class Complex {
    private double real;
    private double imag;

    public void read( Scanner sc){
        System.out.print("Enter real part: ");
        real = sc.nextDouble();
        System.out.print("Enter imaginary part: ");
        imag = sc.nextDouble();  
    }
    public void write(){
        System.out.println(real+ "+" + imag + "i");
    }
    public Complex add(Complex c){
        Complex result = new Complex();
        result.real = this.real + c.real;
        result.imag = this.imag + c.imag;
        return result;
    }
    public Complex multiply(Complex c){
        Complex result = new Complex();
        result.real = this.real * c.real - this.imag * c.imag;
        result.imag = this.real * c.imag + this.imag * c.real;
        return result;
    }
}
public class ComplexDemo{
    public static void main (String args[]){
        Scanner sc = new Scanner(System.in);

        Complex c1 = new Complex();
        Complex c2 = new Complex();

        System.out.println("Enter first complex number: ");
        c1.read(sc);
        System.out.println("Enter second complex number: ");
        c2.read(sc);

        System.out.print("Addition: ");
        c1.add(c2).write();
        System.out.print("Multiplication: ");
        c1.multiply(c2).write();

        sc.close();
    }
}
