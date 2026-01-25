package orville.vaisseau.composants.deplacement;

public class MA4 extends MoteurAuxiliaire {
    private static final double SPEED_RATE = 0.001;
    private static final double CONSUMPTION_RATE = 0.01;
    
    public MA4() {
        super(SPEED_RATE, CONSUMPTION_RATE);
    }
}
