package orville.vaisseau.composants.deplacement;

public class MA22 extends MoteurAuxiliaire {
    private static final double SPEED_RATE = 0.005;
    private static final double CONSUMPTION_RATE = 0.05;

    public MA22() {
        super(SPEED_RATE, CONSUMPTION_RATE);
    }
}
