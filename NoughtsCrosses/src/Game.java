import java.awt.*;
import javax.swing.*;
import javax.swing.border.LineBorder;

public class Game {
    int boardWidth = 600;
    int boardHeight = 600;

    JFrame frame = new JFrame("Noughts and Crosses");
    JLabel displayLabel = new JLabel();
    JPanel displayPanel = new JPanel();
    JPanel boardPanel = new JPanel();

    String[][] board = new String [3][3];
    int movesCounter = 0;

    public Game(){
        frame.setSize(boardWidth, boardHeight);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        displayLabel.setBackground(Color.black);
        displayLabel.setHorizontalAlignment(JLabel.CENTER);
        displayLabel.setForeground(Color.magenta.darker());
        displayLabel.setFont(new Font("Verdana", Font.BOLD, 50)); 
        displayLabel.setText("X's turn");
        displayLabel.setOpaque(true);

        displayPanel.setLayout(new BorderLayout()); 
        displayPanel.add(displayLabel);
        frame.add(displayPanel, BorderLayout.NORTH);

        boardPanel.setLayout(new GridLayout(3, 3));
        boardPanel.setBackground(Color.black);

        


        for (int row=0; row< 3; row++){
            for (int col=0; col< 3; col++){  
                JButton button = new JButton();
                button.setBackground(Color.gray.darker());
                button.setBorder(new LineBorder(Color.black));
            
                button.setFont(new Font ("Verdana", Font.BOLD, 100));
                button.setFocusable(false);
                final int r = row;
                final int c = col;

                button.addActionListener(e -> {
                    String turn = displayLabel.getText();
                    if (button.getText().isEmpty()){
                        if (turn.equals("X's turn")){
                            button.setText("X");
                            board[r][c] = "X";
                            button.setForeground(Color.magenta.darker());
                            displayLabel.setText("O's turn");
                            displayLabel.setForeground(Color.blue.darker());

                        }
                        else if (turn.equals("O's turn")){
                            button.setText("O");
                            board[r][c] = "O";
                            button.setForeground(Color.blue.darker());
                            displayLabel.setText("X's turn");
                            displayLabel.setForeground(Color.magenta.darker());
                        }
                        movesCounter++;

                        if (checkWinner()){
                            String winner = board[r][c]; 
                            displayLabel.setForeground(Color.green.darker());
                            displayLabel.setText(winner + " wins!");
                            disableButtons();
                        } 
                        else if (movesCounter == 9){
                            displayLabel.setText("It's a draw!");
                            displayLabel.setForeground(Color.orange.darker());
                            disableButtons();
                        }
                        
                    }
                });
                boardPanel.add(button);
            }          
        }      

        frame.add(boardPanel, BorderLayout.CENTER);
        frame.setVisible(true); 
    }
    
        private boolean checkWinner(){
            for (int i=0; i< 3; i++){
                if (board[i][0] != null && board[i][0].equals(board[i][1]) && board[i][0].equals(board[i][2]) || board[0][i] != null && board[0][i].equals(board[1][i]) && board[0][i].equals(board[2][i])){
                    
                    return true;
                }
            }

            if (board[0][0] != null && board[0][0].equals(board[1][1]) && board[0][0].equals(board[2][2]) || board[0][2] != null && board[0][2].equals(board[1][1]) && board[0][2].equals(board[2][0])){
                return true;
            }
            return false;
        }   

        

    private void disableButtons(){
        for (Component c : boardPanel.getComponents()){
            c.setEnabled(false);
        }
    }
};