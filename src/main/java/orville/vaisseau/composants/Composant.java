package orville.vaisseau.composants;

public abstract class Composant {
    public enum State {ON, OFF, DOWN};
    private State state = State.ON;

    private final Capteur sensor = new Capteur();
    private final ModuleReparation repairer = new ModuleReparation();

    public void toggle(){
        if (state == State.ON){
            state=State.OFF;
        }
        else if(state == State.OFF){
            state=State.ON;
        }   
    }

    public boolean isActive() {
        return sensor.readState() == State.ON;
    }

    public State getState() {
        return sensor.readState();
    }

    private void maintenance() {
        if (sensor.readState() == State.DOWN) {
            repairer.repare();
        }
    }

    // Override dans les classes enfant
    public abstract void accept(ComposantVisiteur visitor);

    // Toutes les logiques de mises à jour automatiques de l'état doivent être implémentées ici
    public void update() {
        this.maintenance(); // maintenance automatique
    }

    // Classes internes
    private class Capteur {
        State readState() {
            return state;
        }
    }

    private class ModuleReparation {
        private static final int REPAIR_TIME = 5;
        private int repairsAdvancement = 0;
        void repare() {
            if (repairsAdvancement < REPAIR_TIME) {
                repairsAdvancement++;
            }
            else {
                repairsAdvancement = 0;
                state = State.ON;
            }
        }
    }
}
