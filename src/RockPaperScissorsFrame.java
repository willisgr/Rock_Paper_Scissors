import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.Random;

public class RockPaperScissorsFrame extends JFrame {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {JFrame frame = new RockPaperScissorsFrame();});
    }

    //<editor-fold desc="components">
    JPanel mainPanel;
    JPanel buttonPanel;
    JPanel statsPanel;
    JPanel winsAndTies;

    JButton rockButton;
    JButton paperButton;
    JButton scissorsButton;
    JButton quitButton;

    JLabel mainTitle;
    JLabel playerWinsLabel;
    JLabel computerWinsLabel;
    JLabel tiesLabel;

    JTextField playerWinsText;
    JTextField computerWinsText;
    JTextField tiesText;

    JTextArea gameResultsText;
    JScrollPane gameResultsScroller;
    //</editor-fold>

    int playerWins = 0;
    int computerWins = 0;
    int ties = 0;

    int timesRockChosen = 0;
    int timesPaperChosen = 0;
    int timesScissorsChosen = 0;

    String lastUsedMove = "";
    String computerStrategy = "";

    Font titleFont = new Font("Sans-Serif", Font.BOLD, 40);
    Font contentFont = new Font("Sans-Serif", Font.PLAIN, 15);

    public RockPaperScissorsFrame() {
        setupMainPanel();
        setupStatsPanel();
        setupButtonPanel();

        this.add(mainPanel);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
        int width = (int) (screen.width * .5);
        int height = (int) (screen.height * .5);
        this.setSize(width, height);
        this.setLocationRelativeTo(null);
        this.setVisible(true);
    }

    private void setupMainPanel() {
        mainPanel = new JPanel(new BorderLayout());
        mainTitle = new JLabel("Rock Paper Scissors Game", SwingConstants.CENTER);
        mainTitle.setFont(titleFont);
        mainPanel.add(mainTitle, BorderLayout.NORTH);
    }

    private void setupStatsPanel() {
        statsPanel = new JPanel(new BorderLayout());
        winsAndTies = new JPanel(new GridBagLayout());

        playerWinsLabel = new JLabel("Player Wins");
        playerWinsText = new JTextField(10);
        playerWinsText.setEditable(false);
        JPanel playerWins = new JPanel(new BorderLayout());
        playerWins.add(playerWinsLabel, BorderLayout.NORTH);
        playerWins.add(playerWinsText, BorderLayout.CENTER);
        winsAndTies.add(playerWins);

        tiesLabel = new JLabel("Ties");
        tiesText = new JTextField(10);
        tiesText.setEditable(false);
        JPanel ties = new JPanel(new BorderLayout());
        ties.add(tiesLabel, BorderLayout.NORTH);
        ties.add(tiesText, BorderLayout.CENTER);
        winsAndTies.add(ties);

        computerWinsLabel = new JLabel("Computer Wins");
        computerWinsText = new JTextField(10);
        computerWinsText.setEditable(false);
        JPanel computerWins = new JPanel(new BorderLayout());
        computerWins.add(computerWinsLabel, BorderLayout.NORTH);
        computerWins.add(computerWinsText, BorderLayout.CENTER);
        winsAndTies.add(computerWins);

        gameResultsText = new JTextArea(10, 40);
        gameResultsText.setFont(contentFont);
        gameResultsText.setEditable(false);
        gameResultsScroller = new JScrollPane(gameResultsText);

        statsPanel.add(winsAndTies, BorderLayout.NORTH);
        JPanel scrollerWrapper = new JPanel(new FlowLayout());
        scrollerWrapper.add(gameResultsScroller);
        statsPanel.add(scrollerWrapper, BorderLayout.CENTER);

        mainPanel.add(statsPanel, BorderLayout.CENTER);
    }

    private void setupButtonPanel() {
        buttonPanel = new JPanel(new GridLayout());
        ImageIcon rockIcon = new ImageIcon("./src/images/rock.jpg");
        ImageIcon paperIcon = new ImageIcon("./src/images/paper.png");
        ImageIcon scissorsIcon = new ImageIcon("./src/images/scissors.jpg");
        ImageIcon quitIcon = new ImageIcon("./src/images/quit.png");

        Image rockImage = rockIcon.getImage();
        Image paperImage = paperIcon.getImage();
        Image scissorsImage = scissorsIcon.getImage();
        Image quitImage = quitIcon.getImage();

        rockImage = rockImage.getScaledInstance(60, 60, Image.SCALE_SMOOTH);
        paperImage= paperImage.getScaledInstance(60, 60, Image.SCALE_SMOOTH);
        scissorsImage = scissorsImage.getScaledInstance(60, 60, Image.SCALE_SMOOTH);
        quitImage = quitImage.getScaledInstance(60, 60, Image.SCALE_SMOOTH);

        rockIcon = new ImageIcon(rockImage);
        paperIcon = new ImageIcon(paperImage);
        scissorsIcon = new ImageIcon(scissorsImage);
        quitIcon = new ImageIcon(quitImage);

        rockButton = new JButton(rockIcon);
        paperButton = new JButton(paperIcon);
        scissorsButton = new JButton(scissorsIcon);
        quitButton = new JButton(quitIcon);

        buttonPanel.add(rockButton);
        buttonPanel.add(paperButton);
        buttonPanel.add(scissorsButton);
        buttonPanel.add(quitButton);

        setUpEventListeners();
        buttonPanel.setBorder(BorderFactory.createLineBorder(Color.black));

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
    }

    private void setUpEventListeners() {
        quitButton.addActionListener((ActionEvent ae) -> {System.exit(0);});

        rockButton.addActionListener((ActionEvent ae) -> {
            determineWinner("Rock");
        });

        paperButton.addActionListener((ActionEvent ae) -> {
            determineWinner("Paper");
        });

        scissorsButton.addActionListener((ActionEvent ae) -> {
            determineWinner("Scissors");
        });
    }

    /**
     *
     * @param playerMove the string of the players move (Rock, Paper, Scissors)
     */
    private void determineWinner(String playerMove) {
        String computerMove = getComputerMove(playerMove);
        int playerMoveValue = switch (playerMove){
            case "Rock" -> 0;
            case "Paper" -> 1;
            case "Scissors" -> 2;
            default -> throw new IllegalStateException("Unexpected value: " + playerMove);
        };
        int computerMoveValue = switch (computerMove){
            case "Rock" -> 0;
            case "Paper" -> 1;
            case "Scissors" -> 2;
            default -> throw new IllegalStateException("Unexpected value: " + computerMove);
        };

        int result = (playerMoveValue - computerMoveValue + 3) % 3;
        String winText = "";

        switch (result) {
            case 0 -> {
                winText = playerMove + " Vs. " + computerMove + ", (Tie)";
                ties += 1;
            }
            case 1 -> {
                switch (playerMoveValue) {
                    case 0 -> {
                        winText = "Rock breaks Scissors (Player Wins)";
                        timesRockChosen += 1;
                    }
                    case 1 -> {
                        winText = "Paper covers Rock (Player Wins)";
                        timesPaperChosen += 1;
                    }
                    case 2 -> {
                        winText = "Scissors cuts Paper (Player Wins)";
                        timesScissorsChosen += 1;
                    }
                    default -> throw new IllegalStateException("Unexpected value: " + playerMoveValue);
                };
                playerWins += 1;
            }
            case 2 -> {
                winText = switch (computerMoveValue) {
                    case 0 -> "Rock breaks Scissors (Computer Wins)";
                    case 1 -> "Paper covers Rock (Computer Wins)";
                    case 2 -> "Scissors cuts Paper (Computer Wins)";
                    default -> throw new IllegalStateException("Unexpected value: " + computerMoveValue);
                };
                computerWins += 1;
            }
        }
        lastUsedMove = playerMove;
        gameResultsText.append(winText + " Computer Strategy:" + computerStrategy + "\n");
        playerWinsText.setText(String.valueOf(playerWins));
        tiesText.setText(String.valueOf(ties));
        computerWinsText.setText(String.valueOf(computerWins));
    }

    /**
     *
     * @param playerMove the string of the players move (Rock, Paper, Scissors)
     * @return the calculated move for the computer as a string (Rock, Paper, Scissors)
     */
    private String getComputerMove(String playerMove) {
        Random r = new Random();
        int strategy = r.nextInt(100);
        if (strategy < 10) {
            computerStrategy = "Cheat";
            Cheat s = new Cheat();
            return s.getMove(playerMove);
        } else if (strategy < 30) {
            computerStrategy = "Least Used";
            LeastUsed s = new LeastUsed();
            return s.getMove(playerMove);
        } else if (strategy < 50) {
            computerStrategy = "Most Used";
            MostUsed s = new MostUsed();
            return s.getMove(playerMove);
        } else if (strategy < 70) {
            computerStrategy = "Last Used";
            LastUsed s = new LastUsed();
            return s.getMove(playerMove);
        } else {
            computerStrategy = "Random";
            RandomMove s = new RandomMove();
            return s.getMove(playerMove);
        }
    }

    class LeastUsed implements Strategy{
        /**
         *
         * @param playerMove the string of the players move (Rock, Paper, Scissors)
         * @return the winning move against the players least chosen move
         */
        @Override
        public String getMove(String playerMove) {
            if (timesRockChosen < timesPaperChosen && timesRockChosen < timesScissorsChosen) {return "Paper";}
            else if (timesPaperChosen < timesScissorsChosen && timesPaperChosen < timesRockChosen) {return "Scissors";}
            else {return "Rock";}
        }
    }
    class MostUsed implements Strategy{
        /**
         *
         * @param playerMove the string of the players move (Rock, Paper, Scissors)
         * @return the winning move against the players most used move
         */
        @Override
        public String getMove(String playerMove) {
            if (timesRockChosen > timesPaperChosen && timesRockChosen > timesScissorsChosen) {return "Paper";}
            else if (timesPaperChosen > timesScissorsChosen && timesPaperChosen > timesRockChosen) {return "Scissors";}
            else {return "Rock";}
        }
    }
    class LastUsed implements Strategy{
        /**
         *
         * @param playerMove the string of the players move (Rock, Paper, Scissors)
         * @return the winning move against the players last move
         */
        @Override
        public  String getMove(String playerMove) {
            return switch (lastUsedMove) {
                case "Rock" -> "Paper";
                case "Paper" -> "Scissors";
                default -> "Rock";
            };
        }
    }
}