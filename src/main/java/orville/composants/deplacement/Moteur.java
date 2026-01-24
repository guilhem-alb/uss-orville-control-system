package orville.composants.deplacement;
import orville.composants.Composant;
import orville.interfaces.ConsommationReglable;

public abstract class Moteur extends Composant implements ConsommationReglable {
    protected int powerLevel;
    protected float angle;

    public void rotate(float angle){
        this.angle=angle;
    }
}
