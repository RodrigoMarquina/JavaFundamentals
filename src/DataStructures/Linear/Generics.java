package DataStructures.Linear;

public class Generics<T> {
    T inside;

    public Generics(T value){
        this.inside = value;
    }

    public T getInside(){
        return inside;
    }

    public void setInside(T value){
        inside = value;
    }

    public static void main(String[] args) {
        Generics<Integer> boxInt = new Generics<>(5);
        Generics<String> boxString = new Generics<>("Generic String");
        boxInt.setInside(9);
        boxString.setInside("I changed the string");
        System.out.println(boxInt.getInside());
        System.out.println(boxString.getInside());
    }
}
