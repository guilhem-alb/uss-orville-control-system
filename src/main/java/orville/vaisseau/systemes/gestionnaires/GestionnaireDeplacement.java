package orville.vaisseau.systemes.gestionnaires;

import java.util.List;

import orville.geometry.Vecteur3D;
import orville.vaisseau.Vaisseau;
import orville.vaisseau.composants.deplacement.IPropulseur;
import orville.vaisseau.composants.deplacement.MIE3;
import orville.vaisseau.composants.deplacement.MoteurAuxiliaire;
import orville.vaisseau.composants.deplacement.SH9;
import orville.vaisseau.systemes.navigation.Triplet;

public class GestionnaireDeplacement {
    private Triplet triplet;
    private final List<IPropulseur> propulsors;
    private final Vaisseau ship;
    private ModeDeplacement mode = ModeDeplacement.PRECISION;
    private final GestionnaireHyperdrive gestionnaireHyperdrive;

    public GestionnaireDeplacement(Vaisseau ship, List<IPropulseur> propulsors, GestionnaireHyperdrive gestionnaireHyperdrive) {
        this.ship = ship;
        this.propulsors = propulsors;
        this.gestionnaireHyperdrive = gestionnaireHyperdrive;
    }

    public void applyPlan(Triplet t) {
        triplet = t;
        ModeDeplacement newMode = ModeDeplacement.modeFromSpeed(t.getV());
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
                case PRECISION -> p instanceof MoteurAuxiliaire;
                case CROISIERE -> p instanceof MoteurAuxiliaire || p instanceof MIE3;
                case HYPERDRIVE -> p instanceof SH9;
            };
    } 

    public void updatePropulsors() {
        Vecteur3D desiredAcceleration = Vecteur3D.substract(ship.getSpeedVector(),
                                                            Vecteur3D.multiply(triplet.getC(), triplet.getV())
                                            );
        Vecteur3D desiredForce = Vecteur3D.multiply(desiredAcceleration, 1 / ship.WEIGHT);
        for (IPropulseur p : propulsors) {
            if (canBeUsed(p)) {
                p.applyDesiredVector(desiredForce);
                Vecteur3D appliedForce = p.getPropulsionVector();
                desiredForce.translate(Vecteur3D.multiply(appliedForce, -1));

                ship.accelerate(Vecteur3D.multiply(appliedForce, ship.WEIGHT));
            }
            else {
                p.applyDesiredVector(new Vecteur3D(0, 0, 0));
            }
        }
    }

    private enum ModeDeplacement {
        PRECISION(0, 0.3), // ]0, 0.3]
        CROISIERE(0.3, 10000), // ]0.3, 10^5]
        HYPERDRIVE(10000, Double.MAX_VALUE); // ]10^5, 10^8]

        private final double minSpeed;
        private final double maxSpeed;

        private ModeDeplacement(double minSpeed, double maxSpeed) {
            this.minSpeed = minSpeed;
            this.maxSpeed = maxSpeed;
        }

        private boolean contains(double speed) {
            return speed >= minSpeed && speed < maxSpeed;
        }

        public static ModeDeplacement modeFromSpeed(double speed) {
            for (ModeDeplacement mode : values()) {
                if (mode.contains(speed))
                    return mode;
            }
            throw new IllegalArgumentException("Vitesse invalide: " + speed);
        }
    }
}
