import java.util.Scanner;

public class SimpleQuiz {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int counter = 0;
        System.out.println("Hello!, welcome to the \"Easy\" Quiz!");
        System.out.println("Please enter your name: ");
        String name = input.nextLine();
        System.out.println("Hello, " + name + "!");

        System.out.println("What is the capital of France?");
        String capital = input.nextLine();

        if (capital.equalsIgnoreCase("Paris")){
            System.out.println("Correct!");
            counter++;
        } else {
            System.out.println("Wrong!");

        }
        System.out.println("How many legs does a spider have?");
        int legs = input.nextInt();
        input.nextLine();

        if (legs == 8){
            System.out.println("Correct!");
            counter++;
        }
        else {
            System.out.println("Wrong!");
        }

        System.out.println("Ok, last one  " + name + " What is the term for the fear of long words" + ", which ironically is one of the longest words in the English language?");
        String hard = input.nextLine();

        if (hard.equalsIgnoreCase("Hippopotomonstrosesquipedaliophobia")) {
            System.out.println("Correct!");
            counter++;
        }
        else{
            System.out.println("Wrong!");
        }
        //final tally!

        System.out.println("You got " + counter + "/3 Correct");
        if(counter >= 2) {
            System.out.println("Good job!");
        }
        else{
            System.out.println("Better luck next time!");
        }
    }
}