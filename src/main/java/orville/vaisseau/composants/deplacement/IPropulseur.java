package orville.vaisseau.composants.deplacement;

import orville.geometry.Vecteur3D;

public interface IPropulseur {
    void applyDesiredVector(Vecteur3D v);
    Vecteur3D getPropulsionVector();
}
