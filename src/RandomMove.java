import java.util.Random;

public class RandomMove implements Strategy{
    /**
     *
     * @param playerMove the string of the players move (Rock, Paper, Scissors)
     * @return a random move
     */
    @Override
    public String getMove(String playerMove) {
        Random r = new Random();
        int move = r.nextInt(3);
        return switch (move) {
            case 0 -> "Rock";
            case 1 -> "Paper";
            case 2 -> "Scissors";
            default -> throw new IllegalStateException("Unexpected value: " + move);
        };
    }
}
