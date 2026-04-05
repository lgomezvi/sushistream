package com.sushistream.screens;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.io.IOException;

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
import com.sushistream.accounts.Player;
import com.sushistream.persistence.AccountData;

/**
 * Page to create an account for new player profiles.
 * 
 * @author Clara Chen
 */
public class CreateNewAccountPanel extends JPanel {

    private final AppFrame frame;
    private final JTextField usernameField = new JTextField();
    private final JPasswordField passwordField = new JPasswordField();
    private final JLabel messageLabel = new JLabel(" ", SwingConstants.CENTER);

    /**
     * Constructs the Create New Account screen.
     * <p>
     * Lays out a form with username and password fields and a Create button.
     * Validation feedback is displayed inline via {@code messageLabel}. On success,
     * the new {@link Player} is persisted immediately. ESC and the Back button
     * return to the player management screen without saving.
     *
     * @param frame The main application frame used for navigation and account data access.
     */
    public CreateNewAccountPanel(AppFrame frame) {
        this.frame = frame;
        setLayout(new BorderLayout(16, 16));
        setBackground(UIStyle.WHITE_COLOUR);
        setBorder(BorderFactory.createEmptyBorder(36, 56, 28, 56));

        // --- Title ---
        JLabel title = new JLabel("Create New Account", SwingConstants.CENTER);
        title.setFont(UIStyle.TITLE);
        title.setForeground(UIStyle.BLACK_COLOUR);
        add(title, BorderLayout.NORTH);

        // --- Centre: form + action button + feedback label ---
        JPanel center = new JPanel();
        center.setOpaque(false);
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));

        center.add(Box.createRigidArea(new Dimension(0, 18)));

        // GridBagLayout for the two-column label+field form
        JPanel form = new JPanel(new GridBagLayout());
        form.setOpaque(false);
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(14, 12, 14, 12);
        c.anchor = GridBagConstraints.WEST;

        // Row 0: Username
        c.gridx = 0;
        c.gridy = 0;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1.0;
        JLabel uLabel = new JLabel("Username: ");
        uLabel.setFont(UIStyle.BODY_TEXT);
        form.add(uLabel, c);

        c.gridx = 1;
        usernameField.setFont(UIStyle.BODY_TEXT);
        usernameField.setPreferredSize(new Dimension(400, 48));
        usernameField.setBorder(BorderFactory.createEmptyBorder(0, 12, 0, 12));
        usernameField.setBackground(new Color(224, 224, 224));
        form.add(usernameField, c);

        // Row 1: Password
        c.gridx = 0;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1.0;
        c.gridy = 1;
        JLabel pLabel = new JLabel("Password: ");
        pLabel.setFont(UIStyle.BODY_TEXT);
        form.add(pLabel, c);

        c.gridx = 1;
        passwordField.setFont(UIStyle.BODY_TEXT);
        passwordField.setPreferredSize(new Dimension(400, 48));
        passwordField.setBorder(BorderFactory.createEmptyBorder(0, 12, 0, 12));
        passwordField.setBackground(new Color(224, 224, 224));
        form.add(passwordField, c);

        // Lock the form to its natural size so it doesn't stretch
        Dimension formSize = form.getPreferredSize();
        form.setMaximumSize(formSize);
        form.setAlignmentX(CENTER_ALIGNMENT);

        center.add(form);
        center.add(Box.createRigidArea(new Dimension(0, 16)));

        // --- Create button ---
        JButton createBtn = new JButton("Create");
        createBtn.setFont(UIStyle.HEADING_TWO);
        createBtn.setBackground(UIStyle.BUTTON_COLOUR);
        createBtn.setForeground(UIStyle.BLACK_COLOUR);
        createBtn.setOpaque(true);
        createBtn.setContentAreaFilled(true);
        createBtn.setBorder(BorderFactory.createEmptyBorder(10, 28, 10, 28));
        createBtn.setAlignmentX(CENTER_ALIGNMENT);

        // --- Back button ---
        JButton backBtn = new JButton();
        ButtonPainter.paintButton(backBtn, ImageID.BACK_BUTTON_3);

        // Wire up actions: Create button, Back button, and Enter key on both fields
        createBtn.addActionListener(this::onCreateAccount);
        backBtn.addActionListener(e -> {
            // Clear fields and feedback before navigating away
            messageLabel.setText(" ");
            messageLabel.setForeground(UIStyle.ACCENT1_COLOUR);
            usernameField.setText("");
            passwordField.setText("");
            frame.showScreen("playerManagement");
        });
        usernameField.addActionListener(this::onCreateAccount);
        passwordField.addActionListener(this::onCreateAccount);

        // ESC key mirrors the Back button behaviour
        getInputMap(javax.swing.JComponent.WHEN_IN_FOCUSED_WINDOW)
            .put(javax.swing.KeyStroke.getKeyStroke("ESCAPE"), "goBack");
        getActionMap().put("goBack", new javax.swing.AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                messageLabel.setText(" ");
                messageLabel.setForeground(UIStyle.ACCENT1_COLOUR);
                usernameField.setText("");
                passwordField.setText("");
                frame.showScreen("playerManagement");
            }
        });

        // --- Inline feedback label shown below the Create button ---
        messageLabel.setFont(UIStyle.BODY_TEXT);
        messageLabel.setForeground(UIStyle.ACCENT1_COLOUR);
        messageLabel.setAlignmentX(CENTER_ALIGNMENT);
        messageLabel.setPreferredSize(new Dimension(800, 30));
        messageLabel.setMaximumSize(new Dimension(800, 30));

        center.add(createBtn);
        center.add(Box.createRigidArea(new Dimension(0, 16)));
        center.add(messageLabel);

        add(center, BorderLayout.CENTER);

        // --- Bottom bar: back button aligned left ---
        JPanel bottomBar = new JPanel(new BorderLayout());
        bottomBar.setOpaque(false);
        bottomBar.add(backBtn, BorderLayout.WEST);
        add(bottomBar, BorderLayout.SOUTH);
    }

    /**
     * Validates form input and creates a new player account.
     * <p>
     * Both username and password must be non-empty. If the username already exists in
     * {@link AccountData}, an error message is shown. Otherwise, a new {@link Player}
     * is added and the data is persisted immediately. The fields are cleared on success.
     *
     * @param e The action event triggered by the Create button or Enter key.
     */
    private void onCreateAccount(ActionEvent e) {
        String user = usernameField.getText().trim();
        String pass = new String(passwordField.getPassword());

        // Both fields must be filled in
        if (user.isEmpty() || pass.isEmpty()) {
            messageLabel.setForeground(UIStyle.ACCENT1_COLOUR);
            messageLabel.setText("Username and password cannot be empty.");
            return;
        }

        AccountData data = frame.getAccountData();
        if (data.getPlayers().containsKey(user)) {
            // Username is already taken; prompt the user to choose another
            messageLabel.setForeground(UIStyle.ACCENT1_COLOUR);
            messageLabel.setText("select another username this one is already in use");
        } else {
            // Create the player, add to data store, and persist
            Player newPlayer = new Player(user, pass);
            data.getPlayers().put(user, newPlayer);

            try {
                frame.getAccountStore().save(data);
            } catch (IOException ex) {
                ex.printStackTrace();
            }

            // Show success feedback and clear the form
            messageLabel.setForeground(new Color(0, 153, 0));
            messageLabel.setText("New Account has been created");
            usernameField.setText("");
            passwordField.setText("");
        }
    }
}