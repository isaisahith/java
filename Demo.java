import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

public class Demo{
    public static void main(String[] args){


        User u = new User(1, "rahul", "rahul@gmal.com");

        User s = new Student(2, "ram", "ram@gmail.com", "CSE", 2, 2);

        User f = new Faculty(3, "Hari", "hari@gmailcom", "HOD", 20);

        ArrayList<User> arrayList = new ArrayList<>();
        arrayList.add(u);
        arrayList.add(s);
        arrayList.add(f);

        for(User user : arrayList){
            user.getDetails();
        }

    }
}


// Create a class for Point takes two attributes x, y coordinates
// Use contructor to pass the x and y coordinates
// It should have two functions
// 1. calculateDistanceFromOrigin -> distance from origin
// 2. it accepts another point as parameter and calculate the distance between two points

// Create a student class
// Ids of students should be auto incremented
// I should be able to print the number of students created till now

// Polymorphism -> poly + morphism
// polymorphism can be achieved via inheritance

// subtyping-> meaning Parent class can refer to the child class

// polymorphism can be achieved in two ways
// 1. method overloading (compile time polymorphism)
// 2. method overriding  (runtime polymorphism)
