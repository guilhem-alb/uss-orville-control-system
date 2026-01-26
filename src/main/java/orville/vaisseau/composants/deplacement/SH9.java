package orville.vaisseau.composants.deplacement;

import orville.geometry.Vecteur3D;
import orville.vaisseau.composants.Composant;
import orville.vaisseau.composants.energie.IConsommationEnergie;

/**
 * Propulseur Hyperdrive
 * Accélère le vaisseau avec une force élevée et constante.
 * Consommation élevée.
 */
public class SH9 extends Composant implements IConsommationEnergie, IPropulseur {
    private static final double FORCE_FACTOR = 1000000;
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
        directionVector = new Vecteur3D(v);
        directionVector.normalize();
    }

    @Override
    public Vecteur3D getPropulsionVector() {
        if (isActive())
            return Vecteur3D.multiply(directionVector, SH9.FORCE_FACTOR);
        return new Vecteur3D(0, 0, 0);
    }
}
