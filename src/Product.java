public class Product {
    public static void main(String[] args) {
        Prod p1 = new Prod("Laptop",50000);
        Prod p2 = new Prod("Mobile",5000);
        Prod p3 = new Prod("Chocolates");

        p1.display();
        p2.display();
        p3.display();
    }
}

class Prod{
    String name;
    double price;

    Prod(){
        System.out.println("Hello, No Products");
    }

    Prod(String name){
        this(name, 0.0);
    }

    Prod(String name, double price){
        this.name = name;
        this.price = price;
    }

    void display(){
        System.out.println("Product "+ name+" costs rupees :"+ price);
    }

}