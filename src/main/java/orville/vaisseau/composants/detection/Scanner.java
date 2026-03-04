package orville.vaisseau.composants.detection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import orville.espace.Espace;
import orville.espace.ObjetAvecDistance;
import orville.espace.ObjetSpatial;
import orville.geometry.Vecteur3D;
import orville.vaisseau.composants.Composant;
import orville.vaisseau.composants.ComposantVisiteur;
import orville.vaisseau.composants.Position;
import orville.vaisseau.composants.energie.IConsommationEnergie;

public abstract class Scanner extends Composant implements IConsommationEnergie, IDetecteur {
    private static final double VISION_RADIUS = 0.5; // définit le rayon du cylindre de vision

    private final Position position;
    protected final double consumption;
    protected final double range;
    protected final Vecteur3D orientation;

    protected Scanner(double range, double consumption, Vecteur3D orientation, Position position) {
        this.range = range;
        this.consumption = consumption;
        this.orientation = new Vecteur3D(orientation);
        this.orientation.normalize();
        this.position = position;
    }

    private boolean isInLineOfSight(ObjetSpatial o) {
        Vecteur3D shipPos = Espace.getInstance().getShipCoordinates();

        Vecteur3D objDir = Vecteur3D.substract(o.getCoordinates(), shipPos);
        objDir.normalize();

        double colFactor = Vecteur3D.dotProduct(objDir, orientation);

        return colFactor >= VISION_RADIUS;
    }

    public Position getPosition() {
        return this.position;
    }

    @Override
    public List<ObjetAvecDistance> detect() {
        List<ObjetAvecDistance> objects = Espace.getInstance().getSortedObjects();
        if (objects != null) {
            for (ObjetAvecDistance o : objects) {

                if (o.distance > range) {
                    return Collections.emptyList(); // Les objets restants sont en dehors du champ de vision
                }

                if (isInLineOfSight(o.object)) {
                    List<ObjetAvecDistance> res = new ArrayList<>(); 
                    res.add(o); 
                    return res; // Les objets plus lointains sont cachés par celui là
                }
            }
        }
        
        return Collections.emptyList();
    }

    // interface ConsommationEnergie
    @Override
    public double consume() {
        if (isActive())
            return this.consumption;
        return 0;
    }

    @Override
    public void accept(ComposantVisiteur visitor) {
        visitor.visite(this);
    }
}
