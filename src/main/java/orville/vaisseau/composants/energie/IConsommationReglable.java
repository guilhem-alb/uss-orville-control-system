package orville.vaisseau.composants.energie;

public interface IConsommationReglable extends IConsommationEnergie {
    void setMaxConsumption(double max);
    double getPowerLevel();
}
