public class Cheat implements Strategy{
    /**
     *
     * @param playerMove the string of the players move (Rock, Paper, Scissors)
     * @return the winning move against the players current move
     */
    @Override
    public String getMove(String playerMove) {
        return switch (playerMove) {
            case "Rock" -> "Paper";
            case "Paper" -> "Scissors";
            case "Scissors" -> "Rock";
            default -> throw new IllegalStateException("Unexpected value: " + playerMove);
        };
    }
}
