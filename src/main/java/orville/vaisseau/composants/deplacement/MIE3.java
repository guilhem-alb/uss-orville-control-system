package orville.vaisseau.composants.deplacement;

public class MIE3 extends Moteur {
    private static final double SPEED_RATE = 1000;
    private static final double CONSUMPTION_RATE = 0.5;

    public MIE3() {
        super(SPEED_RATE, CONSUMPTION_RATE);
    }

}
