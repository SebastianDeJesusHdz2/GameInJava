package Fisica;

public class Physics {
    private double gravity;
    private double maxFallSpeed;
    public Physics(double gravity, double maxFallSpeed) {
        this.gravity = gravity;
        this.maxFallSpeed = maxFallSpeed;
    }
    public double applyGravity(double dy, boolean onGround) {
        if (!onGround) {
            dy += gravity;
            if (dy > maxFallSpeed) {
                dy = maxFallSpeed;
            }
        }
        return dy;
    }
}

