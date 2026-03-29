package com.sushistream.gameplay_gui;

// Import Packages:
import java.awt.*;
import java.util.*;
import javax.swing.JPanel;
import com.sushistream.*;
import com.sushistream.logic.*;

public class MiddlePanel extends JPanel{
    private Level level;
    private HashMap<String, Sushi> sushiBox;
    private ArrayList<Sushi> activeSushi = new ArrayList<Sushi>();
    private Character character;
    private ConveyorTimer timer;
    private LayeredSprite background;
    private Sprite machines;
    private GameSession session;

    public MiddlePanel(Dimension dimensions) {
        setMaximumSize(dimensions);
        setMinimumSize(dimensions);
        setPreferredSize(dimensions);
        setAlignmentX(Component.CENTER_ALIGNMENT);
    }

    public void startGame(GameSession session, Level level) {
        this.level = level;

        AnimationMaker creator = new AnimationMaker();
        sushiBox = creator.makeAllSushi(level);
        character = creator.createCharacter(level);
        timer = creator.createTimer();
        background = creator.createBackground(level);
        machines = SpriteLibrary.getSprite(AssetLibrary.ImageID.MACHINES_1);

        String word;
        for (int i = 0; i < 3; i++) {
            word = session.getWord(i);
            loadSushi(word);
        }
    }

    public void loadSushi(String key) {
        activeSushi.add(sushiBox.get(key));

        Iterator<Sushi> sushiList = activeSushi.iterator();

        while (sushiList.hasNext()) {
            Sushi sushi = sushiList.next();
            sushi.nextSlotPosition();
            if (sushi.getSlotPosition() == 6) sushiList.remove();
        }
    }

    public void nextFrame() {
        character.nextFrame();
    }

    public void nextTimerFrame() {
        timer.nextState();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        background.draw(g, 0, 0, this);
        character.draw(g, this);

        if (!activeSushi.isEmpty()) {
            for(Sushi sushi: activeSushi) {
                sushi.draw(g, this);
            }
        }

        machines.draw(g, 0, 0, this);
        timer.draw(g, this);
    }
}
