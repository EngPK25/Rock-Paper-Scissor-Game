import java.util.Scanner;

public class Main {
    static int userInput = 0;
  static   int computerInput = 0;
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.println("Welcome to Our New Game");
        System.out.println("this is a rock, paper and scissor game");
        System.out.println("Enter Any Number except of 1,2 and 3 to exit");
        while(true){
            System.out.println("1. Rock");
            System.out.println("2. Paper");
            System.out.println("3. Scissor");
            System.out.print("Enter Your Option: ");
            userInput = s.nextInt();
            if(userInput > 3 || userInput == 0){
                System.out.println("Hope you enjoyed, Goodbye!");
                break;
            } else {
                getComputerInput();
                playGame();
            }


        }
    }
    public static void displayMsg(){
        if(userInput ==1){
            System.out.print("(You) Rock : ");
        } else if (userInput == 2){
            System.out.print("(You) Paper : ");
        } else if (userInput ==3){
            System.out.print("(You) Scissor: ");
        }
        if(computerInput ==1){
            System.out.print("(Computer) Rock");
        } else if (computerInput == 2){
            System.out.print("(Computer) Paper");
        } else if (computerInput ==3){
            System.out.print("(Computer) Scissor");
        }
    }
    public static void playGame(){
        if(userInput == computerInput){
            displayMsg();
            System.out.println("\ndrawed!");
        } else if(userInput == 1 && computerInput == 2){
            displayMsg();
            System.out.println("\nYou Lose!, Computer Wins!");
        } else if(userInput == 1 && computerInput == 3){
            displayMsg();
            System.out.println("\nYou Win!, Computer Lose!");

        } else if (userInput == 2 && computerInput == 3){
            displayMsg();
            System.out.println("\nYou Lose!, Computer Wins!");
        }
        else if (userInput == 2 && computerInput == 1){
            displayMsg();
            System.out.println("\nYou Win!, Computer Lose!");
        }else if (userInput == 3 && computerInput == 1){
            displayMsg();
            System.out.println("\nYou Lose!, Computer Wins!");
        }else if (userInput == 3 && computerInput == 2){
            displayMsg();
            System.out.println("\nYou Win!, Computer Loses!");
        }
    }
    public static void getComputerInput(){
        while(true){
            computerInput = (int)Math.round(Math.random()*100);
            if(computerInput >=1 && computerInput <=3){
                break;
            } else { continue;}
        }
    }
}