package College;

public class Professor extends User{

    public Professor(String name, String email, String dept){
        super(name, email, dept);
    }
    public void takeClass(){
        System.out.println(this.getName()+" has taken the class");
    }
}
