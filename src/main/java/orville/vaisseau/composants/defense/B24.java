package orville.vaisseau.composants.defense;

import orville.vaisseau.composants.Position;

public class B24 extends Bouclier {
    private static final Position POSITION = Position.AVANT;
    private static final double CONSUMPTION_RATE = 0.1;

    public B24() {
        super(CONSUMPTION_RATE, POSITION);
    }
}
