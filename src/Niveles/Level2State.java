package Niveles;

import MainPackage.GameStateManager;

public class Level2State extends PlatformLevel {
    public Level2State(GameStateManager gsm) {
        super(gsm, 2, GameStateManager.LEVEL3STATE, "e.q.citymix2.wav");
    }

    @Override
    protected void spawnSlimes() {
        addSlime(2, 400, 116);
        addSlime(2, 650, 48);
        addSlime(2, 770, 116);
        addSlime(2, 1200, 66);
        addSlime(2, 1600, 66);
        addSlime(2, 1900, 116);
        addSlime(2, 2200, 66);
        addSlime(3, 2480, 116);
        addSlime(3, 2760, 116);
        addSlime(3, 3000, 116);
        addSlime(3, 3500, 116);
        addSlime(3, 3680, 116);
        addSlime(3, 4240, 86);
        addSlime(3, 4680, 116);
        addSlime(3, 5000, 46);
    }
}
