package College;

public abstract class User {
    private String name;
    private String email;
    private String dept;

    public User(String name, String email, String dept){
        this.name = name;
        this.email = email;
        this.dept = dept;
    }

    public String getName(){
        return this.name;
    }
}
