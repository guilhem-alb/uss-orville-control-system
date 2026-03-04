package orville.vaisseau.composants.armement;

import orville.espace.Espace;
import orville.espace.ObjetSpatial;
import orville.geometry.Vecteur3D;
import orville.vaisseau.composants.Composant;
import orville.vaisseau.composants.ComposantVisiteur;
import orville.vaisseau.composants.Position;
import orville.vaisseau.composants.energie.IConsommationEnergie;


public class Canon extends Composant implements IConsommationEnergie {
    private static final double CONS_PER_SHOT = 10;

    private final Position pos;

    private double nextConsumption = 0;


    public Canon(Position pos) {
        this.pos = pos;
    }

    public Position getPosition() {
        return this.pos;
    }

    public void shootAt(Vecteur3D target) {
        if (!isActive())
            return;

        this.nextConsumption += Canon.CONS_PER_SHOT;
        Vecteur3D position = Espace.getInstance().getShipCoordinates();

        // simplification pour la simulation, le projectile atteindra la cible dans exactement un tick de simulation,
        // la collision ne serait sinon pas détéctée si le projectile ne tombe pas sur la cible lors d'un tick
        Vecteur3D speed = Vecteur3D.substract(target, position);

        ObjetSpatial projectile = new ObjetSpatial(
            position,
            ObjetSpatial.Type.PROJECTILE,
            speed
        );

        Espace.getInstance().spawnObject(projectile);
    }

    @Override
    public void update() {
        super.update();
    }

    // interface ConsommationEnergie
    @Override
    public double consume() {
        if (isActive()) {
            double curr_cons = this.nextConsumption;
            this.nextConsumption = 0;
            return curr_cons;
        }
        return 0;
    }

    @Override
    public void accept(ComposantVisiteur visitor) {
        visitor.visite(this);
   }
}
