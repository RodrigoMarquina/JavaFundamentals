/*
With this project I want to use all the basics to make a project of my notes.
The main goal is to make a video game using only simple concepts.
This game will be a trivia with cultural questions and at the end the score will be displayed.
It will also be a great learning experience since I won't use POO. This will limit me and I will
later have something to compare it with when I start POO.
*/

package Basics;
import java.util.Scanner;
import java.io.File;  // Import the File class
import java.io.FileNotFoundException;  // Import this class to handle errors

class Basics{
    static Scanner input = new Scanner(System.in);
    static int option;
    static int score;

    public static void main(String[] args) {
        System.out.println("Please write your name: ");
        String name = input.nextLine();
        System.out.println("Welcome to Marquina's Trivia! Hope you studied " + name);
        String[] questions = new String[5];
        int[] answers = new int[5];
        try {
            File myObj = new File("questions.txt");
            Scanner myReader = new Scanner(myObj);
            for(int i = 0; i < 10; i++) {
                if(i % 2 == 0){
                    questions[i/2] = myReader.nextLine();
                    System.out.println("1" + i);
                }
                else{
                    answers[i/2] = Integer.parseInt(myReader.nextLine());
                    System.out.println("2" + i);
                }
            }
            myReader.close();
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
        for(int i = 0; i < 5; i++){
            option = 0;
            do {
                System.out.println("Question number " + (i+1));
                System.out.println(questions[i]);
                option = input.nextInt();
            } while (option < 1 || option > 4);
            if(option == answers[i]){
                score+=1;
                if(i < 4){
                    System.out.printf("Correct! Your current score is: " + score + "\n");
                } else{
                    System.out.printf("Correct! Your final score is: " + score + "\n");
                }
            } else {
                System.out.println("Incorrect! Score: " + score);
            }
        }
    }
}