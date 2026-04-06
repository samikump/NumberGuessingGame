package none.numberguessinggame;

/*
 * A simple number guessing game, nothing fancy
 * User is asked to set lower and upper limits after which the machine picks a random number within the limits
 * Then the user is prompted to make a guess until they get the correct number
 * User wins every time, no matter how many guesses they need
 * @author samikump
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class NumberGuessingGame extends JFrame {

    private int lowerLimit;
    private int upperLimit;
    private int myRandomNumber;
    private int numberOfGuesses = 0;

    private JTextField guessField;
    private JLabel feedbackLabel;
    private JLabel rangeLabel;
    private JLabel countLabel;
    private JButton guessButton;

    public NumberGuessingGame() {
        if (!setupLimits()) {
            System.exit(0);
        }

        initRandomNumber(); // call method initRandomNumber
        initComponents(); // call method initComponents
    }

    private boolean setupLimits() {
        while (true) {
            String lowerStr = JOptionPane.showInputDialog(null, "Enter lower limit (positive integer):", "Game Setup", JOptionPane.QUESTION_MESSAGE);
            if (lowerStr == null) return false;
            
            String upperStr = JOptionPane.showInputDialog(null, "Enter upper limit (greater than lower):", "Game Setup", JOptionPane.QUESTION_MESSAGE);
            if (upperStr == null) return false;

            try {
                lowerLimit = Integer.parseInt(lowerStr);
                upperLimit = Integer.parseInt(upperStr);

                if (lowerLimit > 0 && upperLimit > lowerLimit) {
                    return true;
                } else {
                    JOptionPane.showMessageDialog(null, "Invalid limits! Ensure lower > 0 and upper > lower.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Please enter valid integers.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    } // setupLimits method ends here

    private void initRandomNumber() {
        Random random = new Random();
        myRandomNumber = random.nextInt(upperLimit + 1 - lowerLimit) + lowerLimit;
    } // initRandomNumber method ends here

    private void initComponents() {
        setTitle("Number Guessing Game");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JPanel mainPanel = new JPanel(new GridLayout(5, 1, 5, 5));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        rangeLabel = new JLabel("Guess a number between " + lowerLimit + " and " + upperLimit);
        rangeLabel.setHorizontalAlignment(JLabel.CENTER);
        
        guessField = new JTextField();
        guessField.setHorizontalAlignment(JTextField.CENTER);
        
        guessButton = new JButton("Guess!");
        feedbackLabel = new JLabel("Make your first guess!");
        feedbackLabel.setHorizontalAlignment(JLabel.CENTER);
        feedbackLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        
        countLabel = new JLabel("Guesses: 0");
        countLabel.setHorizontalAlignment(JLabel.CENTER);

        mainPanel.add(rangeLabel);
        mainPanel.add(guessField);
        mainPanel.add(guessButton);
        mainPanel.add(feedbackLabel);
        mainPanel.add(countLabel);

        add(mainPanel, BorderLayout.CENTER);

        guessButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleGuess();
            }
        } // ActionListener ends here
        ); // guessButton ends here

        // Allow pressing Enter in the text field
        guessField.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleGuess();
            }
        } // ActionListener ends here
        ); // guessField ends here

        pack();
        setLocationRelativeTo(null);
        setResizable(false);
    } // initComponents method ends here

    private void handleGuess() {
        try {
            int playerGuess = Integer.parseInt(guessField.getText());
            numberOfGuesses++;
            countLabel.setText("Guesses: " + numberOfGuesses);

            if (playerGuess < myRandomNumber) {
                feedbackLabel.setText("My number is greater!");
                feedbackLabel.setForeground(Color.BLUE);
            } else if (playerGuess > myRandomNumber) {
                feedbackLabel.setText("My number is smaller!");
                feedbackLabel.setForeground(Color.RED);
            } else {
                feedbackLabel.setText("That is correct!");
                feedbackLabel.setForeground(new Color(0, 128, 0));
                guessButton.setEnabled(false);
                guessField.setEnabled(false);
                JOptionPane.showMessageDialog(this, "Congratulations! You guessed it in " + numberOfGuesses + " tries.", "Winner!", JOptionPane.INFORMATION_MESSAGE);
            }
            guessField.selectAll();
            guessField.requestFocus();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid integer.", "Invalid Input", JOptionPane.WARNING_MESSAGE);
        } // try-catch ends here
    } // handleGuess method ends here

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new NumberGuessingGame().setVisible(true);
            } // run method ends here
        } // Runnable ends here
        ); // SwingUtilities ends here
    } // main method ends here
} // class NumberGuessingGame ends here