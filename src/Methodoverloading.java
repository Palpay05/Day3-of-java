//methodoverloading is a compile time polymorphism, as it gives error when we compile it, not on run time.

public class Methodoverloading {
    public static void main(String[] args) {
        OverloadMethod obj = new OverloadMethod();
        int sum = obj.addition(10,20);
    }
}

class OverloadMethod{
    int addition(int a, int b){
        return a+b;
    }
    OverloadMethod(){
        System.out.println("Inside the Default Constructor.");
    }
    int addition(int a, int b, int c){
        return a+b+c;
    }
    double addition(int a, int b, int c,int d){
        return a+b+c;
    }
    double addition(float a, float b, float c){
        return a+b+c;
    }
}