import java.util.Scanner;

public class Main {
    public static void main(String[] args)
    {
        boolean p1Finish = false;
        boolean p2Finish = false;
        boolean gameFinish = false;
        String gameYN = "Y";
        String p1Input = "";
        String p2Input = "";
        Scanner in = new Scanner(System.in);
        String trash = "";
        String input = "";
        do {
            // Player one input
            do {
                System.out.print("Player one enter your move [R P S]: ");
                input = in.nextLine();
                if (input.equalsIgnoreCase("R"))
                {
                    p1Input = "R";
                    p1Finish = true;
                }
                else if (input.equalsIgnoreCase("P"))
                {
                    p1Input = "P";
                    p1Finish = true;
                }
                else if (input.equalsIgnoreCase("S")) {
                    p1Input = "S";
                    p1Finish = true;
                }
                else
                {
                    trash = input;
                    System.out.println("You must enter an integer not " + trash);
                }
            }while (!p1Finish);
            // Player two input
            do {
                System.out.print("Player two enter your move [R P S]: ");
                input = in.nextLine();
                if (input.equalsIgnoreCase("R"))
                {
                    p2Input = "R";
                    p2Finish = true;
                }
                else if (input.equalsIgnoreCase("P"))
                {
                    p2Input = "P";
                    p2Finish = true;
                }
                else if (input.equalsIgnoreCase("S")) {
                    p2Input = "S";
                    p2Finish = true;
                }
                else
                {
                    trash = input;
                    System.out.println("You must enter an integer not " + trash);
                }
            }while (!p2Finish);


            // Compares the two players inputs to see who wins
            if (p1Input.equalsIgnoreCase("P"))
            {
                if (p2Input.equalsIgnoreCase("P"))
                {
                    System.out.println("Paper and Paper its a tie!");
                } else if (p2Input.equalsIgnoreCase("R"))
                {
                    System.out.println("Paper and Rock Player one wins!");
                } else if (p2Input.equalsIgnoreCase("S"))
                {
                    System.out.println("Paper and Scissors Player two wins!");
                }
            } else if (p1Input.equalsIgnoreCase("R"))
            {
                if (p2Input.equalsIgnoreCase("P"))
                {
                    System.out.println("Rock and Paper Player two wins!");
                } else if (p2Input.equalsIgnoreCase("R"))
                {
                    System.out.println("Rock and Rock its a tie!");
                } else if (p2Input.equalsIgnoreCase("S"))
                {
                    System.out.println("Rock and Scissors Player one wins!");
                }
            } else if (p1Input.equalsIgnoreCase("S"))
            {
                if (p2Input.equalsIgnoreCase("P"))
                {
                    System.out.println("Scissors and Paper Player one wins!");
                } else if (p2Input.equalsIgnoreCase("R"))
                {
                    System.out.println("Scissors and Rock player two wins!");
                } else if (p2Input.equalsIgnoreCase("S"))
                {
                    System.out.println("Scissors and Scissors its a tie!");
                }
            }

            // Resets the booleans and then asks if the player wants to play again
            p1Finish = false;
            p2Finish = false;

            System.out.print("Do you want to play again? [Y/N]: ");
            gameYN = in.nextLine();
            if (gameYN.equalsIgnoreCase("N"))
            {
                gameFinish = true;
                System.exit(0);  // terminate the program
            } else if (gameYN.equalsIgnoreCase("Y")) {
                gameFinish = false;
            }

        }while (!gameFinish);



    }
}