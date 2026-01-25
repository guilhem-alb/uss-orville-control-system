package orville.vaisseau.composants.armement;

import orville.espace.Espace;
import orville.espace.ObjetSpatial;
import orville.espace.TypeObjetSpatial;
import orville.vaisseau.composants.Composant;
import orville.vaisseau.composants.Position;
import orville.vaisseau.composants.energie.IConsommationEnergie;
import orville.geometry.Vecteur3D;

public class Canon extends Composant implements IConsommationEnergie {
    private static final double CONS_PER_SHOT = 10;
    private static final double PROJECTILE_SPEED = 1000000; // km.s^-1
    
    private final Position pos;

    private double next_consumption = 0;

    public Canon(Position pos) {
        this.pos = pos;
    }

    public Position getPosition() {
        return this.pos;
    }

    public void shoot_at(Vecteur3D target) {
        next_consumption += CONS_PER_SHOT;
        Vecteur3D position = Espace.getInstance().getShipCoordinates();

        Vecteur3D direction = Vecteur3D.substract(target, position);
        direction.normalize();
        direction.scale(PROJECTILE_SPEED); // Devient le vecteur de vitesse

        ObjetSpatial projectile = new ObjetSpatial(position,
                                                    TypeObjetSpatial.PROJECTILE,
                                                    direction);

        Espace.getInstance().spawnObject(projectile);
    }

    // interface ConsommationEnergie
    @Override
    public double consume() {
        double curr_cons = next_consumption;
        next_consumption = 0;
        return curr_cons;
    }
}
