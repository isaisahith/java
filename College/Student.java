package College;

public class Student extends User{

    private int year;

    public Student(String name, String email, String dept, int year){
        this.year = year;
        super(name, email, dept);
    }

    public void attendClass(){
        System.out.println(this.getName() + " has attended the class");
    }
}
