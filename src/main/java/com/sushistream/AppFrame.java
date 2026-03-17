package com.sushistream;

import com.sushistream.screens.*;
import javax.swing.*;
import java.awt.*;

public class AppFrame extends JFrame {

    CardLayout layout = new CardLayout();
    JPanel container = new JPanel(layout);

    public AppFrame() {

        setTitle("SushiStream");
        setSize(1080, 720);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        container.add(new MainMenuPanel(this), "mainMenu");
        container.add(new MainMenuDataPanel(this), "mainMenuData");
        container.add(new LoginPanel(this), "login");
        container.add(new PlayerScreenPanel(this), "playerScreen");
        container.add(new ChooseLevelPanel(this), "chooseLevel");
        container.add(new GameplayPanel(this), "gameplay");
        container.add(new ResultsScreenPanel(this), "results");
        container.add(new TypingStatisticsPanel(this), "typingStatistics");
        container.add(new ItemShopPanel(this), "itemShop");
        container.add(new ViewHighScoresPanel(this), "viewHighScores");
        container.add(new HowToPlayScreenPanel(this), "howToPlay");
        container.add(new AdminLoginPanel(this), "adminLogin");
        container.add(new AdminControlsPanel(this), "adminControls");
        container.add(new PlayerManagementPanel(this), "playerManagement");
        container.add(new CreateNewAccountPanel(this), "createNewAccount");
        container.add(new PlayerAdminControlsPanel(this), "playerAdminControls");
        container.add(new PlayerTypingStatisticsPanel(this), "playerTypingStatistics");
        container.add(new ResetPasswordForPlayerPanel(this), "resetPasswordForPlayer");
        container.add(new ResetStatisticsForPlayerPanel(this), "resetStatisticsForPlayer");
        container.add(new ResetOverallHighScoresPanel(this), "resetOverallHighScores");

        add(container);
        showScreen("mainMenu");

        setVisible(true);
    }

    public void showScreen(String name){
        layout.show(container, name);
    }
}
