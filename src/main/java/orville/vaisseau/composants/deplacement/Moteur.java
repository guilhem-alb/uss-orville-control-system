package orville.vaisseau.composants.deplacement;

import orville.geometry.Vecteur3D;
import orville.vaisseau.composants.Composant;
import orville.vaisseau.composants.ComposantVisiteur;
import orville.vaisseau.composants.energie.IConsommationReglable;

public abstract class Moteur extends Composant implements IConsommationReglable, IPropulseur {
    protected final double consumptionRate; // e.p^-1
    protected final double forceRate; // km.s^-1.p^-1

    protected double maxPower = 100;
    protected double powerLevel = 0;
    protected Vecteur3D directionVector = new Vecteur3D(1, 0, 0);

    protected Moteur(double forceRate, double consumptionRate) {
        this.forceRate = forceRate;
        this.consumptionRate = consumptionRate;
    }

    protected void setPower(double power) {
        power = Math.max(Math.min(power, maxPower), 0);
        this.powerLevel = power;

        if (this.powerLevel == 0 && this.isActive()) {
            this.toggle();
        }
    }


    @Override
    public void toggle() {
        super.toggle();
        if (!this.isActive())
            this.setPower(0);
    }
    
    // Interface ConsommationReglable
    @Override
    public double consume() {
        if (isActive())
            return this.powerLevel * this.consumptionRate;
        return 0;
    }

    @Override
    public void setMaxConsumption(double max) {
        this.maxPower = Math.min(max / consumptionRate, 100);
    }

    @Override
    public double getPowerLevel() {
        return this.powerLevel;
    }

    // Interface Propulseur
    @Override
    public void applyDesiredVector(Vecteur3D v) {
        if (isActive()) this.toggle();
        this.setPower(v.norm() / forceRate);
        this.directionVector = new Vecteur3D(v);
        this.directionVector.normalize();
        
    }

    @Override
    public void stop() {
        if (this.isActive())
            this.toggle();
    }

    @Override
    public Vecteur3D getPropulsionVector() {
        return Vecteur3D.multiply(directionVector, forceRate * powerLevel);
    }

    @Override
    public void accept(ComposantVisiteur visitor) {
        visitor.visite(this);
    }
}
