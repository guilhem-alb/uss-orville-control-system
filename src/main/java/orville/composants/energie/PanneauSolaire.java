package orville.composants.energie;

import orville.composants.Composant;

public class PanneauSolaire extends Composant {
    private static final double EFFICIENCY = 0.01;

    public PanneauSolaire() {}

    public double generate() {
        return EFFICIENCY;
    }
}
