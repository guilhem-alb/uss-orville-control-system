package orville.vaisseau.composants.detection;

import orville.geometry.Vecteur3D;
import orville.vaisseau.composants.Position;

public class S00 extends Scanner {
    private static final double CONSUMPTION = 0.005;
    private static final double RANGE = 10000;
    
    public S00(Vecteur3D orientation, Position position) {
        super(RANGE, CONSUMPTION, orientation, position);
    }
}
