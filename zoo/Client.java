package zoo;

import java.util.ArrayList;
import java.util.List;

public class Client {
    public static void main(String[] args){


        Lion l = new Lion();
        Tiger t = new Tiger();
        Monkey m = new Monkey();
        List<Animal> animals = List.of(l, t, m);

        for(Animal a: animals){
            a.makeSound();
        }
    }
}

// OOP says that
// abstraction-> showing only the necessary features and hiding the internal complex logics
// we can achieve abstractions by keeping the logic inside the child class and exposing the function signature alone



