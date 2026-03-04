package orville.vaisseau.systemes.gestionnaires;

import java.util.List;

import orville.geometry.Vecteur3D;
import orville.vaisseau.Vaisseau;
import orville.vaisseau.composants.deplacement.IPropulseur;
import orville.vaisseau.composants.deplacement.MIE3;
import orville.vaisseau.composants.deplacement.MoteurAuxiliaire;
import orville.vaisseau.composants.deplacement.SH9;
import orville.vaisseau.systemes.navigation.ModeDeplacement;
import orville.vaisseau.systemes.navigation.Triplet;

public class GestionnaireDeplacement {
    private Triplet triplet;
    private final List<IPropulseur> propulsors;
    private final Vaisseau ship;
    private ModeDeplacement mode = ModeDeplacement.PRECISION;
    private final GestionnaireHyperdrive gestionnaireHyperdrive;

    public GestionnaireDeplacement(
        Vaisseau ship,
        List<IPropulseur> propulsors,
        GestionnaireHyperdrive gestionnaireHyperdrive
    ) {
        this.ship = ship;
        this.propulsors = propulsors;
        this.gestionnaireHyperdrive = gestionnaireHyperdrive;

        this.triplet = new Triplet(0, ship.getCoordinates(), 0);
    }

    public void applyPlan(Triplet t) {
        if (t == null) {
            this.triplet = new Triplet(0.0, new Vecteur3D(ship.getCoordinates()), 0.0);
        }
        else {
            this.triplet = new Triplet(t);
        }

        ModeDeplacement newMode = ModeDeplacement.modeFromSpeed(this.triplet.getV());

        // Gestion des entrées / sorties hyperdrive
        if (mode == ModeDeplacement.HYPERDRIVE && newMode != ModeDeplacement.HYPERDRIVE) {
            gestionnaireHyperdrive.stopHyperdrive();
        }
        else if (newMode == ModeDeplacement.HYPERDRIVE && mode != ModeDeplacement.HYPERDRIVE) {
            gestionnaireHyperdrive.activateHyperdrive();
        }

        mode = newMode;
    }

    private boolean canBeUsed(IPropulseur p) {
        return switch (mode) {
                case PRECISION  -> p instanceof MoteurAuxiliaire;
                case CROISIERE  -> p instanceof MoteurAuxiliaire || p instanceof MIE3;
                case HYPERDRIVE -> p instanceof SH9;
            };
    }

    public void updatePropulsors() {
        Vecteur3D direction = Vecteur3D.substract(this.triplet.getC(), ship.getCoordinates()).normalize();

        Vecteur3D desiredSpeed = Vecteur3D.multiply(direction, this.triplet.getV());
        Vecteur3D desiredForce = Vecteur3D.multiply(desiredSpeed, ship.WEIGHT);

        Vecteur3D totalAppliedForce = new Vecteur3D(0, 0, 0);
        for (IPropulseur p : propulsors) {
            if (!canBeUsed(p)) {
                p.stop();
                continue;

            }

            p.applyDesiredVector(desiredForce);
            Vecteur3D currAppliedForce = p.getPropulsionVector();
            totalAppliedForce.translate(currAppliedForce);

            desiredForce.translate(Vecteur3D.multiply(currAppliedForce, -1));
        }

        ship.setSpeed(Vecteur3D.multiply(totalAppliedForce, 1 / ship.WEIGHT));
    }
}
