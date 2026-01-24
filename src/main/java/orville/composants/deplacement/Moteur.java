package orville.composants.deplacement;

import orville.composants.Composant;
import orville.geometry.Angle;
import orville.geometry.Vecteur3D;
import orville.interfaces.ConsommationReglable;

public abstract class Moteur extends Composant implements ConsommationReglable, Propulseur{
    protected final double consumptionRate;
    protected final double speedRate;
    protected final Vecteur3D relativeCoordinates;

    protected int powerLevel = 0;
    protected Vecteur3D directionVector = new Vecteur3D(1, 0, 0);

    protected Moteur(Vecteur3D relativeCoordinates, double speedRate, double consumptionRate) {
        this.relativeCoordinates = new Vecteur3D(relativeCoordinates);
        this.speedRate = speedRate;
        this.consumptionRate = consumptionRate;
    }

    public Vecteur3D getRelativeCoordinates() {
        return new Vecteur3D(relativeCoordinates);
    }
    
    public void rotate(Angle yaw, Angle pitch) {
        directionVector.rotate(yaw, pitch);
    }

    @Override
    public double consume() {
        return this.powerLevel * this.consumptionRate;
    }

    @Override
    public void setPower(int power) {
        assert power >= 0 && power <= 100;
        this.powerLevel = power;
    }

    @Override
    public Vecteur3D getPropulsionVector() {
        this.directionVector.normalize();
        return Vecteur3D.multiply(directionVector, speedRate * powerLevel);
    }
}
