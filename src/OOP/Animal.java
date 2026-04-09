package OOP;

public abstract class Animal extends Creature {
    public enum AnimalClass {
        MAMMAL,
        FISH,
        REPTILE,
        BIRD,
        AMPHIBIAN,
        INSECT
    }
    public AnimalClass animalClass;

    public Animal(String name, int age, AnimalClass animalClass){
        super(name, age);
        this.animalClass = animalClass;
    }

    public void uniqueAnimalMethod(){
        System.out.println("This method is unique to the animal abstract class!");
    }
}
