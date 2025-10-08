/*
 * Activity 2.2.2
 * 
 * A Player class the PhraseSolverGame
 */
import java.util.InputMismatchException;
import java.util.Scanner;

public class Player
{
  //initial variables
  //private String correctName;
  //private int players;
  private int points;


  Scanner sc = new Scanner(System.in);
  

  public int getPoints(){//will return the points
    return points;
  }
  public String getName(String name){//will get their names
    //System.out.println("Enter name: ");
    
    String correctName = name.substring(0,1).toUpperCase()+ name.substring(1).toLowerCase();//capitalizes correctly

    return correctName;
  }
  public int playerCount(){//will return the playercount
    int players = 1;
    while(true){
      
      System.out.println("How many players will be playing? Enter a number: ");
      try{
        players = sc.nextInt();
        if(players >= 1){break;}//if the integer is greater than one
        else{continue;}//if the integer is less than one
      }
      catch(InputMismatchException e){//if the user types something other than an integer, it will keep looping
        System.out.println("That's not an integer");
        sc.nextLine();
      }
    }
    return players;
  }
  
}