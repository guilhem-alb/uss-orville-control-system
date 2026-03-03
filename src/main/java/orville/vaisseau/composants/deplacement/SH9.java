package orville.vaisseau.composants.deplacement;

import orville.geometry.Vecteur3D;
import orville.vaisseau.composants.Composant;
import orville.vaisseau.composants.energie.IConsommationEnergie;
import orville.vaisseau.visitor.ComposantVisitor;
import orville.vaisseau.visitor.VisitableComposant;

/**
 * Propulseur Hyperdrive
 * Accélère le vaisseau avec une force élevée et constante.
 * Consommation élevée.
 */
public class SH9 extends Composant implements IConsommationEnergie, IPropulseur, VisitableComposant {
    private static final double FORCE_FACTOR = 1e9;
    private static final double CONSUMPTION = 100;

    private Vecteur3D directionVector;

    public SH9() {
        this.directionVector = new Vecteur3D(1, 0, 0);
    }

    // interface ConsommationEnergie
    @Override
    public double consume() {
        if (isActive())
            return SH9.CONSUMPTION;
        return 0;
    }

    // interface Propulseur
    @Override
    public void applyDesiredVector(Vecteur3D v) {
        if (isActive()) {
            directionVector = new Vecteur3D(v);
            directionVector.normalize();
        }
    }

    @Override
    public Vecteur3D getPropulsionVector() {
        return Vecteur3D.multiply(directionVector, SH9.FORCE_FACTOR);
    }

    @Override
    public void accept(ComposantVisitor visitor) {
      visitor.visit(this);
}
}
