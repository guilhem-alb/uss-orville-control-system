package orville.vaisseau;

import java.util.List;

import orville.espace.ObjetSpatial;
import orville.geometry.Vecteur3D;
import orville.vaisseau.composants.armement.Canon;
import orville.vaisseau.composants.defense.Bouclier;
import orville.vaisseau.composants.deplacement.IPropulseur;
import orville.vaisseau.composants.deplacement.SH9;
import orville.vaisseau.composants.detection.Scanner;
import orville.vaisseau.composants.energie.Generateur;
import orville.vaisseau.composants.energie.IConsommationEnergie;
import orville.vaisseau.composants.energie.PanneauSolaire;
import orville.vaisseau.systemes.gestionnaires.GestionnaireDeplacement;
import orville.vaisseau.systemes.gestionnaires.GestionnaireDetection;
import orville.vaisseau.systemes.gestionnaires.GestionnaireEnergie;
import orville.vaisseau.systemes.gestionnaires.GestionnaireHyperdrive;
import orville.vaisseau.systemes.gestionnaires.GestionnaireTir;
import orville.vaisseau.systemes.navigation.SystemeNavigation;

public class Vaisseau extends ObjetSpatial {
    public final double WEIGHT = 1e5;

    private final SystemeNavigation navSystem;

    public Vaisseau(
        Vecteur3D initialPos,
        List<IPropulseur> propulsors,
        List<Bouclier> shields,
        List<Canon> weapons,
        List<Scanner> scanners,
        List<IConsommationEnergie> consumers,
        List<PanneauSolaire> pannels,
        List<Generateur> generators,
        SH9 hyperdriveMotor,
        GestionnaireHyperdrive hyperdriveHandler
    ) {
        super(initialPos, ObjetSpatial.Type.VAISSEAU);

        GestionnaireDeplacement mover = new GestionnaireDeplacement(this, propulsors, hyperdriveHandler);
        GestionnaireDetection detector = new GestionnaireDetection(scanners);
        GestionnaireEnergie energySystem = new GestionnaireEnergie(pannels, generators, consumers);
        GestionnaireTir shooter = new GestionnaireTir(weapons, shields);

        this.navSystem = new SystemeNavigation(detector, mover, shooter, energySystem, this);
    }

    public SystemeNavigation getNavSystem() {
        return this.navSystem;
    }

    @Override
    public void setSpeed(Vecteur3D speed) {
        super.setSpeed(speed);
    }

    public Vecteur3D getOrientation() {
        Vecteur3D speedVector = this.getSpeedVector();
        if (speedVector.isNullVector()) {
            return new Vecteur3D(1, 0, 0); // toujours donner une orientation
        }
        return this.getSpeedVector().normalize();
    }
}
