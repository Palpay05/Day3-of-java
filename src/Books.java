public class Books{
    public static void main(String[] args){
        Book b1 = new Book("Mindset","Carol Dweck", 500);
        b1.displaydetails();
    }
}

class Book{
    String title;
    String name;
    int price;


    Book(String title, String name,int price){
        this.title = title;
        this.name = name;
        this.price= price;
    }

    void displaydetails(){
        System.out.println("Author:"+name+"\nTitle of the book :"+title+"\nPrice :"+price);
    }
}