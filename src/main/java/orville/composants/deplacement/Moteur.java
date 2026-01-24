package orville.composants.deplacement;
import orville.composants.Composant;
import orville.interfaces.ConsommationReglable;

public abstract class Moteur extends Composant implements ConsommationReglable {
    protected int powerLevel;
    protected float consumption;
    protected float angle;

    
    public void rotate(float angle) {
        assert(angle >= 0.0 && angle <= 180.0);
        this.angle=angle;
    }

    @Override
    public float consume() {
        return this.powerLevel * this.consumption;
    }
    
    @Override
    public void setPower(int power) {
        assert(power >= 0 && power <= 100);
        this.powerLevel = power;
    }
}
