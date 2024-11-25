package MainPackage;

import Interfaces.GameOverScreen;
import Interfaces.VictoryScreen;
import Niveles.Level1State;
import Niveles.Level2State;
import Niveles.Level3State;
import Menus.Controles;
import Menus.MenuNiveles;
import Menus.MenuOpciones;
import Menus.MenuPrincipal;
import java.util.ArrayList;

public class GameStateManager {
    private ArrayList<GameState> gameStates;
    private int currentState;
    public static final int MENUSTATE = 0;
    public static final int MENULEVELS = 1;
    public static final int MENUOPCIONES = 2;
    public static final int CONTROLES = 3;
    public static final int LEVEL1STATE = 4;
    public static final int LEVEL2STATE = 5;
    public static final int LEVEL3STATE = 6;
    public static final int GAMEOVER = 7;
    public static final int VICTORY = 8;
    public GameStateManager() {
        gameStates = new ArrayList<GameState>();
        currentState = MENUSTATE;
        gameStates.add(new MenuPrincipal(this));
        gameStates.add(new MenuNiveles(this));
        gameStates.add(new MenuOpciones(this));
        gameStates.add(new Controles(this));
        gameStates.add(new Level1State(this));
        gameStates.add(new Level2State(this));
        gameStates.add(new Level3State(this));
        gameStates.add(new GameOverScreen(this));
        gameStates.add(new VictoryScreen(this));
    }
    public GameState getGameState(int state) {
        if (state >= 0 && state < gameStates.size()) {
            return gameStates.get(state);
        }
        return null;
    }
    public void setState(int state) {
        currentState = state;
        gameStates.get(currentState).init();
    }
    public void update() {
        gameStates.get(currentState).update();
    }
    public void draw(java.awt.Graphics2D g) {
        gameStates.get(currentState).draw(g);
    }
    public void keyPressed(int k) {
        gameStates.get(currentState).keyPressed(k);
    }
    public void keyReleased(int k) {
        gameStates.get(currentState).keyReleased(k);
    }
}