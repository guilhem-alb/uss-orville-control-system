package orville.vaisseau;

import java.util.List;
import java.util.ArrayList;

import orville.espace.ObjetSpatial;
import orville.espace.TypeObjetSpatial;
import orville.geometry.Vecteur3D;
import orville.vaisseau.composants.deplacement.SH9;
import orville.vaisseau.composants.deplacement.IPropulseur;
import orville.vaisseau.systemes.gestionnaires.GestionnaireDeplacement;
import orville.vaisseau.systemes.gestionnaires.GestionnaireHyperdrive;

public class Vaisseau extends ObjetSpatial {
    public final double WEIGHT = 1000000;
    Vecteur3D orientation;

    private final GestionnaireDeplacement mover;

    public Vaisseau(Vecteur3D initialPos,
                    List<IPropulseur> propulsors,
                    SH9 hyperdriveMotor,


    ) {
        super(initialPos, TypeObjetSpatial.VAISSEAU);

        GestionnaireHyperdrive hyperdriveHandler = new GestionnaireHyperdrive(hyperdriveMotor, propulsors, )
        this.mover = new GestionnaireDeplacement(this, propulsors, )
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
