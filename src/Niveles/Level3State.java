package Niveles;

import MainPackage.GameStateManager;

public class Level3State extends PlatformLevel {
    public Level3State(GameStateManager gsm) {
        super(gsm, 3, GameStateManager.VICTORY, "e.q.citymix3.wav");
    }

    @Override
    protected void spawnSlimes() {
        addSlime(3, 370, 116);
        addSlime(3, 770, 116);
        addSlime(3, 1120, 88);
        addSlime(3, 1500, 116);
        addSlime(3, 1980, 106);
        addSlime(3, 2180, 106);
        addSlime(3, 2500, 106);
        addSlime(3, 3420, 116);
        addSlime(3, 3600, 216);
        addSlime(3, 4100, 116);
        addSlime(3, 4500, 116);
        addSlime(3, 5000, 116);
    }
}
