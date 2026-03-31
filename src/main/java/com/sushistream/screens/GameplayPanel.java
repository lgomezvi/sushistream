package com.sushistream.screens;

import com.sushistream.AppFrame;
import com.sushistream.AssetLibrary;
import com.sushistream.ButtonPainter;
import com.sushistream.ImageID;
import com.sushistream.game.Plate;
import com.sushistream.game.WordGenerator;
import com.sushistream.Sprite;
import com.sushistream.SpriteLibrary;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;
import java.util.LinkedList;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.Timer;

public class GameplayPanel extends JPanel {

    private final AppFrame frame;
    private final LinkedList<Plate> activePlates = new LinkedList<>();
    private Timer gameLoop;
    
    // Level Config
    private double currentVelocity = 0;
    private double spawnIntervalSeconds = 0;
    private double timeSinceLastSpawn = 0;
    private int strikes = 0;
    private static final int MAX_STRIKES = 3;
    
    private final ImageID[] sushiTypes = {
        ImageID.SUSHI_EGG_1, ImageID.SUSHI_OCTOPUS_1, 
        ImageID.SUSHI_SALMON_1, ImageID.SUSHI_SHRIMP_1
    };
    private int nextSushiIndex = 0;
    
    // State Tracking
    private boolean isPlaying = false;
    private Sprite characterSprite;
    private double timeSinceLastFrame = 0;
    
    // Timing / Game Constants
    private static final int FPS_DELAY = 16; 
    private static final double DELTA_SECONDS = 16.0 / 1000.0;
    private static final double PLATE_Y = 400.0; // Higher up: positioned right over the right-pointing arrows

    public GameplayPanel(AppFrame frame) {
        this.frame = frame;
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(40, 48, 40, 48));
        
        // Add back button for testing at the bottom left
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        bottomPanel.setOpaque(false);
        
        JButton backBtn = new JButton();
        ButtonPainter.paintButton(backBtn, ImageID.BACK_BUTTON_3);
        backBtn.addActionListener(e -> {
            stopGame();
            frame.showScreen("chooseLevel");
        });
        
        bottomPanel.add(backBtn);
        // Note: keeping it in SOUTH. Plates are drawn manually so they will overlay if necessary
        add(bottomPanel, BorderLayout.SOUTH);
        
