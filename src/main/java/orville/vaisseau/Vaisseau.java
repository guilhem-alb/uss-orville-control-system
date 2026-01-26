package orville.vaisseau;

import orville.espace.ObjetSpatial;
import orville.espace.TypeObjetSpatial;
import orville.geometry.Vecteur3D;

public class Vaisseau extends ObjetSpatial {
    public final double WEIGHT = 1000000;
    Vecteur3D orientation;

    public Vaisseau(Vecteur3D initialPos) {
        super(initialPos, TypeObjetSpatial.VAISSEAU);
    }

    @Override
    public void accelerate(Vecteur3D accelerationVector) {
        super.accelerate(accelerationVector);
        Vecteur3D speedVector = this.getSpeedVector();
        if (!speedVector.isNullVector()) {
            orientation = speedVector;
            orientation.normalize();
        }
    }

    public Vecteur3D getOrientation() {
        return new Vecteur3D(this.orientation);
    }
}
