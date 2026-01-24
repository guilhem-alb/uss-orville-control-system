package orville.composants.boucliers;

import orville.composants.Composant;
import orville.interfaces.ConsommationReglable;

public abstract class Bouclier extends Composant implements ConsommationReglable {
    protected int powerLevel;
    protected float consumption;
    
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
