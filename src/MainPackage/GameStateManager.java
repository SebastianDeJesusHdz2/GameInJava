package MainPackage;

import Interfaces.GameOverScreen;
import Interfaces.VictoryScreen;
import Niveles.Level1State;
import Niveles.Level2State;
import Niveles.Level3State;
import Menus.Controles;
import Menus.Creditos;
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
    public static final int CREDITOS = 9;
    public GameStateManager() {
        gameStates = new ArrayList<GameState>();
        try {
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
            gameStates.add(new Creditos(this));
            setState(MENUSTATE);
        } catch (Exception e) {
            System.err.println("Error inicializacion de estados: " + e.getMessage());
            e.printStackTrace();
        }
    }
    public GameState getGameState(int state) {
        try {
            if (state >= 0 && state < gameStates.size()) {
                return gameStates.get(state);
            }
        } catch (Exception e) {
            System.err.println("Error al obtener el estado del juego " + state + ": " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }
    public void setState(int state) {
        try {
            if (state >= 0 && state < gameStates.size()) {
                currentState = state;
                gameStates.get(currentState).init();
            } else {
                throw new IllegalArgumentException("Estado invalido: " + state);
            }
        } catch (Exception e) {
            System.err.println("Error al cambiar el estado" + state + ": " + e.getMessage());
            e.printStackTrace();
        }
    }
    public void update() {
        try {
            gameStates.get(currentState).update();
        } catch (Exception e) {
            System.err.println("Error al actualizar el estado" + currentState + ": " + e.getMessage());
            e.printStackTrace();
        }
    }
    public void draw(java.awt.Graphics2D g) {
        try {
            gameStates.get(currentState).draw(g);
        } catch (Exception e) {
            System.err.println("Error de dibujado" + currentState + ": " + e.getMessage());
            e.printStackTrace();
        }
    }
    public void keyPressed(int k) {
        try {
            gameStates.get(currentState).keyPressed(k);
        } catch (Exception e) {
            System.err.println("Error al presionar la tecla " + currentState + ": " + e.getMessage());
            e.printStackTrace();
        }
    }
    public void keyReleased(int k) {
        try {
            gameStates.get(currentState).keyReleased(k);
        } catch (Exception e) {
            System.err.println("Error al procesar la liberacion de la tecla" + currentState + ": " + e.getMessage());
            e.printStackTrace();
        }
    }
}
