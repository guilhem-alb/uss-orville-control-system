package orville.vaisseau.composants.defense;

import orville.vaisseau.composants.Composant;
import orville.vaisseau.composants.Position;
import orville.vaisseau.composants.energie.IConsommationReglable;

public abstract class Bouclier extends Composant implements IConsommationReglable {
    protected final double consumptionRate;

    protected double maxPower = 100;
    protected double powerLevel = 0;

    protected final Position position;
    
    protected Bouclier(double consumptionRate, Position position) {
        this.consumptionRate = consumptionRate;
        this.position = position;
    }

    public void setPower(double power) {
        power = Math.max(Math.min(power, maxPower), 0);
        this.powerLevel = power;
    }

    @Override
    public double consume() {
        return this.powerLevel * this.consumptionRate;
    }

    @Override
    public void setMaxConsumption(double max) {
        this.maxPower = Math.min(max / consumptionRate, 100);
    }
}
