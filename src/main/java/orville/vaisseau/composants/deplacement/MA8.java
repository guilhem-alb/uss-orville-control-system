package orville.vaisseau.composants.deplacement;

public class MA8 extends MoteurAuxiliaire {
    private static final double SPEED_RATE = 0.003;
    private static final double CONSUMPTION_RATE = 0.03;
    
    public MA8() {
        super(SPEED_RATE, CONSUMPTION_RATE);
    }
}
