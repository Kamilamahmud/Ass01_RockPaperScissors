import java.util.Scanner;


public class RockPaperScissors {


    enum Move {
        ROCK("Rock"),
        PAPER("Paper"),
        SCISSORS("Scissors");


        private final String label;
        Move(String label) { this.label = label; }
        @Override public String toString() { return label; }


        static Move fromInput(String input) {
            if (input == null || input.trim().isEmpty()) return null;
            char c = Character.toUpperCase(input.trim().charAt(0));
            switch (c) {
                case 'R': return ROCK;
                case 'P': return PAPER;
                case 'S': return SCISSORS;
                default: return null;
            }
        }
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== Rock, Paper, Scissors ===");
        boolean again;
        do {
            Move a = promptMove(sc, "Player A");
            Move b = promptMove(sc, "Player B");


            System.out.println(decide(a, b));


            again = promptYesNo(sc, "Play again? [Y/N]: ");
        } while (again);


        System.out.println("Thanks for playing!");
        sc.close();
    }


    private static Move promptMove(Scanner sc, String who) {
        while (true) {
            System.out.print(who + " — enter move (R, P, S): ");
            String line = sc.nextLine();
            Move m = Move.fromInput(line);
            if (m != null) return m;
            System.out.println("Invalid input. Please enter only R, P, or S.");
        }
    }


    private static boolean promptYesNo(Scanner sc, String message) {
        while (true) {
            System.out.print(message);
            String line = sc.nextLine();
            if (line != null && !line.trim().isEmpty()) {
                char c = Character.toUpperCase(line.trim().charAt(0));
                if (c == 'Y') return true;
                if (c == 'N') return false;
            }
            System.out.println("Please answer Y or N.");
        }
    }


    private static String decide(Move a, Move b) {
        if (a == b) {
            return a + " vs " + b + " — it's a Tie!";
        }
        if (winsOver(a, b)) {
            return phrase(a, b) + " — Player A wins!";
        } else {
            return phrase(b, a) + " — Player B wins!";
        }
    }


    private static boolean winsOver(Move x, Move y) {
        return (x == Move.ROCK && y == Move.SCISSORS) ||
                (x == Move.PAPER && y == Move.ROCK) ||
                (x == Move.SCISSORS && y == Move.PAPER);
    }


    private static String phrase(Move winner, Move loser) {
        if (winner == Move.ROCK && loser == Move.SCISSORS) return "Rock breaks Scissors";
        if (winner == Move.PAPER && loser == Move.ROCK) return "Paper covers Rock";
        return "Scissors cuts Paper"; // winner == SCISSORS && loser == PAPER
    }
}