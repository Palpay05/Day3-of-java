public class Student1 {
    public static void main(String[] args) {
        Student S1 = new Student("Vikas",35,"Comps");
        Student S2 = new Student("Prathamesh", 40,"Comps");

        System.out.println("The details of the first student is :"+ S1.Name1());
        System.out.println("The details of the first student is :"+ S1.rollNo1());
        System.out.println("The details of the first student is :"+ S1.Branch1());
    }
}

class Student{
        String Name;
        int rollNo;
        String Branch;

        Student(String Name ,int rollNo, String Branch){
            this.Name= Name;
            this.rollNo=rollNo;
            this.Branch= Branch;
        }

        String Name1(){
  //          System.out.println("The name of the student is :"+ Name);
            return Name;
        }

        double rollNo1(){
   //         System.out.println("The RollNo of the student is :"+ rollNo);
            return rollNo;
        }
        String Branch1(){
    //        System.out.println("The Branch of the student is : "+ Branch);
            return Branch;
        }




}