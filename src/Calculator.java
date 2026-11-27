public class Calculator {
    public static void main(String[] args) {
        Operation OP1 = new Operation(25, 0);
        System.out.println(OP1.divide());
        System.out.println(OP1.add());
    }
}

class Operation{
    double a;
    double b;

    Operation(){
        this(1,1);
    }

    Operation(double a){
        this(a,a);
    }
    Operation(double a, double b){
        this.a = a;
        this.b = b;
    }

    double add(){
        return a+b;
    }
    double sub(){
        return a-b;
    }
    double multi(){
        return a*b;
    }
    double divide() {
        if (b == 0) {
            System.out.println("Error: Cannot divide by zero.");
            return 0; // Or return Double.NaN; to represent an invalid result
        }
        return a / b;
    }


}