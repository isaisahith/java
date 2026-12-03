public class Student extends User{

    private int year;
    private int rank;
    private String dept;

    public Student(int id, String name, String email, String dept, int year, int rank){
        this.year = year;
        this.dept = dept;
        this.rank = rank;
        super(id, name, email);

    }

    public void  getDetails(){
        System.out.println("These are the details of student");
    }

}














// access modifiers

// private -> only inside the class
// default -> can access inside the same class + same package
// protected -> can access inside the same class + same package + outside the package but oly child class
// public -> anywhere + anyone

// Four pillars of OOP
// Abstraction -> hiding the implementation details and showing only essential information or required details
// Encapsulation -> Wrapping or holding the data or entity and hiding the confidential information
// Inheritance
// Polymorphism

// constructors -> are the functions which actually builds the objects

// public Student(){
//}


