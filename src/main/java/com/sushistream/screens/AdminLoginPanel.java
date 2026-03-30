package com.sushistream.screens;

import com.sushistream.AppFrame;
import com.sushistream.AssetLibrary;
import com.sushistream.ButtonPainter;
import com.sushistream.ImageID;
import com.sushistream.UIStyle;
import com.sushistream.auth.Login;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Graphics;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

public class AdminLoginPanel extends JPanel {

    private final AppFrame frame;
    private final Login login;
    private final JTextField usernameField = new JTextField(24);
    private final JPasswordField passwordField = new JPasswordField(24);

    public AdminLoginPanel(AppFrame frame) {
        this.frame = frame;
        this.login = new Login(frame.getAccountData().getAdmins());
        setLayout(new BorderLayout(16, 16));
        setOpaque(false);
        setBorder(BorderFactory.createEmptyBorder(40, 48, 40, 48));

        JLabel title = new JLabel("Admin login", SwingConstants.CENTER);
        title.setFont(UIStyle.HEADING_ONE);
        title.setForeground(UIStyle.BLACK_COLOUR);
        add(title, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        form.setOpaque(false);
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6, 8, 6, 8);
        c.anchor = GridBagConstraints.WEST;

        c.gridx = 0;
        c.gridy = 0;
        JLabel uLabel = new JLabel("Username");
        uLabel.setFont(UIStyle.BODY_TEXT);
        form.add(uLabel, c);
        c.gridx = 1;
        usernameField.setFont(UIStyle.BODY_TEXT);
        form.add(usernameField, c);

        c.gridx = 0;
        c.gridy = 1;
        JLabel pLabel = new JLabel("Password");
        pLabel.setFont(UIStyle.BODY_TEXT);
        form.add(pLabel, c);
        c.gridx = 1;
        passwordField.setFont(UIStyle.BODY_TEXT);
        form.add(passwordField, c);

        add(form, BorderLayout.CENTER);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 0));
        buttons.setOpaque(false);
        JButton loginBtn = new JButton();
        ButtonPainter.paintButton(loginBtn, ImageID.DOOR_BUTTON_3);
        JButton backBtn = new JButton();
        ButtonPainter.paintButton(backBtn, ImageID.BACK_BUTTON_3);
        loginBtn.addActionListener(this::onLogin);
        backBtn.addActionListener(e -> frame.showScreen("mainMenu"));
        buttons.add(loginBtn);
        buttons.add(backBtn);
        add(buttons, BorderLayout.SOUTH);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(AssetLibrary.getImage(ImageID.BACKGROUND_EASY_1), 0, 0, getWidth(), getHeight(), this);
    }

    private void onLogin(ActionEvent e) {
        String user = usernameField.getText().trim();
        String pass = new String(passwordField.getPassword());
        if (login.attemptLogin(user, pass)) {
            passwordField.setText("");
            frame.showScreen("adminControls");
        } else {
            JOptionPane.showMessageDialog(
                    this,
                    "Invalid username or password.",
                    "SushiStream",
                    JOptionPane.WARNING_MESSAGE);
        }
    }
}
