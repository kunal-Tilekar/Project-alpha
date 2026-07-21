import java.util.Scanner;
import java.util.Random;

public class game {
    static void main(String[] args) {

        Random r = new Random();
        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to the number guessing game!!");

        System.out.println("Would you like to play the game? (y/n)");
        String select = sc.nextLine();

        if(select.equals("y")){

            int die = r.nextInt(1,101);
            System.out.println("Im thinking of a number between 1 and 100");
            System.out.println("There are three difficulties: easy(10 tries), medium(5 tries) and difficult(3 tries)");
            System.out.println("Please select a difficulty (1,2,3)");
            int difficulty = sc.nextInt();

            System.out.println(die);

            int chances = 0;

            if(difficulty == 1){
                System.out.println("You get 10 tries!");
                chances  = 10;

            }
            if(difficulty == 2){
                System.out.println("You get 5 tries!");
                chances = 5;

            }
            if(difficulty == 3){
                System.out.println("You get 3 tries!");
                chances = 3;
            }








        }
        if(select.equals("n")){
            System.out.println("Thanks for visiting!!");
        }
        else{
            System.out.println("Please select between (y/n)!!");
        }






sc.close();
    }
}
