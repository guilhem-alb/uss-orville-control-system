package orville.vaisseau.systemes.gestionnaires;

import java.util.List;

import orville.interfaceutilisateur.InterfaceUtilisateur;
import orville.vaisseau.composants.energie.Generateur;
import orville.vaisseau.composants.energie.IConsommationEnergie;
import orville.vaisseau.composants.energie.PanneauSolaire;

public class GestionnaireEnergie {
    private static final double SEUIL_ENERGIE = 0.3;
    private final List<PanneauSolaire> solarPannels;
    private final List<Generateur> generators;
    private final List<IConsommationEnergie> consumers;

    private final double maxCapacity;
    private double energyLevel;
    private boolean criticalMode = false;

    public GestionnaireEnergie(List<PanneauSolaire> solarPannels,
                          List<Generateur> generators,
                          List<IConsommationEnergie> consumers
    ) {
        this.solarPannels = solarPannels;
        this.generators = generators;
        this.consumers = consumers;

        double maxCap = 0;
        double energy = 0;
        for (Generateur g : generators) {
            maxCap += g.getCapacite();
            energy += g.getChargeLevel();
        }
        this.maxCapacity = maxCap;
        this.energyLevel = energy;
    }
    

    private boolean lowEnergyLevels() {
        return energyLevel <= maxCapacity * SEUIL_ENERGIE;
    }

    private void switchMode() {
        for (PanneauSolaire p : solarPannels)
            p.toggle();
        this.criticalMode = !criticalMode;

        if (this.criticalMode == true) {
            InterfaceUtilisateur.getInstance().getGUI().log("passage en mode d'energie critique");
        }
        else {
            InterfaceUtilisateur.getInstance().getGUI().log("repassage en mode d'energie normal");
        }
    }

    public boolean criticalMode() {
        return this.criticalMode;
    }

    public void update() {
        if (lowEnergyLevels() != criticalMode())
            switchMode();

        double energyDiff = 0;
        for (PanneauSolaire p : solarPannels) {
            if (p.isActive())
                energyDiff += p.generate();
        }
        for (IConsommationEnergie c : consumers) {
            energyDiff -= c.consume();
        }

        double newEnergyLevel = 0;
        for (Generateur g : generators) {
            energyDiff -= g.changeLevel(energyDiff);
            newEnergyLevel += g.getChargeLevel();
        }

        if (newEnergyLevel <= 0) {
            throw new IllegalStateException("Quantité d'énergie nulle dans le vaisseau, fonctions non assurées");
        }

        this.energyLevel = newEnergyLevel;

        InterfaceUtilisateur.getInstance().getGUI().updateEnergyLevelDisplay(energyLevel);
    }
}
