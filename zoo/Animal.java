package zoo;

public abstract class Animal {
    //This function is different to each animal
    public abstract void makeSound();

    //There is no need to override this function - because the functionality is same
    public void eat(){
        System.out.println("Animal is eating");
    }
}

// abstract

// there are two types of functions
// 1. concrete functions
// 2. abstract functions

// Interfaces



