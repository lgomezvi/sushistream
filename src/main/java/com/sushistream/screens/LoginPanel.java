package com.sushistream.screens;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

import com.sushistream.AppFrame;
import com.sushistream.ButtonPainter;
import com.sushistream.ImageID;
import com.sushistream.UIStyle;
import com.sushistream.auth.Login;

/**
 * Screen to allow a player to login to an existing account.
 * 
 * @author Sarina Cheng
 */
public class LoginPanel extends JPanel {

    private final AppFrame frame;
    private final Login login;
    private final JTextField usernameField = new JTextField();
    private final JPasswordField passwordField = new JPasswordField();
    private final JLabel errorLabel = new JLabel(" ", SwingConstants.CENTER);

    /**
     * Creates the player login UI and wires both button and keyboard-based submission.
     *
     * @param frame root application frame used for navigation and account data access
     */
    public LoginPanel(AppFrame frame) {
        // Store shared references used for navigation and authentication.
        this.frame = frame;
        this.login = new Login(frame.getAccountData().getPlayers());

        // Set up panel layout, background, and outer padding.
        setLayout(new BorderLayout(16, 16));
        setBackground(UIStyle.WHITE_COLOUR);
        setBorder(BorderFactory.createEmptyBorder(36, 56, 28, 56));

        // Add the top title label.
        JLabel title = new JLabel("Login", SwingConstants.CENTER);
        title.setFont(UIStyle.TITLE);
        title.setForeground(UIStyle.BLACK_COLOUR);
        add(title, BorderLayout.NORTH);

        // Build the vertical center stack used by the form and actions.
        JPanel center = new JPanel();
        center.setOpaque(false);
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));

        // Add top spacing before the form.
        center.add(Box.createRigidArea(new Dimension(0, 18)));

        // Build the username/password form area.
        JPanel form = new JPanel(new GridBagLayout());
        form.setOpaque(false);
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(14, 12, 14, 12);
        c.anchor = GridBagConstraints.WEST;

        // Username row label.
        c.gridx = 0;
        c.gridy = 0;
        JLabel uLabel = new JLabel("Username:");
        uLabel.setFont(UIStyle.BODY_TEXT);
        form.add(uLabel, c);

        // Username row input field.
        c.gridx = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1.0;
        usernameField.setFont(UIStyle.BODY_TEXT);
        usernameField.setPreferredSize(new Dimension(400, 48));
        usernameField.setBorder(BorderFactory.createEmptyBorder(0, 12, 0, 12));
        usernameField.setBackground(new Color(224, 224, 224));
        form.add(usernameField, c);

        // Password row label.
        c.gridx = 0;
        c.gridy = 1;
        JLabel pLabel = new JLabel("Password:");
        pLabel.setFont(UIStyle.BODY_TEXT);
        form.add(pLabel, c);

        // Password row input field.
        c.gridx = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1.0;
        passwordField.setFont(UIStyle.BODY_TEXT);
        passwordField.setPreferredSize(new Dimension(400, 48));
        passwordField.setBorder(BorderFactory.createEmptyBorder(0, 12, 0, 12));
        passwordField.setBackground(new Color(224, 224, 224));
        form.add(passwordField, c);

        // Freeze form width and align it with the center stack.
        Dimension formSize = form.getPreferredSize();
        form.setMaximumSize(formSize);
        form.setAlignmentX(CENTER_ALIGNMENT);

        // Add form and spacing into the center stack.
        center.add(form);
        center.add(Box.createRigidArea(new Dimension(0, 16)));

        // Create the primary login button.
        JButton loginBtn = new JButton("Login");
        loginBtn.setFont(UIStyle.HEADING_TWO);
        loginBtn.setBackground(UIStyle.BUTTON_COLOUR);
        loginBtn.setForeground(UIStyle.BLACK_COLOUR);
        loginBtn.setOpaque(true);
        loginBtn.setContentAreaFilled(true);
        loginBtn.setBorder(BorderFactory.createEmptyBorder(10, 28, 10, 28));
        loginBtn.setAlignmentX(CENTER_ALIGNMENT);

        // Create the back button with sprite-based visuals.
        JButton backBtn = new JButton();
        ButtonPainter.paintButton(backBtn, ImageID.BACK_BUTTON_3);

        // Wire button clicks and Enter-key submits to login/navigation actions.
        loginBtn.addActionListener(this::onLogin);
        backBtn.addActionListener(e -> frame.showScreen("mainMenu"));
        usernameField.addActionListener(this::onLogin);
        passwordField.addActionListener(this::onLogin);

        // Add Escape shortcut for quick back navigation.
        getInputMap(javax.swing.JComponent.WHEN_IN_FOCUSED_WINDOW).put(javax.swing.KeyStroke.getKeyStroke("ESCAPE"), "goBack");
        getActionMap().put("goBack", new javax.swing.AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Keep Escape behavior consistent across menu-like screens.
                frame.showScreen("mainMenu");
            }
        });

        // Configure the inline error label beneath the login button.
        errorLabel.setFont(UIStyle.BODY_TEXT);
        errorLabel.setForeground(UIStyle.ACCENT1_COLOUR);
        errorLabel.setAlignmentX(CENTER_ALIGNMENT);
        errorLabel.setPreferredSize(new Dimension(420, 30));
        errorLabel.setMaximumSize(new Dimension(520, 30));

        // Finish center stack assembly and mount it.
        center.add(loginBtn);
        center.add(Box.createRigidArea(new Dimension(0, 16)));
        center.add(errorLabel);

        add(center, BorderLayout.CENTER);

        // Build bottom bar and place the back button on the left.
        JPanel bottomBar = new JPanel(new BorderLayout());
        bottomBar.setOpaque(false);
        bottomBar.add(backBtn, BorderLayout.WEST);
        add(bottomBar, BorderLayout.SOUTH);
    }

    /**
     * Attempts a player login and transitions to the player home screen on success.
     *
     * @param e triggering action event from button or Enter key
     */
    private void onLogin(ActionEvent e) {
        // Read and normalize credentials entered by the player.
        String user = usernameField.getText().trim();
        String pass = new String(passwordField.getPassword());

        // Navigate to player home on success; otherwise show an inline error.
        if (login.attemptLogin(user, pass)) {
            errorLabel.setText(" ");
            frame.setCurrentPlayerUsername(user);
            passwordField.setText("");
            frame.showScreen("playerScreen");
        } else {
            errorLabel.setText("Invalid username or password.");
        }
    }
}