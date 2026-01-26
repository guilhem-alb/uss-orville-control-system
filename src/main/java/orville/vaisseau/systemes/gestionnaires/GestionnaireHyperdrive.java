package orville.vaisseau.systemes.gestionnaires;

import java.util.List;

import orville.vaisseau.composants.defense.Bouclier;
import orville.vaisseau.composants.deplacement.Moteur;
import orville.vaisseau.composants.deplacement.SH9;

public class GestionnaireHyperdrive {
    private final SH9 hyperdriveMotor;

    private final List<Moteur> motors;
    private final List<Bouclier> shields;

    public GestionnaireHyperdrive(SH9 hyperdrivePropulsor, List<Moteur> motors, List<Bouclier> shields) {
        this.hyperdriveMotor = hyperdrivePropulsor;
        this.motors = motors;
        this.shields = shields;
    }

    public boolean isHyperdriveActive() {
        return hyperdriveMotor.isActive();
    }

    public void activateHyperdrive() {
        if (isHyperdriveActive()) return;
        // Désactivation boucliers et moteurs
        for (Moteur m : motors) {
            if (m.isActive())   m.toggle();
        }

        for (Bouclier s : shields) {
            if (s.isActive())   s.toggle();
        }

        hyperdriveMotor.toggle();
    }

    public void stopHyperdrive() {
        if (!isHyperdriveActive()) return;

        // activation boucliers et moteurs
        for (Moteur m : motors) {
            if (!m.isActive())   m.toggle();
        }

        for (Bouclier s : shields) {
            if (!s.isActive())   s.toggle();
        }

        hyperdriveMotor.toggle();
    }
}
