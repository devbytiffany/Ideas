package Animal;

public class MainAnimal {
    public static void main(String [] args){
        Dog rex = new Dog("Rex");
        Cat whiskers = new Cat("Whiskers");

        rex.eat();
        rex.makeSound();

        whiskers.eat();
        whiskers.makeSound();
        
    }
}
