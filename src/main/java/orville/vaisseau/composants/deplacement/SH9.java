package orville.vaisseau.composants.deplacement;

import orville.geometry.Vecteur3D;
import orville.vaisseau.composants.Composant;
import orville.vaisseau.composants.ComposantVisiteur;
import orville.vaisseau.composants.energie.IConsommationEnergie;

/**
 * Propulseur Hyperdrive
 * Accélère le vaisseau avec une force élevée et constante.
 * Consommation élevée.
 */
public class SH9 extends Composant implements IConsommationEnergie, IPropulseur {
    // Forces (valeurs interpolées des intervalles hyperdrive et poids du vaisseau pour simplifier)
    private static final double MAX_FORCE = 2e12;
    private static final double MIN_FORCE = 5e8; 
    private static final double CONSUMPTION = 100;

    private Vecteur3D forceVector;

    public SH9() {
        this.forceVector = new Vecteur3D(0, 0, 0);
    }

    private boolean canProduceForce(Vecteur3D v) {
        double force = v.norm();
        return force > MIN_FORCE && force < MAX_FORCE;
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
        if (!isActive())    this.toggle();
        assert (canProduceForce(v));
        this.forceVector = new Vecteur3D(v);
    }

    @Override
    public void stop() {
        if (this.isActive())
            this.toggle();
    }

    @Override
    public Vecteur3D getPropulsionVector() {
        if (isActive()) 
            return new Vecteur3D(this.forceVector);
        return new Vecteur3D(0, 0, 0);
    }

    @Override
    public void accept(ComposantVisiteur visitor) {
        visitor.visite(this);
    }

}

