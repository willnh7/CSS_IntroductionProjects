
/**
 * The Player class holds various instance methods and 
 * two instance variables. It is mainly a class to keep track 
 * of a players score and name as well as methods that manipulate these
 * instance variables.
 *
 * @author Will Sarmiento
 * @version 03/12/2025
 */
import java.util.Scanner;
public class Player
{
    private String name;
    private int score = 0;
    
    //Constructor 
    public Player(){
        this.readName();
    }
    //instance methods
    /**
     * readName()
     * 
     * The instance method reads in the player name from
     * the keyboard.
     */
    public void readName(){
        Scanner kbd = new Scanner(System.in);
        System.out.println("Please enter your name: ");
        this.name = kbd.nextLine();
        kbd.close();
    }
    /**
     * addScore()
     * 
     * The following instance method will 
     * add points to the score.
     * 
     * @para points. int 
     */
    public void addScore(int points){
        this.score += points;
    }
    //accessors
    /**
     * getName()
     * 
     * The following method is a getter method that
     * returns the players name.
     * 
     * @return player name. String
     */
    public String getName(){
        String playerName = "";
        playerName = this.name.toUpperCase();
        return playerName;
    }
    /**
     * getScore()
     * 
     * The following method is a getter method that
     * returns the players score.
     * 
     * @returns score. int
     */
    public int getScore(){
        return this.score;
    }
    //setters
    /**
     * setScore()
     * 
     * The following method is a setter method that
     * sets the players score.
     * 
     * @para inScore. int
     */
    public void setScore(int inScore){
        this.score = inScore;
    }
    /**
     * The following method is a setter method that
     * sets the players name.
     * 
     * @para inName. String
     */
    public void setName(String inName){
        this.name = inName;
    }
}
