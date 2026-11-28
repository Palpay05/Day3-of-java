public class Person {
    public static void main(String[] args) {
        pers p1 = new pers("Vikas",21);
        pers p2 = new pers("Batman",8);
        pers p3 = new pers(21);
        pers p4 = new pers();

        p1.display();
        p2.display();
        p3.display();
        p4.display();
    }
}

class pers{
    String name;
    int age;

    pers(){
        this("Unknown",0);
    }
    pers(int age){
        this("Vikas",age);
    }

    pers(String name, int age){
        this.name = name;
        this.age = age;
    }

    void display(){
        System.out.println(name+" is "+age+" years old.");
    }
}