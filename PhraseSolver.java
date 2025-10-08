/*
 * Activity 2.2.2
 *
 *  The PhraseSolver class the PhraseSolverGame
 */
import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;
  
public class PhraseSolver
{
  /* your code here - attributes */
  Board board = new Board();
  Player player = new Player();
  String guess = "";
  
  

  /* your code here - constructor(s) */ 

  public void play()
  {
    
   
    boolean didHeSurviveTheRodeo = false;//confirmation of entering the final guess
    Scanner input = new Scanner(System.in);
    ArrayList<String> names = new ArrayList<String>();
    ArrayList<String> lettersUsed = new ArrayList<String>();
    double points = 0.0;
    

    //beginning of the game
    System.out.println("Welcome to Hangman...");
    System.out.println("In this game, you can guess by letter or you can guess the phrase, but beware...Guessing the phrase will terminate the game (so either you win or lose in that moment)");
    System.out.println("For every letter/guess you get correct, you will gain points and for every letter/guess you get incorrect, you lose points");
    System.out.println("If you win the game, you will get points as well. If you lose the game, you will lose points.");
    int players = player.playerCount();//asks the player count

    for(int i = 0; i < players; i++){//will get all players names and put it in an Array in order to use it later

      System.out.println("Enter name: ");
      String name = player.getName(input.nextLine());
      names.add(name);

    }
    
    
    
    
    if(players > 1){//if there are more than one players
      System.out.println("The first person will play and once they lose/win, the next person can go.");
    }

    for(int i = 0; i < players; i++){//makes sure to loop for every player

      board.split();//separation to provide more room

      System.out.println("Ok. Good luck. "+names.get(i)+", it is your turn.");//calls the person by their name
      System.out.println("You have "+points+" points.");
      board.showHangMan();
      while (true) 
      {
      
      System.out.println("Enter a letter or the full phrase...");
      
      guess = input.nextLine();


      while(lettersUsed.contains(guess)){//makes sure no duplicate guesses are made
        System.out.println("You've already used this guess. Try again");
        guess = input.nextLine();
      }
      

      if (guess.length() >= 2) {//if the user enters more than 2 characters, they will be prompted to do the final guess
        didHeSurviveTheRodeo = board.ultimateGuess(guess);
      }
      else if(board.guessLetter(guess)){
        System.out.println("Congratulations, you guessed correctly");//if their one letter guess is correct
        points++;
        System.out.println("You have "+points+" points");
        board.minorSplit();
      }
      else{
        System.out.println("You guessed incorrectly");//if their one letter guess is incorrect
        points--;
        System.out.println("You have "+points+" points");
        board.minorSplit();
      }


      if(board.misclick==true){//if they were prompted to the final guess but then backed out becuase they wanted to keep one-letter guessing
        board.split();
        System.out.println("You got lucky this time but remember...");
        System.out.println("By entering more than one letter, you will be prompted to guess the whole thing");
        board.split();
      }
      else if(didHeSurviveTheRodeo == true && board.lastGuess==true){//if they guessed correctly their final guess
        board.split();
        points+=15;
        System.out.println("Congratulations...YOU HAVE WON");
        System.out.println("The phrase was: \n"+board.returnPhrase());
        System.out.println("You finished with "+points+" points.");


        break;//ends game
      }
      else if(didHeSurviveTheRodeo == false && board.lastGuess == true){//if they guessed incorrectly their final guess
        board.split();
        points-=20;
        System.out.println("Unfortunately, you have lost");
        System.out.println("The correct phrase was: \n"+board.returnPhrase());
        System.out.println("You finished with "+points+" points.");


        break;//ends game
      }
      
      lettersUsed.add(guess);

      board.showHangMan();//shows the hangman

      
    }

    //resets the game variables
    points = 0.0;
    didHeSurviveTheRodeo = false;
    board.resetGame();
    board.newPhrase();
  }
   
  }
  
}