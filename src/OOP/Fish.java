package OOP;

public class Fish extends Animal implements Swimmable {
    String fishType;

    public Fish(String name, int age, AnimalClass animalClass, String fishType) {
        super(name, age, animalClass);
        this.fishType = fishType;
    }
    public void uniqueFishMethod(){
        System.out.println("This method is unique to fish class!");
    }

    @Override
    public void communicate(){
        super.communicate();
        System.out.println("Glu Glu");
    }

    @Override
    public void uniqueAnimalMethod() {
        System.out.println("I overrode the animal method in the fish class!");
    }

    @Override
    public void Swimmable() {
        System.out.println("The fish is swimming to the coral");
    }

    @Override
    public void GoalOriented() {
        System.out.println("Im going into the coral to eat");
    }
}
