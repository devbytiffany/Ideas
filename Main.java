public class Main {
    public static void main(String[] args) {
        // creating an object (also called "instantiating")
        Dog rex = new Dog();
        rex.name = "Rex";
        rex.breed = "Labrador";
        rex.age = 3;

        rex.bark(); // Rex says: Woof!

        Dog buddy = new Dog();
        buddy.name = "Buddy";
        buddy.breed = "Poodle";
        buddy.age = 5;

        buddy.bark(); // Buddy says: Woof!
    }
}