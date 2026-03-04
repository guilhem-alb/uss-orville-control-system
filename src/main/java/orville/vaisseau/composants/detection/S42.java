package orville.vaisseau.composants.detection;

import orville.geometry.Vecteur3D;
import orville.vaisseau.composants.Position;

public class S42 extends Scanner {
    private static final double CONSUMPTION = 0.01;
    private static final double RANGE = 1000000;
    
    public S42(Vecteur3D orientation, Position position) {
        super(RANGE, CONSUMPTION, orientation, position);
    }
}
