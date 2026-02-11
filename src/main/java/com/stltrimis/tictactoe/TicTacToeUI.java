package com.stltrimis.tictactoe;

import javax.swing.*;
import java.awt.*;

public class TicTacToeUI extends JFrame {

    private JButton[][] buttons = new JButton[3][3];
    private GameLogic logic = new GameLogic();
    private SimpleAI ai = new SimpleAI();

    private JComboBox<String> modeSelector;

    public TicTacToeUI() {
        setTitle("Tic Tac Toe");
        setSize(400, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        //Dropdown List
        modeSelector = new JComboBox<>(new String[]{"Player vs Player", "Player vs AI"});
        add(modeSelector, BorderLayout.NORTH);

        //Board panel
        JPanel boardPanel = new JPanel(new GridLayout(3, 3));
        initializeButtons(boardPanel);
        add(boardPanel, BorderLayout.CENTER);

        setVisible(true);
    }

    private void initializeButtons(JPanel panel) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {

                final int row = i;
                final int col = j;

                buttons[i][j] = new JButton("");
                buttons[i][j].setFont(new Font("Arial", Font.BOLD, 60));

                buttons[i][j].addActionListener(e -> handleMove(row, col));

                panel.add(buttons[i][j]);
            }
        }
    }

    private void handleMove(int row, int col) {

        //Playey vs Player
        if (logic.makeMove(row, col)) {
            buttons[row][col].setText(String.valueOf(logic.getCurrentPlayer()));

            if (logic.checkWin()) {
                JOptionPane.showMessageDialog(this,
                        "Player " + logic.getCurrentPlayer() + " wins!");
                resetGame();
                return;
            }

            if (logic.isBoardFull()) {
                JOptionPane.showMessageDialog(this, "Draw!");
                resetGame();
                return;
            }

            logic.switchPlayer();
        }

        // PLayer vs AI
        if (modeSelector.getSelectedItem().equals("Player vs AI")
                && logic.getCurrentPlayer() == 'O') {

            int[] move = ai.getAIMove(logic.getBoard());

            if (move != null) {
                logic.makeMove(move[0], move[1]);
                buttons[move[0]][move[1]].setText("O");

                if (logic.checkWin()) {
                    JOptionPane.showMessageDialog(this, "AI wins!");
                    resetGame();
                    return;
                }

                if (logic.isBoardFull()) {
                    JOptionPane.showMessageDialog(this, "Draw!");
                    resetGame();
                    return;
                }

                logic.switchPlayer();
            }
        }
    }

    private void resetGame() {
        logic.resetBoard();
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                buttons[i][j].setText("");
            }
        }
    }

    public static void main(String[] args) {
        new TicTacToeUI();
    }
}