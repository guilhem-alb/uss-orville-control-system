package orville.vaisseau.composants.defense;

import orville.vaisseau.composants.Position;

public class B10 extends Bouclier {
    private static final Position POSITION = Position.ARRIERE;
    private static final double CONSUMPTION_RATE = 0.05;

    public B10() {
        super(CONSUMPTION_RATE, POSITION);
    }
}
