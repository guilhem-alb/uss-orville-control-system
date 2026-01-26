package orville.vaisseau.composants.armement;

import orville.espace.Espace;
import orville.espace.ObjetSpatial;
import orville.espace.TypeObjetSpatial;
import orville.geometry.Vecteur3D;
import orville.vaisseau.composants.Composant;
import orville.vaisseau.composants.Position;
import orville.vaisseau.composants.energie.IConsommationEnergie;

public class Canon extends Composant implements IConsommationEnergie {
    private static final double CONS_PER_SHOT = 10;
    private static final double PROJECTILE_SPEED = 1000000; // km.s^-1
    private static final int WINDUP_SPEED = 10; //

    private final Position pos;

    private int timeToNextShot = 0;
    private double nextConsumption = 0;

    public Canon(Position pos) {
        this.pos = pos;
    }

    public Position getPosition() {
        return this.pos;
    }

    public boolean canShoot() {
        return timeToNextShot <= 0 && this.isActive();
    }

    public void shootAt(Vecteur3D target) {
        if (!canShoot())
            return;

        nextConsumption += CONS_PER_SHOT;
        Vecteur3D position = Espace.getInstance().getShipCoordinates();

        Vecteur3D direction = Vecteur3D.substract(target, position);
        direction.normalize();
        direction.scale(PROJECTILE_SPEED); // Devient le vecteur de vitesse

        ObjetSpatial projectile = new ObjetSpatial(position,
                                                    TypeObjetSpatial.PROJECTILE,
                                                    direction);

        Espace.getInstance().spawnObject(projectile);

        this.timeToNextShot = WINDUP_SPEED;
    }

    @Override
    public void update() {
        super.update();
        if (this.timeToNextShot > 0) {
            this.timeToNextShot--;
        }
    }

    // interface ConsommationEnergie
    @Override
    public double consume() {
        if (isActive()) {
            double curr_cons = nextConsumption;
            nextConsumption = 0;
            return curr_cons;
        }
        return 0;
    }
}
