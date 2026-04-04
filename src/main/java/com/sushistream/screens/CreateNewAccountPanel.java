package com.sushistream.screens;

import com.sushistream.AppFrame;
import com.sushistream.ButtonPainter;
import com.sushistream.ImageID;
import com.sushistream.UIStyle;
import com.sushistream.accounts.Player;
import com.sushistream.persistence.AccountData;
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

    public CreateNewAccountPanel(AppFrame frame) {
        this.frame = frame;
        setLayout(new BorderLayout(16, 16));
        setBackground(UIStyle.WHITE_COLOUR);
        setBorder(BorderFactory.createEmptyBorder(36, 56, 28, 56));

        JLabel title = new JLabel("Create New Account", SwingConstants.CENTER);
        title.setFont(UIStyle.getTitle());
        title.setForeground(UIStyle.BLACK_COLOUR);
        add(title, BorderLayout.NORTH);

        JPanel center = new JPanel();
        center.setOpaque(false);
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));

        center.add(Box.createRigidArea(new Dimension(0, 18)));

        JPanel form = new JPanel(new GridBagLayout());
        form.setOpaque(false);
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(14, 12, 14, 12);
        c.anchor = GridBagConstraints.WEST;

        c.gridx = 0;
        c.gridy = 0;
        JLabel uLabel = new JLabel("Username: ");
        uLabel.setFont(UIStyle.getBodyText());
        form.add(uLabel, c);

        c.gridx = 1;
        usernameField.setFont(UIStyle.getBodyText());
        usernameField.setPreferredSize(new Dimension(400, 48));
        usernameField.setBorder(BorderFactory.createEmptyBorder(0, 12, 0, 12));
        usernameField.setBackground(new Color(224, 224, 224));
        form.add(usernameField, c);

        c.gridx = 0;
        c.gridy = 1;
        JLabel pLabel = new JLabel("Password: ");
        pLabel.setFont(UIStyle.getBodyText());
        form.add(pLabel, c);

        c.gridx = 1;
        passwordField.setFont(UIStyle.getBodyText());
        passwordField.setPreferredSize(new Dimension(400, 48));
        passwordField.setBorder(BorderFactory.createEmptyBorder(0, 12, 0, 12));
        passwordField.setBackground(new Color(224, 224, 224));
        form.add(passwordField, c);

        Dimension formSize = form.getPreferredSize();
        form.setMaximumSize(formSize);
        form.setAlignmentX(CENTER_ALIGNMENT);

        center.add(form);
        center.add(Box.createRigidArea(new Dimension(0, 16)));

        JButton createBtn = new JButton("Create");
        createBtn.setFont(UIStyle.getHeadingTwo());
        createBtn.setBackground(UIStyle.BUTTON_COLOUR);
        createBtn.setForeground(UIStyle.BLACK_COLOUR);
        createBtn.setOpaque(true);
        createBtn.setContentAreaFilled(true);
        createBtn.setBorder(BorderFactory.createEmptyBorder(10, 28, 10, 28));
        createBtn.setAlignmentX(CENTER_ALIGNMENT);

        JButton backBtn = new JButton();
        ButtonPainter.paintButton(backBtn, ImageID.BACK_BUTTON_3);

        createBtn.addActionListener(this::onCreateAccount);
        backBtn.addActionListener(e -> {
            messageLabel.setText(" ");
            messageLabel.setForeground(UIStyle.ACCENT1_COLOUR);
            usernameField.setText("");
            passwordField.setText("");
            frame.showScreen("playerManagement");
        });
        usernameField.addActionListener(this::onCreateAccount);
        passwordField.addActionListener(this::onCreateAccount);

        getInputMap(javax.swing.JComponent.WHEN_IN_FOCUSED_WINDOW).put(javax.swing.KeyStroke.getKeyStroke("ESCAPE"), "goBack");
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

        messageLabel.setFont(UIStyle.getBodyText());
        messageLabel.setForeground(UIStyle.ACCENT1_COLOUR);
        messageLabel.setAlignmentX(CENTER_ALIGNMENT);
        messageLabel.setPreferredSize(new Dimension(800, 30));
        messageLabel.setMaximumSize(new Dimension(800, 30));

        center.add(createBtn);
        center.add(Box.createRigidArea(new Dimension(0, 16)));
        center.add(messageLabel);

        add(center, BorderLayout.CENTER);

        JPanel bottomBar = new JPanel(new BorderLayout());
        bottomBar.setOpaque(false);
        bottomBar.add(backBtn, BorderLayout.WEST);
        add(bottomBar, BorderLayout.SOUTH);
    }

    private void onCreateAccount(ActionEvent e) {
        String user = usernameField.getText().trim();
        String pass = new String(passwordField.getPassword());
        
        if (user.isEmpty() || pass.isEmpty()) {
            messageLabel.setForeground(UIStyle.ACCENT1_COLOUR);
            messageLabel.setText("Username and password cannot be empty.");
            return;
        }

        AccountData data = frame.getAccountData();
        if (data.getPlayers().containsKey(user)) {
            messageLabel.setForeground(UIStyle.ACCENT1_COLOUR);
            messageLabel.setText("select another username this one is already in use");
        } else {
            Player newPlayer = new Player(user, pass);
            data.getPlayers().put(user, newPlayer);
            
            try {
                frame.getAccountStore().save(data);
            } catch (IOException ex) {
                ex.printStackTrace();
            }

            messageLabel.setForeground(new Color(0, 153, 0)); // Success green color
            messageLabel.setText("New Account has been created");
            usernameField.setText("");
            passwordField.setText("");
        }
    }
}
