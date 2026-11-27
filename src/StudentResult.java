class StudentResult{
    String name;
    int rollNo;
    int[] marks;

    StudentResult(String name, int rollNo, int[] marks){
        this.name = name;
        this.rollNo = rollNo;
        this.marks= marks;
    }

    int calculateTotal(){
        int total = 0;
        for(int mark : marks){
            total+= mark;
        }return total;
    }
    double calculateAverage(){
        return (double) calculateTotal()/ marks.length;
    }

    void displayResult(){
        System.out.println("Name: "+ name);
        System.out.println("Roll No: "+ rollNo);
        System.out.println("Total: "+ calculateTotal());
        System.out.println("Average: "+ calculateAverage());
    }
}

//public class StudentResult {
//    public static void main(String[] args) {
//
//    }
//}