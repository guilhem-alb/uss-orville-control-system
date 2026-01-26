package orville.vaisseau.composants.deplacement;

import orville.geometry.Vecteur3D;

public interface IPropulseur {
    /** Vecteur de force vers lequel doit travailler le propulseur */
    void applyDesiredVector(Vecteur3D v);
    Vecteur3D getPropulsionVector();
}
