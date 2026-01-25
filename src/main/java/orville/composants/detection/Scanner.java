package orville.composants.detection;

import orville.composants.Composant;
import orville.espace.ObjetSpatial;
import orville.geometry.Vecteur3D;
import orville.interfaces.ConsommationEnergie;

public abstract class Scanner extends Composant implements ConsommationEnergie {
    protected final double consumption;
    protected final double range;
    protected final Vecteur3D orientation;

    protected Scanner(double range, double consumption, Vecteur3D orientation) {
        this.range = range;
        this.consumption = consumption;
        this.orientation = new Vecteur3D(orientation);
        this.orientation.normalize();
    }

    public ObjetSpatial detect() {

    }

    // interface ConsommationEnergie
    @Override
    public double consume() {
        return this.consumption;
    }
}
