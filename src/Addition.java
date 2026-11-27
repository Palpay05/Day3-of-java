import java.util.*;
public class Addition {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Two numbers one by one :");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int sum = addition(a,b);
        System.out.println("Addition of two numbers is : " + sum);
    }
     static int addition(int a, int b){
        return a+b;
    }
}

//We use static when we want to call the function without creating an object
//new keyword is used to allocate dynamic memory.