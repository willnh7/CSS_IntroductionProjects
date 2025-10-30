
/**
 * JeopardyTester is the driver class that only contains two 
 * methods. One for the main program and one for testing methods.
 *
 * @author Will Sarmiento
 * @version 3/14/2025
 */
import java.util.Scanner;
public class JeopardyTester
{
    public static void main(String []args){
        Player player1 = new Player();
        Jeopardy jeopardy1 = new Jeopardy(player1);

        jeopardy1.playGame();

        //testMethods();
    }

    public static void testMethods(){
        Player player1 = new Player();
        System.out.println(player1.getName());
        System.out.println(player1.getScore());
        player1.addScore(100);
        System.out.println(player1.getScore());

        JeopardyBoard board1 = new JeopardyBoard();

        Jeopardy jeopardy1 = new Jeopardy(player1);
        System.out.println();

        //jeopardy1.playGame();
        Scanner kbd = new Scanner(System.in);

        String [] categories = board1.getCategories();
        for(String element : categories){
            System.out.printf("Category: %s%n", element);
        }
        boolean [][] answers = jeopardy1.getAnswered();
        for(int i = 0; i < answers.length; i++){
            for(int j = 0; j < answers[i].length; j++){
                System.out.printf("%b%n", answers[i][j]);
            }
        }

        board1.printBoard();

    }
}
