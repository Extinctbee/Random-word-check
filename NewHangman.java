import java.util.ArrayList;
import java.util.Scanner;
import java.util.Random;
public class NewHangman {

    public static void main(String[] args) {
        Random Rword = new Random();
        String[] list = {"marvel","bucky","easy","lol","color","address"};
       // String hiddenword = list[Rword.nextInt(list.length)];
        Scanner keyboard = new Scanner(System.in);
        int i = 0;

        char contin = 'y';
        boolean wonGame = false;
       // char[] w = hiddenword.toCharArray();
      //  char[] d= hiddenword.toCharArray();
      //  for(i=0; i<d.length;i++) {
         //   d[i]='_';
      //  }
        boolean correct = false;
        ArrayList<Character> guessList = new ArrayList<>();

        char guess = 'g';




            do{
                System.out.println("hello?!");
                guessList.clear();
                System.out.println("Enter a guess:");
                wonGame = false;
                int lives = 3;
                String hiddenword = list[Rword.nextInt(list.length)];
                char[] w = hiddenword.toCharArray();
                char[] d= hiddenword.toCharArray();
                for(i=0; i<d.length;i++) {
                    d[i]='_';
                }
                while((wonGame!=true)&&(lives>0)) {


                    correct = false; //intializes correct guess and wonGame state as false so game can start

                    System.out.println("Lives:" + lives);
                    System.out.println("guesses:");
                    for (i = 0; i < guessList.size(); i++) {
                        System.out.println(guessList.get(i));
                    } //prints out all the guesses the user makes
                    for (i = 0; i < d.length; i++) {
                        System.out.print(d[i]);
                        System.out.print(" ");
                    }
                    System.out.println();
                    guess = keyboard.nextLine().charAt(0);
                    if (!guessList.contains(guess)) {
                        guessList.add(guess); //adds the guess the user makes to the guest that letter
                    } else {
                        System.out.println("you have already guessed this letter");
                        continue; // tells them they already guessed a letter and skips re adding it
                    }
                    for (i = 0; i < d.length; i++) {
                        if (guess == w[i]) { // checks if the guess is equal to the random hidden word list
                            d[i] = guess; // changes underscore into the correct letter
                            correct = true; //if satisfied the guess is set as correct
                        }
                    }
                    if (correct == true) { //if correct is true then it starts checking if all the letters
                        // match the hidden word
                        wonGame = true;
                        for (i = 0; i < d.length; i++) {
                            if (d[i] != w[i]) {
                                wonGame = false;

                            }

                        }
                        if (wonGame == true) {
                            System.out.println("you won");
                            //   break;
                        }
                    } else {
                        lives--;
                    }
                    if (lives == 0) {

                        System.out.println("you lost");
                        //   break;


                    }
                }
                System.out.println("do you want to play again? (Y/N)");
                contin = keyboard.nextLine().toUpperCase().charAt(0);
                if (contin == 'N') {
                    System.out.println("Thanks for playing!");

                }
                else if (!(contin == 'Y')||(contin == 'N')) {

                    System.out.println("Invalid input");
                    contin = keyboard.nextLine().toUpperCase().charAt(0);
                }
            }while(contin=='Y');






    }
}