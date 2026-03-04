package orville.vaisseau.composants.energie;

import orville.vaisseau.composants.Composant;
import orville.vaisseau.composants.ComposantVisiteur;

public class PanneauSolaire extends Composant {
    private static final double EFFICIENCY = 0.01;

    public PanneauSolaire() {
        this.toggle(); // commencent desactives
    }

    public double generate() {
        if (isActive())
            return EFFICIENCY;
        return 0;
    }

    @Override
    public void accept(ComposantVisiteur visitor) {
        visitor.visite(this);
    }
}
