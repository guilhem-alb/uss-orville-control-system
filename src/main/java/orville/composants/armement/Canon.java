package orville.composants.armement;

import javax.swing.text.Position;

import orville.composants.Composant;
import orville.geometry.Vecteur3D;
import orville.interfaces.ConsommationEnergie;

public class Canon extends Composant implements ConsommationEnergie {
    private static final double CONS_PER_SHOT = 10;

    private final Position position;
    
    private double next_consumption = 0;

    public Canon(Position pos) {
        this.position = pos;
    }

    public Position getPosition() {
        return this.position;
    }

    public void shoot_at(Vecteur3D target) {
        next_consumption += CONS_PER_SHOT;
    }

    // interface ConsommationEnergie
    @Override
    public double consume() {
        double curr_cons = next_consumption;
        next_consumption = 0;
        return curr_cons;
    }
}
