public class calculator {

    public static void main(String[] args) {
        calculator calc = new calculator();
        calc.addition(10, 5);
        calc.subtraction(10, 5);
        calc.multiplication(10, 5);
        calc.division(10, 5);
    }

    public double addition(double a, double b) {
        System.out.println("Add: " + (a + b));
        return a + b;
    }

    public double subtraction(double a, double b) {
        System.out.println("Sub: " + (a - b));
        return a - b;
    }

    public double multiplication(double a, double b) {
        System.out.println("Mul: " + (a * b));
        return a * b;
    }

    public double division(double a, double b) {
        if (b == 0) {
            System.out.println("Division isn't possible");
            return 0;
        }
        System.out.println("Div: " + (a / b));
        return a / b;
    }
}
