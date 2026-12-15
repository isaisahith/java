package Factory;

public class Userfactory {
    public static User getUser(String u){
        User user = null;
        if(u =="admin"){
            user = new Admin();
        }else if(u=="support"){
            user = new Support();
        }else if(u =="tech") {
            user = new Technician();
        }
        return user;
    }
}
