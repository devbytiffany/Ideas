package Animal;

public class MainPoly {
    public static void main (String[] args){
        Animal[] animals = new Animal[2];
        animals[0]= new Dog("Rex");
        animals[1]=new Cat("Whiskers");

        for (Animal a: animals){
            a.eat();
            a.makeSound();
        }
    }
}
