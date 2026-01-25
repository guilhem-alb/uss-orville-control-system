package orville.vaisseau;

import orville.espace.ObjetSpatial;
import orville.espace.TypeObjetSpatial;
import orville.geometry.Vecteur3D;

public class Vaisseau extends ObjetSpatial {
    public Vaisseau(Vecteur3D initialPos) {
        super(initialPos, TypeObjetSpatial.VAISSEAU);
    }
}
