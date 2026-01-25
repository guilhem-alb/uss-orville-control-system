package orville.composants.deplacement;

import orville.geometry.Vecteur3D;

public interface Propulseur {
    void applyDesiredVector(Vecteur3D v);
    Vecteur3D getPropulsionVector();
}
