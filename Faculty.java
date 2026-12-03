public class Faculty extends User{

    public String degn;
    public int exp;

    public Faculty(int id, String name, String email, String degn, int exp){
        super(id, name, email);
        this.degn = degn;
        this.exp = exp;
    }

    public void getDetails(){
        System.out.println("These are the details of Faculty");
    }
}
