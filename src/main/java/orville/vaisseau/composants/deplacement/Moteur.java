package orville.vaisseau.composants.deplacement;

import orville.geometry.Vecteur3D;
import orville.vaisseau.composants.Composant;
import orville.vaisseau.composants.energie.IConsommationReglable;

public abstract class Moteur extends Composant implements IConsommationReglable, IPropulseur {
    protected final double consumptionRate; // e.p^-1
    protected final double speedRate; // km.s^-1.p^-1

    protected double maxPower = 100;
    protected double powerLevel = 0;
    protected Vecteur3D directionVector = new Vecteur3D(1, 0, 0);

    protected Moteur(double speedRate, double consumptionRate) {
        this.speedRate = speedRate;
        this.consumptionRate = consumptionRate;
    }

    protected void setPower(double power) {
        power = Math.max(Math.min(power, maxPower), 0);
        this.powerLevel = power;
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

    // Interface Propulseur
    @Override
    public void applyDesiredVector(Vecteur3D v) {
        this.setPower(v.norm() / speedRate);
        this.directionVector = new Vecteur3D(v);
        this.directionVector.normalize();
    }

    @Override
    public Vecteur3D getPropulsionVector() {
        if (isActive())
            return Vecteur3D.multiply(directionVector, speedRate * powerLevel);
        return new Vecteur3D(0, 0, 0);
    }
}
