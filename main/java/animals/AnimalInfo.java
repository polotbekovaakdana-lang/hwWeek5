package animals;

public class AnimalInfo {
    static void main() {
        Animals animals = new Animals();

        Animals cat = new Cat();
        cat.animalSound();

        Animals cow = new Cow();
        cow.animalSound();

        Animals dog = new Dog();
        dog.animalSound();
    }
}
