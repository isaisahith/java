public class User {
    private int id;
    private String name;
    private String email;

    public User(int id, String name, String email){
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public void greet(){
        System.out.println("Hi, this is "+this.name);
    }

   public void greet(String name){
        System.out.println("Hello "+name+"!! how are you");
   }

   public void getDetails(){
        System.out.println("These are the details of User");
   }
}
