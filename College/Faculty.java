package College;

public class Faculty extends User{

    private String role;

    public Faculty(String name, String email, String dept, String role){
        super(name, email, dept);
    }

    public void takeClass(){
        System.out.println(this.getName()+" has taken the class");
    }

    public void attendClass(){
        System.out.println(this.getName() + " has attended the class");
    }
}
