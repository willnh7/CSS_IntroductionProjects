
/**
 * The JeopardyBoard class is a class that
 * will hold various instance methods and instance variables that
 * will be used to display the jeopardy board as well as the questions 
 * associated with each of the points that will be displayed to the screen.
 * 
 * Note that two of the instance variables are final or rather constant and 
 * will not be changed or set to new questions and categories.
 * 
 *
 * @author Will Sarmiento
 * @version 03/14/2025
 */
public class JeopardyBoard
{
    //Constant categories and questions for all jeopardy boards
    private final String[] CATEGORIES = {"MYTHOLOGY", "WASHINGTON", "VIDEO-GAMES", "RANDOM"};
    private final String[][] QUESTIONS = {
            {"Which Greek God is a wine connoisseur?",
                "Who created the Illiad?",
                "Who is the Egytian God of Death?",
                "Who is the mother of all Greek Gods?",
                "Who is the Egytian God of Wisdom?"},
            {"What is the Captial of Washington?",
                "What serial killer killed 30 women and grew up in Washington?",
                "Name the tallest mountain in Washington State.",
                "What is the most known farmer's market in Seattle? ",
                "The B&W Seaplane was the first model of plane designed \nby what ginormous Seattle aviation company?"},
            {"What company created Fortnite?",  
                "Rockstar Game's best selling game is what?",
                "What sandbox game was developed in 2009 by Mojang?",
                "What Streamer is famous for the meme, \"low taper fade\"?",
                "What game has Simon Belmont as one of the \n main characters in a vampire franchise?"},
            {"What is the color of the ocean?",  
                "What is the Capitol of California?",
                "What country is Quebec City located?",
                "Which music artist made the popular song \"Never Gonna Give You Up\"?",
                "Dying Light is a what type of game?"}};

    //Points per question
    private int[][] points = new int[CATEGORIES.length][QUESTIONS[0].length];