        // Key listener setup
        setFocusable(true);
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                handleTyping(e.getKeyChar());
            }
        });
        
        // Auto start/stop the game loop when panel is shown/hidden
        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentShown(ComponentEvent e) {
                startGame();
            }
            @Override
            public void componentHidden(ComponentEvent e) {
                stopGame();
            }
        });
        
        // Game Loop Timer
        gameLoop = new Timer(FPS_DELAY, e -> updateGameTick());
    }

    private void startGame() {
        activePlates.clear();
        strikes = 0;
        timeSinceLastSpawn = 0;
        
        int level = frame.getCurrentLevel();
        double tCross = 0;
        
        if (level == 1) {
            tCross = 12.0;
            spawnIntervalSeconds = 4.0;
            characterSprite = SpriteLibrary.getSprite(ImageID.EASY_TANUKI_IDLE_2);
        } else if (level == 2) {
            tCross = 8.0;
            spawnIntervalSeconds = 2.0;
            characterSprite = SpriteLibrary.getSprite(ImageID.MEDIUM_BEAR_IDLE_2);
        } else {
            tCross = 6.0;
            spawnIntervalSeconds = 1.2;
            characterSprite = SpriteLibrary.getSprite(ImageID.HARD_CAT_IDLE_2);
        }
        
        // Setting timer to trigger immediate spawn on first tick
        currentVelocity = 1080.0 / tCross; 
        
        timeSinceLastSpawn = spawnIntervalSeconds; // Spawn immediately
        
        isPlaying = true;
        requestFocusInWindow();
        gameLoop.start();
    }
    
    private void stopGame() {
        isPlaying = false;
        if (gameLoop != null) gameLoop.stop();
    }
    
    private void spawnPlate() {
        String word = WordGenerator.getRandomWord(frame.getCurrentLevel());
        ImageID sushiId = sushiTypes[nextSushiIndex];
        nextSushiIndex = (nextSushiIndex + 1) % sushiTypes.length;
        // Start offscreen to the LEFT
        activePlates.add(new Plate(word, -150, PLATE_Y, sushiId)); 
    }
    
    private void updateGameTick() {
        if (!isPlaying) return;
        
        timeSinceLastSpawn += DELTA_SECONDS;
        if (timeSinceLastSpawn >= spawnIntervalSeconds) {
            spawnPlate();
            timeSinceLastSpawn = 0;
        }
        
        // Update character animation (~500ms per frame) for bobbing effect
        if (characterSprite != null) {
            timeSinceLastFrame += DELTA_SECONDS;
            if (timeSinceLastFrame >= 0.5) {
                characterSprite.nextFrame();
                timeSinceLastFrame = 0;
            }
        }
        
        // Move plates Left to Right
        for (int i = 0; i < activePlates.size(); i++) {
            Plate p = activePlates.get(i);
            p.setX(p.getX() + (currentVelocity * DELTA_SECONDS)); // Move Right
        }
        
        // Check if oldest plate fell off the Right edge
        if (!activePlates.isEmpty() && activePlates.getFirst().getX() > getWidth() + 50) {
            activePlates.removeFirst();
            registerStrike();
        }
        
        repaint();
    }
    
    private void registerStrike() {
        strikes++;
        if (strikes >= MAX_STRIKES) {
            System.out.println("GAME OVER!"); // For now just print to console
            stopGame();
            frame.showScreen("results"); // Show results screen instead of chooseLevel
        }
    }
    
    private void handleTyping(char c) {
        if (!isPlaying || activePlates.isEmpty()) return;
        
        Plate activePlate = activePlates.getFirst(); // Left-most plate
        
        if (c == '\n' || c == '\r') {
            if (activePlate.isCompleteAndCorrect()) {
                activePlates.removeFirst(); // Successfully eaten
            } else {
                activePlates.removeFirst(); // Failed submission, missed string
                registerStrike();
            }
        } else if (c == '\b') { // Backspace
            activePlate.backspace();
        } else if (Character.isLetter(c)) { 
            activePlate.typeChar(c);
        }
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // 1. Draw Background
        ImageID bgId;
        int level = frame.getCurrentLevel();
        if (level == 1) {
            bgId = ImageID.BACKGROUND_EASY_1;
        } else if (level == 2) {
            bgId = ImageID.BACKGROUND_MEDIUM_1;
        } else {
            bgId = ImageID.BACKGROUND_HARD_1;
        }

        BufferedImage bg = AssetLibrary.getImage(bgId);
        if (bg != null) {
            g.drawImage(bg, 0, 0, getWidth(), getHeight(), this);
        }
        
        // 2. Draw Conveyor belt
        BufferedImage conveyor = AssetLibrary.getImage(ImageID.CONVEYOR_BELT_1);
        if (conveyor != null) {
            // Since the conveyor belt and background share the exact same asset dimensions (860x320),
            // drawing them with the same scaling bounds will align them perfectly.
            g.drawImage(conveyor, 0, 0, getWidth(), getHeight(), this);
        }
        
        // 2.5 Draw Animated Character resting on conveyor belt
        if (characterSprite != null) {
            BufferedImage currentFrame = characterSprite.getCurrentFrame();
            if (currentFrame != null) {
                // If the artist exported identical canvas proportions (like the conveyor belt), 
                // this will natively align the paws to the top edge when scaling exactly the same.
                g.drawImage(currentFrame, 0, 0, getWidth(), getHeight(), this);
            }
        }
        
        // 3. Draw Plates & Typing Words
        BufferedImage plateImg = AssetLibrary.getImage(ImageID.PLATE_BLUE_1);
        
        for (int i = 0; i < activePlates.size(); i++) {
            Plate p = activePlates.get(i);
            int pX = (int) p.getX();
            int pY = (int) p.getY() - 50;
            
            int pw = 100;
            int ph = 50;
            // Draw Blue Plate asset
            if (plateImg != null) {
                pw = plateImg.getWidth() > 0 ? plateImg.getWidth() : 100;
                ph = plateImg.getHeight() > 0 ? plateImg.getHeight() : 50;
                g.drawImage(plateImg, pX, pY, pw, ph, null);
            } else {
                g.setColor(Color.BLUE);
                g.fillRect(pX, pY, pw, ph); // standard fallback if missing
            }
            
            // Draw Sushi specific to this plate
            BufferedImage sushiImg = AssetLibrary.getImage(p.getSushiId());
            if (sushiImg != null) {
                int sw = sushiImg.getWidth() > 0 ? sushiImg.getWidth() : 80;
                int sh = sushiImg.getHeight() > 0 ? sushiImg.getHeight() : 40;
                int sX = pX + (pw - sw) / 2;
                int sY = pY + (ph - sh) / 2 - 15; // Centered but shifted up slightly for depth
                g.drawImage(sushiImg, sX, sY, sw, sh, null);
            }
            
            // Draw Target/Typed text
            String targetWord = p.getWord();
            String typedWord = p.getTypedWord();
            
            g.setFont(new Font("SansSerif", Font.BOLD, 24));
            
            int textWidth = g.getFontMetrics().stringWidth(targetWord);
            int textX = pX + (pw - textWidth) / 2; // Center horizontally on plate
            int textY = pY - 15; // Hover ABOVE the plate
            
            // Basic distinction for active plate (draws a slight highlight box)
            if (i == 0) {
                g.setColor(new Color(255, 255, 100, 150)); // Semitransparent yellow
                g.fillRect(textX - 10, textY - 24, textWidth + 20, 30);
            }
            
            int dX = textX;
            for (int j = 0; j < targetWord.length(); j++) {
                char targetC = targetWord.charAt(j);
                
                if (j < typedWord.length()) {
                    char typedC = typedWord.charAt(j);
                    if (Character.toLowerCase(targetC) == Character.toLowerCase(typedC)) {
                        g.setColor(Color.GREEN);
                    } else {
                        g.setColor(Color.RED);
                    }
                } else {
                    g.setColor(Color.BLACK);
                }
                
                String s = String.valueOf(targetC);
                g.drawString(s, dX, textY);
                dX += g.getFontMetrics().charWidth(targetC);
            }
        }
        
        // 4. Draw Strikes info
        g.setColor(Color.RED);
        g.setFont(new Font("SansSerif", Font.BOLD, 30));
        g.drawString("Strikes: " + strikes + "/" + MAX_STRIKES, 50, 100);
    }
}
