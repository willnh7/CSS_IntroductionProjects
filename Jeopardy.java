
/**
 * Jeopardy is a class that holds the instance methods and instance variables
 * to play a game of jeopardy. It will contain the game.
 *
 * @author Will Sarmiento
 * @version 03/14/2025
 */
import java.util.Scanner;
public class Jeopardy
{
    //instance variables
    //objects won't be accessed
    private JeopardyBoard board;
    private Player player;
    
    private boolean[][] answered;
    
    //Default constructor
    public Jeopardy(){
        this.board = new JeopardyBoard();
        this.player = new Player();
        this.answered = new boolean[this.board.getNumCategories()]
        [this.board.getNumQuestions()];
    }
    /**
     * A constructor that takes in a player to keep track of 
     * their points. It initializes the other instance variables as well.
     * 
     * @para inPlayer. Player
     */
    public Jeopardy(Player inPlayer){
        this.board = new JeopardyBoard();
        this.player = inPlayer;
        this.answered = new boolean[this.board.getNumCategories()]
        [this.board.getNumQuestions()];
    }
    /**
     * playGame()
     * 
     * The following method runs the Jeopardy Game.
     * It will run until all questions have been answered and at the end will
     * display the number of points the player got.
     */
    public void playGame(){
        Scanner kbd = new Scanner(System.in);
        while(!allAnswered()){
            this.board.printBoard();
            System.out.println();
            System.out.println("Choose a category and points(seperated by a space):");
            
            //-1 so the category is within array bounds
            int category = kbd.nextInt() - 1;
            //int chosenPoints = .nextInt();
            // ( / 100) - 1 so the question is within array bounds
            int question = (kbd.nextInt() / 100) - 1;
            
            //checks if the inputs were valid and hasn't been answered
            if(isValidChoice(category, question) && !isAnswered(category, question)){
                askQuestion(category, question);
                this.board.setPointsZero(category, question);
            } else{
                System.out.println("Invalid choice.Try again.");
                System.out.println();
            }
        }
        System.out.println(player.getName() + ", you got a score of: " + player.getScore());
        kbd.close();
    }
    /**
     * askQuestion()
     * 
     * The following method will ask/ display the question of the 
     * category and question that the player chose.
     * 
     * @para category. int
     * @para question. int
     */
    public void askQuestion(int category, int question){
        Scanner kbd = new Scanner(System.in);
        String[][] questions = this.board.getQuestions();
        int points = (question + 1) * 100;
        System.out.printf("For %d: ", points);
        //Displays question
        System.out.println(questions[category][question]);
        String answer = kbd.nextLine();
        
        /* Will check if the answer is the answer for the question 
         * and category chosen. If it is it will add to player score.
         * Else, it will subtract. 
         */
        if(this.board.isAnswer(answer, category, question)){
            System.out.println("Correct!");
            this.answered[category][question] = true;
            this.player.addScore(points);
            System.out.println();
        } else{
            System.out.println("Incorrect.");
            this.answered[category][question] = true;
            this.player.addScore(-points);
            System.out.println();
        }
        kbd.close();
    }
    /**
     * isValidChoice()
     * 
     * The following method will check if the choice for the 
     * category and question is valid.
     * 
     * @para category. int
     * @para question. int
     * @return is valid choice? boolean
     */
    public boolean isValidChoice(int category, int question){
        if((category >= 0) && (category < 4) && (question >= 0) && (question < 5)){
            return true;
        } else{
            return false;
        }
    }
    /**
     * allAnswered()
     * 
     * The following method will check if
     * all questions have been answered using the instance variable 
     * answered to check the categories and questions.
     * If they have all been answered it will return true.
     * else it returns false.
     * 
     * @return all answered? boolean
     * 
     */
    public boolean allAnswered(){
        for(int i = 0; i < this.answered.length; i++){
            for(int j = 0; j < this.answered[i].length; j++){
                //System.out.println(answered[i][j]);
                if(!this.answered[i][j]){
                    return false;
                }
            }
        }
        return true;
    }
    /**
     * isAnswered().
     * 
     * The following method will check if the 
     * categories question has been answered.
     * 
     * @para category. int
     * @para question.int
     * @return is answered? boolean
     */
    public boolean isAnswered(int category, int question){
        if(this.answered[category][question]){
            return true;
        }
        return false;
    }
    /**
     * getAnswered()
     * 
     * The following method is a getter method and returns a 
     * copy of the two dimensional list answered.
     * 
     * @return temp. boolean[][]
     */
    public boolean[][] getAnswered(){
        boolean[][] temp = new boolean[this.answered.length]
        [this.answered[0].length];
        for(int i =0; i < temp.length; i++){
            for(int j = 0; j < temp[i].length; j++){
                temp[i][j] = this.answered[i][j];
            }
        }
        return temp;
    }
}
