package orville.vaisseau.composants.energie;

import orville.vaisseau.composants.Composant;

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
     * Quantité d'énergie demandée au générateur;
     * @return
     * La quantité d'énergie fournie réélement par le générateur.
     */
    public double consume(double amount) {
        assert amount >= 0;

        double energyGiven = Math.min(amount, this.chargeLevel);

        this.chargeLevel -= energyGiven;
        return energyGiven;
    }
    
    /**
     * Stockage d'énergie dans le générateur.
     * @param amount
     * Quantité d'énergie donnée au générateur;
     * @return
     * La quantité d'énergie réélement stockée par le générateur.
     */
    public double charge(double amount) {
        assert amount >= 0;

        double energyRecharged = Math.min(capacite - chargeLevel, amount);
        
        this.chargeLevel += energyRecharged;
        return energyRecharged;
    }
}
