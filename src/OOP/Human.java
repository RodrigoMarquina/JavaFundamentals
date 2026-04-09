package OOP;

public class Human extends Animal implements Walkable, Swimmable {
    String specialization;

    public Human(String name, int age, AnimalClass animalClass, String specialization) {
        super(name, age, animalClass);
        this.specialization = specialization;
    }

    @Override
    public void communicate(){
        super.communicate();
        System.out.println("My specialization is " + specialization);
    }

    @Override
    public void uniqueAnimalMethod(){
        System.out.println("Did you know that humans are animals?");
    }

    public void goToWork(){
        System.out.println("I need to go to work!");
    }

    @Override
    public void Walkable() {
        System.out.println("Im walking into my office");
    }

    @Override
    public void Swimmable(){
        System.out.println("Im swimming into my office (kind of weird)");
    }

    @Override
    public void GoalOriented(){
        System.out.println("I don't even know what im doing with my life");
    }
}
