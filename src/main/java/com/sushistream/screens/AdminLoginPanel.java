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
 * Screen that allows an admin to log in. 
 * 
 * @author Sarina Cheng
 */
public class AdminLoginPanel extends JPanel {
    private final AppFrame frame;
    private final Login login;
    private final JTextField usernameField = new JTextField();
    private final JPasswordField passwordField = new JPasswordField();
    private final JLabel errorLabel = new JLabel(" ", SwingConstants.CENTER);

    /**
     * Constructor to create the admin login UI.
     *
     * @param frame root application frame used for navigation and account data access
     */
    public AdminLoginPanel(AppFrame frame) {
        // Store shared references used for navigation and credential checking.
        this.frame = frame;
        this.login = new Login(frame.getAccountData().getAdmins());

        // Set up the panel's top-level layout and outer spacing.
        setLayout(new BorderLayout(16, 16));
        setBackground(UIStyle.WHITE_COLOUR);
        setBorder(BorderFactory.createEmptyBorder(36, 56, 28, 56));

        // Add the screen title at the top.
        JLabel title = new JLabel("Admin Login", SwingConstants.CENTER);
        title.setFont(UIStyle.TITLE);
        title.setForeground(UIStyle.BLACK_COLOUR);
        add(title, BorderLayout.NORTH);

        // Build the vertical container for form, button, and error message.
        JPanel center = new JPanel();
        center.setOpaque(false);
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));

        // Add top breathing room before the form.
        center.add(Box.createRigidArea(new Dimension(0, 18)));

        // Create the login form (username and password).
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
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1.0;
        JLabel pLabel = new JLabel("Password:");
        pLabel.setFont(UIStyle.BODY_TEXT);
        form.add(pLabel, c);

        // Password row input field.
        c.gridx = 1;
        passwordField.setFont(UIStyle.BODY_TEXT);
        passwordField.setPreferredSize(new Dimension(400, 48));
        passwordField.setBorder(BorderFactory.createEmptyBorder(0, 12, 0, 12));
        passwordField.setBackground(new Color(224, 224, 224));
        form.add(passwordField, c);

        // Center it in the vertical stack.
        Dimension formSize = form.getPreferredSize();
        form.setMaximumSize(formSize);
        form.setAlignmentX(CENTER_ALIGNMENT);

        center.add(form);
        center.add(Box.createRigidArea(new Dimension(0, 16)));

        // Create and style the primary login button.
        JButton loginBtn = new JButton("Login");
        loginBtn.setFont(UIStyle.HEADING_TWO);
        loginBtn.setBackground(UIStyle.BUTTON_COLOUR);
        loginBtn.setForeground(UIStyle.BLACK_COLOUR);
        loginBtn.setOpaque(true);
        loginBtn.setContentAreaFilled(true);
        loginBtn.setBorder(BorderFactory.createEmptyBorder(10, 28, 10, 28));
        loginBtn.setAlignmentX(CENTER_ALIGNMENT);

        // Create the back button using sprite-based button painting.
        JButton backBtn = new JButton();
        ButtonPainter.paintButton(backBtn, ImageID.BACK_BUTTON_3);

        // Wire all login and navigation actions.
        loginBtn.addActionListener(this::onLogin);
        backBtn.addActionListener(e -> frame.showScreen("mainMenu"));
        usernameField.addActionListener(this::onLogin);
        passwordField.addActionListener(this::onLogin);

        // Register Escape as a keyboard shortcut to go back.
        getInputMap(javax.swing.JComponent.WHEN_IN_FOCUSED_WINDOW).put(javax.swing.KeyStroke.getKeyStroke("ESCAPE"), "goBack");
        getActionMap().put("goBack", new javax.swing.AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Provide a keyboard shortcut back to the main menu.
                frame.showScreen("mainMenu");
            }
        });

        // Configure the inline error label shown under the login button.
        errorLabel.setFont(UIStyle.BODY_TEXT);
        errorLabel.setForeground(UIStyle.ACCENT1_COLOUR);
        errorLabel.setAlignmentX(CENTER_ALIGNMENT);
        errorLabel.setPreferredSize(new Dimension(420, 30));
        errorLabel.setMaximumSize(new Dimension(520, 30));

        // Assemble center content and place it in the panel.
        center.add(loginBtn);
        center.add(Box.createRigidArea(new Dimension(0, 16)));
        center.add(errorLabel);

        add(center, BorderLayout.CENTER);

        // Add bottom navigation bar containing the back button.
        JPanel bottomBar = new JPanel(new BorderLayout());
        bottomBar.setOpaque(false);
        bottomBar.add(backBtn, BorderLayout.WEST);
        add(bottomBar, BorderLayout.SOUTH);
    }

    /**
     * Validates submitted admin credentials and routes to admin controls on success.
     *
     * @param e triggering action event from button or Enter key
     */
    private void onLogin(ActionEvent e) {
        // Read and sanitize user-entered credentials.
        String user = usernameField.getText().trim();
        String pass = new String(passwordField.getPassword());

        // Route on successful login, otherwise show an inline error.
        if (login.attemptLogin(user, pass)) {
            errorLabel.setText(" ");
            passwordField.setText("");
            frame.showScreen("adminControls");
        } else {
            errorLabel.setText("Invalid username or password.");
        }
    }
}