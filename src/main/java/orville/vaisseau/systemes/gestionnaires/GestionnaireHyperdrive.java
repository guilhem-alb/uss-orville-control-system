package orville.vaisseau.systemes.gestionnaires;

import java.util.List;

import orville.interfaceutilisateur.InterfaceUtilisateur;
import orville.vaisseau.composants.defense.Bouclier;
import orville.vaisseau.composants.deplacement.IPropulseur;
import orville.vaisseau.composants.deplacement.Moteur;
import orville.vaisseau.composants.deplacement.SH9;

public class GestionnaireHyperdrive {
    private final SH9 hyperdriveMotor;

    private final List<IPropulseur> motors;
    private final List<Bouclier> shields;

    public GestionnaireHyperdrive(SH9 hyperdrivePropulsor, List<IPropulseur> motors, List<Bouclier> shields) {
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
        for (IPropulseur p : motors) {
            if (p instanceof Moteur m && m.isActive())   m.toggle();
        }

        for (Bouclier s : shields) {
            if (s.isActive())   s.toggle();
            InterfaceUtilisateur.getInstance().getGUI().log("toggle");
        }

        hyperdriveMotor.toggle();
    }

    public void stopHyperdrive() {
        if (!isHyperdriveActive()) return;

        // activation boucliers et moteurs
        for (IPropulseur p : motors) {
            if (p instanceof Moteur m && !m.isActive())   m.toggle();
        }

        for (Bouclier s : shields) {
            if (!s.isActive())   s.toggle();
        }

        hyperdriveMotor.toggle();
    }
}
