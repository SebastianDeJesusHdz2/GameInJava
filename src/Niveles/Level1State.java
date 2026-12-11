package Niveles;

import MainPackage.GameStateManager;

public class Level1State extends PlatformLevel {
    public Level1State(GameStateManager gsm) {
        super(gsm, 1, GameStateManager.LEVEL2STATE, "e.q._city.wav");
    }

    @Override
    protected void spawnSlimes() {
        addSlime(1, 300, 116);
        addSlime(1, 600, 116);
        addSlime(1, 820, 116);
        addSlime(1, 1200, 116);
        addSlime(1, 1400, 116);
        addSlime(1, 1600, 116);
        addSlime(1, 2000, 86);
        addSlime(2, 2700, 156);
        addSlime(2, 3010, 116);
        addSlime(2, 3300, 116);
        addSlime(2, 3600, 116);
        addSlime(2, 4000, 86);
        addSlime(2, 4260, 116);
        addSlime(2, 4400, 116);
        addSlime(3, 5020, 66);
    }
}
