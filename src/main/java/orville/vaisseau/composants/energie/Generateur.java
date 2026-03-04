package orville.vaisseau.composants.energie;

import orville.vaisseau.composants.Composant;
import orville.vaisseau.composants.ComposantVisiteur;

public class Generateur extends Composant {
    private final double capacite;
    private double chargeLevel;

    public Generateur(double capacite, double charge) {
        assert capacite >= 0 && charge >= 0;

        this.capacite = capacite;
        this.chargeLevel = charge;
    }

    public double getCapacite() {
        return this.capacite;
    }

    public double getChargeLevel() {
        return this.chargeLevel;
    }

        /**
         * Récupération d'énergie stockée dans le générateur.
         * @param amount
         * Quantité d'énergie demandée ou fournie au générateur;
         * @return
         * Le changement d'énergie dans le générateur.
         */
        public double changeLevel(double amount) {
            if (isActive()) {
                double prevCharge = chargeLevel; 

                this.chargeLevel -= amount;
                chargeLevel = Math.max(0, Math.min(chargeLevel, capacite));
                return (prevCharge - chargeLevel);
            }
            return 0;
        }

        @Override
        public void accept(ComposantVisiteur visitor) {
            visitor.visite(this);
        }
}
