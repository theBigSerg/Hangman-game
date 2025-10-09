/*
 * Activity 2.2.2
 *
 * A Board class the PhraseSolverGame
 */
import java.util.Scanner;
import java.io.File;

public class  Board
{
  private String solvedPhrase ="";
  private String phrase = loadPhrase();
  private int currentLetterValue;
  
  public boolean misclick;
  public boolean lastGuess = false;

  /* your code here - constructor(s) */ 
  
  /* your code here - accessor(s) */
  
  /* your code here - mutator(s)  */
  public void split(){//gives space to breathe
    System.out.println("----------------------------------------\n\n");
  }

  public void minorSplit(){
    System.out.println("\n----------------------------------------\n");
  }

  public String returnPhrase(){//returns the answer phrase
    return phrase;
  }

  public void newPhrase(){//creates a new answer phrase
    phrase = loadPhrase();
  }

  public void showHangMan(){//will show the hangman with underscores
    System.out.println(solvedPhrase);
  }

  public void resetGame(){//resets all the variables
    solvedPhrase = "";
    lastGuess = false;
    misclick = false;

  }

  public boolean ultimateGuess(String guess){//the final guess
    lastGuess = true;
    misclick = false;
    Scanner sc = new Scanner(System.in);
    
    System.out.println("Are you sure you want to do your final guess? (yes/no)");//confirmation that they want to do their last guess
    String finalGuess = sc.nextLine();

    if(finalGuess.toLowerCase().equals("yes")){//if they confirm the final guess
      minorSplit();
      System.out.println("Ok. You WILL conduct your final guess");
      System.out.println("Enter your guess: (Make sure to include the exact phrase including quotations and periods)");
      String theFinal = sc.nextLine();

      if(theFinal.toLowerCase().equals(phrase.toLowerCase())){//if they guessed the final phrase correctly
        System.out.println("You have guessed the phrase correctly");
        return true;
      }
      else{//if they guessed the final phrase incorrectly
        minorSplit();
        System.out.println("You have guessed the phrase incorrectly.");
        return false;
      }

    }
    else{//if they did not confirm that they wanted to do their final guess
      System.out.println("Ok. You will not conduct your final guess");
      misclick = true;
      return false;
    }
    
  }

	public double pointsForLetter(String guess){
		String individualLetters = "abcdefghijklmnopqrstuvwxyz";
		String[] letters = new String[26];
		double[] points = {0.3,1.64,0.88,.57,.2,1.12,1.23,0.4,0.35,16.34,3.06,0.62,1.02,0.37,0.33,1.29,24.50,0.41,0.39,0.27,0.88,2.45,1.02,16.34,1.23,35};

		for(int i = 0; i < 26; i++){
			letters[i] = individualLetters.substring(i,i+1);
			if(letters[i].equals(guess.toLowerCase())){
				return points[i];
			}
		}
		return 0;	
	}

  /* ---------- provided code, do not modify ---------- */
  public void setLetterValue()
  {
    int randomInt = (int) ((Math.random() * 10) + 1) * 100;    
    currentLetterValue = randomInt;
  }

  public boolean isSolved(String guess)
  {
    if (phrase.equals(guess))
    {
      return true;
    }
    return false;
  }

  private String loadPhrase()
  {
    String tempPhrase = "";
    String nonLetters = ".!?\"',";
    
    int numOfLines = 0;
    try 
    {
      Scanner sc = new Scanner(new File("\\\\dohome3.pusd.dom\\Home3$\\Student3\\1949179\\Chrome Downloads\\VS CSA\\CSA_122_CakeMaker\\CSA VS\\src\\PhraseSolver\\phrases.txt"));
      while (sc.hasNextLine())
      {
        tempPhrase = sc.nextLine().trim();
        numOfLines++;
        //System.out.println(tempPhrase);
      }
    } catch(Exception e) { System.out.println("Error reading or parsing phrases.txt"); }
    
		int randomInt = (int) ((Math.random() * numOfLines) + 1);
    //System.out.println(randomInt);
    
    try 
    {
      int count = 0;
      Scanner sc = new Scanner(new File("\\\\dohome3.pusd.dom\\Home3$\\Student3\\1949179\\Chrome Downloads\\VS CSA\\CSA_122_CakeMaker\\CSA VS\\src\\PhraseSolver\\phrases.txt"));
      while (sc.hasNextLine())
      {
        count++;
        //System.out.println(count);
        String temp = sc.nextLine().trim();
        //System.out.println(temp);
        if (count == randomInt)
        {
          tempPhrase = temp;
        }
      }
    } catch (Exception e) { System.out.println("Error reading or parsing phrases.txt"); }
    
    for (int i = 0; i < tempPhrase.length(); i++)
    {
      if (tempPhrase.substring(i, i + 1).equals(" "))
      {
        solvedPhrase += "  ";
      }
      else if(nonLetters.contains(tempPhrase.substring(i,i+1)))
      {
        solvedPhrase += tempPhrase.substring(i,i+1);
      }
      
      
      else
      {
        solvedPhrase += "_ ";
      }
    }  
    
    return tempPhrase;
    
  }  

  public boolean guessLetter(String guess)
  {
    boolean foundLetter = false;
    String newSolvedPhrase = "";
    
    for (int i = 0; i < phrase.length(); i++)
    {
      if (phrase.substring(i, i + 1).equals(guess))
      {
        newSolvedPhrase += guess + " ";
        foundLetter = true;
      }
      else
      {
        newSolvedPhrase += solvedPhrase.substring(i * 2, i * 2 + 1) + " ";
        
      }
    }
    solvedPhrase = newSolvedPhrase;
    return foundLetter;
  } 

} 