    //constructor
    public JeopardyBoard(){
        //fills the points(Made in a seperate method to reduce clutter)
        fillPoints();
    }
    //Methods
    /**
     * printBoard()
     * 
     * The following method prints the jeopardy board
     * to screen. It prints out the categories and the points in each
     * category in a formatted way.
     */
    public void printBoard(){
        System.out.println("Jeopardy Board: ");
        int i = 1;
        for(String element : this.CATEGORIES){
            System.out.printf("%10s(%d) ", element, i);
            i++;
        }
        System.out.println();
        for(int j = 0; j < 30; j++){
            System.out.print("--");
        }
        System.out.println();
        
        this.printPoints();
    }
    /**
     * fillPoints()
     * 
     * The instance method fills the points of each question
     * and mainly serves as a supplementary method
     * to elimanate the need to initialze the points
     * manually. It is called at the creation of a JeopardyBoard
     * object.
     */
    private void fillPoints(){
        for(int i = 0; i < this.points.length;i++){
            for(int j = 0; j < this.points[i].length;j++){
                this.points[i][j] = (j + 1) * 100;
            }
        }
    }
    /**
     * setPointsZero()
     * 
     * The following method will set points at in a particular
     * row(category) and column(question) to zero.
     * 
     * @para category. int
     * @para question. int
     */
    public void setPointsZero(int c, int q){
        this.points[c][q] = 0;
    }
    /**
     * printPoints
     * 
     * The following method will print the points
     * per category to screen.
     * 
     */
    public void printPoints(){
        for(int i = 0; i < this.points[0].length ; i++){
            for(int j = 0; j < this.points.length ; j++){
                System.out.printf("%12d ", points[j][i]);
            }
            System.out.println();
        }
    }
    /**
     * isAnswer()
     * 
     * The following instance method will check if the answer 
     * for a category and question is correct. It uses a switch case
     * check for the category and multi-way if-else statement for the
     * question. If the answer is correct it will return true, otherwise
     * it will return false.
     *
     * @para answer. String
     * @para category. int
     * @para question. int
     *
     * @return
     */
    public boolean isAnswer(String answer, int cat,int ques){
        switch(cat){
            case 0:
                if(ques == 0 && answer.equalsIgnoreCase("Dionysus")){
                    return true;
                } else if(ques == 1 && answer.equalsIgnoreCase("Homer")){
                    return true;
                } else if(ques == 2 && answer.equalsIgnoreCase("Osiris")){
                    return true;
                } else if(ques == 3 && answer.equalsIgnoreCase("Rhea")){
                    return true;
                } else if(ques == 4 && answer.equalsIgnoreCase("Thoth")){
                    return true;
                }
                break;
            case 1:
                if(ques == 0 && answer.equalsIgnoreCase("Olympia")){
                    return true;
                } else if(ques == 1 && answer.equalsIgnoreCase("Ted Bundy")){
                    return true;
                } else if(ques == 2 && answer.equalsIgnoreCase("Mount Rainer")){
                    return true;
                } else if(ques == 3 && answer.equalsIgnoreCase("Pike Place Market")){
                    return true;
                } else if(ques == 4 && answer.equalsIgnoreCase("Boeing")){
                    return true;
                }
                break;
            case 2:
                if(ques == 0 && answer.equalsIgnoreCase("Epic games")){
                    return true;
                } else if(ques == 1 && answer.equalsIgnoreCase("GTA V")){
                    return true;
                } else if(ques == 2 && answer.equalsIgnoreCase("minecraft")){
                    return true;
                } else if(ques == 3 && answer.equalsIgnoreCase("Ninja")){
                    return true;
                } else if(ques == 4 && answer.equalsIgnoreCase("Castlevania")){
                    return true;
                }
                break;
            case 3:
                if(ques == 0 && answer.equalsIgnoreCase("blue")){
                    return true;
                } else if(ques == 1 && answer.equalsIgnoreCase("Sacremento")){
                    return true;
                } else if(ques == 2 && answer.equalsIgnoreCase("Canada")){
                    return true;
                } else if(ques == 3 && answer.equalsIgnoreCase("Rick Astley")){
                    return true;
                } else if(ques == 4 && answer.equalsIgnoreCase("Zombie")){
                    return true;
                }
                break;
        }
        return false;
    }
    /**
     * getNumCategories()
     * 
     * The following method simply returns the number
     * of categories there are.
     * 
     * @return num of categories. int
     */
    public int getNumCategories(){
        return this.CATEGORIES.length;
    }
    /**
     * getNumQuestions()
     * 
     * The following method simply returns the number 
     * of questions per category on assumption that 
     * the number of categories hold the same amount
     * of questions.
     * 
     * @return num of categories. int
     */
    public int getNumQuestions(){
        return this.QUESTIONS[0].length;
    }
    //Accessors
    /**
     * getCategories()
     * 
     * The following method returns the list of
     * catergories in this class.
     * 
     * 
     * @return categories. String[]
     */
    public String[] getCategories(){
        String[] temp = new String[this.CATEGORIES.length];
        for(int i = 0; i < temp.length;i++){
            temp[i] = this.CATEGORIES[i];
        }
        return temp;        
    }
    /**
     * getQuestions().
     * 
     * The following method returns the list of
     * catergories in this class.
     * 
     * @return questions. String[][]
     */
    public String[][] getQuestions(){
        String[][] temp = new String[this.QUESTIONS.length][this.QUESTIONS[0].length];
        for(int i = 0; i < temp.length; i++){
            for(int j = 0; j < temp[i].length; j++){
                temp[i][j] = this.QUESTIONS[i][j];
            }
        }
        return temp;
    }
    /**
     * getPoints()
     * 
     * The following method gets and returns
     * the values of the private points array
     * in a temp array as to prevent privacy leaks.
     * 
     * 
     * @return point 2D array. int[][]
     */
    public int[][] getPoints(){
        int[][] temp = new int[this.points.length][this.points[0].length];
        for(int i = 0; i < temp.length; i++){
            for(int j = 0; j < temp[i].length; j++){
                temp[i][j] = this.points[i][j];
            }
        }
        return temp;
    }
    //setters
    /**
     * setPoints()
     * 
     * The following method sets all values of a 
     * two dimensional list to the values of the 
     * passed in two dimensional list. It sets the points to
     * the passed in points.
     * 
     * 
     * @para inPoints. int[][]
     */
    public void setPoints(int[][] inPoints){
        for(int i = 0; i < this.points.length; i++){
            for(int j = 0; j < this.points[i].length; j++){
                this.points[i][j] = inPoints[i][j];
            }
        }
    }
}
