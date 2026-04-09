package Engineering;
import java.util.Scanner;

public class LogicGates {

    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Power: ");
        boolean power = input.nextBoolean();
        System.out.println("Control A: ");
        boolean controlA = input.nextBoolean();
        System.out.println("Control B: ");
        boolean controlB = input.nextBoolean();
        //System.out.println(XorGate(power, controlA, controlB));
    }

    private static boolean Transistor(boolean power, boolean control){
        return power && control;
    }

    private static boolean NotGate(boolean power, boolean control){
        return power && !control;
    }

    private static boolean OrGate(boolean power, boolean controlA, boolean controlB){
        if(Transistor(power, controlA)){
            return power;
        } else return Transistor(power, controlB);
    }

    private static boolean AndGate(boolean power, boolean controlA, boolean controlB){
        if(Transistor(power, controlA)){
            if(Transistor(power, controlB)){
                return power;
            }
        }
        return false;
    }
/*
    private static boolean XorGate(boolean power, boolean controlA, boolean controlB){
        if(OrGAndGate(power, controlA, controlB))){
            return false;
        } else if ()
        return false;
    }
*/
}
