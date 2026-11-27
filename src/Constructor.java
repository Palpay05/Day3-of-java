public class Constructor {
    public static void main(String[] args) {
        int sum = 0;
        Arithmetic obj = new Arithmetic(30,40);
        sum = obj.addition(10,20);
        System.out.println("Output :"+ sum);
    }
}

class Arithmetic{
    int multiply =1;
    Arithmetic(){
        System.out.println("Inside the Default COnstructor.");
    }
    Arithmetic(int x, int y){
        System.out.println("Inside the parameterized Constructor.");
    }
    int addition(int a, int b){
        return a+b;
    }
}