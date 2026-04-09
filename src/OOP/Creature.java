package OOP;

public abstract class Creature {
    String name;
    int age;

    public Creature(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void communicate(){
        System.out.println("The creature is trying to communicate!");
    }
}
