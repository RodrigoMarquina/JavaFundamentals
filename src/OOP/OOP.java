/*
So im thinking of doing a java project with all of oop. So maybe start with 2 father classes one abstract and another interface.
Then I can use inheritance and polymorphism to make 2 of each one. Then for these 4 classes I try to use all encapsulation and modifiers
also add enum and finally create objects for each of these and have them interact with each other through methods and attributes.
 */

package OOP;

public class OOP {
    public static void main(String[] args) {
        Fish nemo = new Fish("nemo", 1, Animal.AnimalClass.FISH, "Clownfish");
        nemo.communicate();
        nemo.uniqueAnimalMethod();
        nemo.uniqueFishMethod();
        nemo.GoalOriented();
        nemo.Swimmable();
        Human Steve = new Human("Steve", 39, Animal.AnimalClass.MAMMAL, "Businessman");
        System.out.println("Steve is a " + Steve.animalClass);
        Steve.communicate();
        Steve.uniqueAnimalMethod();
        Steve.goToWork();
        Steve.GoalOriented();
        Steve.Swimmable();
        Steve.Walkable();
    }
}
