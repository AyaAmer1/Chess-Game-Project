package General;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class Menu extends JFrame {

    public Menu() {
        JFrame frame = new JFrame();
        frame.setTitle("Chess Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(920, 715);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setLayout(new BorderLayout());

        CardLayout cardLayout = new CardLayout();
        JPanel mainPanel = new JPanel(cardLayout);
        JPanel menuPanel = createMenuPanel(cardLayout, mainPanel);
        Game newGame = new Game("New Game");
        Game loadGame = new Game("Load Game");
        JPanel newGamePanel = setGamePanel(newGame);
        JPanel loadGamePanel = setGamePanel(loadGame);
        mainPanel.add(menuPanel, "Menu");
        mainPanel.add(newGamePanel, "New_Game");
        mainPanel.add(loadGamePanel, "Load_Game");

        frame.add(mainPanel, BorderLayout.CENTER);
        frame.setVisible(true);
    }

    private JPanel setGamePanel(Game game) {
        JPanel gamePanel = new JPanel(new BorderLayout());
        JPanel textPanel = new JPanel();
        textPanel.setBorder(new EmptyBorder(5, 5, 5, 20));
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
        game.gameStatus = new JLabel();
        game.gameStatus.setAlignmentX(Component.CENTER_ALIGNMENT);
        game.gameTurn = new JLabel();
        game.gameTurn.setAlignmentX(Component.CENTER_ALIGNMENT);
        game.resignButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        handleTextDisplay(game);
        textPanel.add(Box.createVerticalGlue());
        textPanel.add(game.gameTurn);
        textPanel.add(Box.createVerticalStrut(10));
        textPanel.add(game.gameStatus);
        textPanel.add(Box.createVerticalGlue());
        textPanel.add(game.resignButton);
        textPanel.add(Box.createVerticalGlue());
        textPanel.add(Box.createVerticalStrut(10));
        gamePanel.add(textPanel, BorderLayout.EAST);
        gamePanel.add(game.board, BorderLayout.WEST);
        return gamePanel;
    }


    private void handleTextDisplay(Game game) {
        if(game.currentPlayer == game.wPlayer) {
            game.gameTurn.setText("White's Turn");
            if(game.isKingInCheck()){
                game.gameStatus.setText("Your King is in Check");
            }
            else{
                game.gameStatus.setText(" ");
            }
        }
        else{
            game.gameTurn.setText("Black's Turn");
            if(game.isKingInCheck()){
                game.gameStatus.setText("Your King is in Check");
            }
            else{
                game.gameStatus.setText(" ");
            }
        }

    }


    private JPanel createMenuPanel(CardLayout cardLayout, JPanel mainPanel) {
        JPanel menuPanel = new JPanel(null);
        menuPanel.setBackground(Color.decode("#D3D3D3"));

        JLabel homeLabel = new JLabel("Home Screen");
        homeLabel.setFont(new Font("Arial", Font.BOLD, 24));
        homeLabel.setBounds(380, 157, 200, 100);
        JButton newGameButton = new JButton("New Game");
        newGameButton.setBackground(Color.WHITE);
        newGameButton.setBounds(410, 257, 100,40);
        JButton loadGameButton = new JButton("Load Game");
        loadGameButton.setBackground(Color.WHITE);
        loadGameButton.setBounds(410, 327, 100,40);

        newGameButton.addActionListener(new ActionListener() {
           public void actionPerformed(ActionEvent e) {

               cardLayout.show(mainPanel, "New_Game");
           }
        });
        loadGameButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(mainPanel, "Load_Game");
            }
        });
        menuPanel.add(homeLabel);
        menuPanel.add(newGameButton);
        menuPanel.add(loadGameButton);
        return menuPanel;
    }
}
