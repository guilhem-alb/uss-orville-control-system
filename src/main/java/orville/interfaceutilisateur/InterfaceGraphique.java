package orville.interfaceutilisateur;

import orville.geometry.Vecteur3D;
import orville.vaisseau.systemes.navigation.ModeDeplacement;

/**
 * Interface graphique contenant les informations du vaisseau et son etat
 * wrapper autour de TerminalDisplayer
 */
public class InterfaceGraphique {
    private static final int DISPLAY_LINES = 4;
    private static final int MAX_LOGS      = 10;

    private static final String TOP_SEPARATOR    = "===================== USS ORVILLE =====================";
    private static final String MID_SEPARATOR    = "========================= LOGS ========================";
    private static final String BOTTOM_SEPARATOR = "=======================================================";

    private final TerminalDisplayer displayer;

    public InterfaceGraphique() {
        this.displayer = new TerminalDisplayer(DISPLAY_LINES, MAX_LOGS, TOP_SEPARATOR, MID_SEPARATOR, BOTTOM_SEPARATOR);
    }

    private void setDisplay(DisplaySlot slot, String content) {
        displayer.setDisplayLine(slot.getIndex(), content);
    }


    public void updateEnergyLevelDisplay(double energyLevel) {
        String content = "Niveau d'energie: " + energyLevel;

        this.setDisplay(DisplaySlot.ENERGY_LEVEL, content);
    }

    public void updateComponentsDisplay(String content) {
        this.setDisplay(DisplaySlot.COMPONENTS_STATE, content);
    }

    public void updateNavigationModeDisplay(ModeDeplacement mode) {
        String content = "Mode: " + mode;

        this.setDisplay(DisplaySlot.NAVIGATION_MODE, content);
    }

    public void updateShipPositionDisplay(Vecteur3D position) {
        String content = "Position actuelle: " + position;

        this.setDisplay(DisplaySlot.SHIP_POSITION, content);
    } 


    public synchronized void log(String message) {
        displayer.log(message);
    }

    public synchronized void render() {
        this.displayer.render();
    }

    /**
     * Associe les informations à afficher à leurs index dans le TerminalDisplayer
     * (essentiellement une map)
     */
    private enum DisplaySlot {
        ENERGY_LEVEL(0),
        COMPONENTS_STATE(1),
        NAVIGATION_MODE(2),
        SHIP_POSITION(3);

        private final int index;

        DisplaySlot(int index) {
            this.index = index;
        }

        public int getIndex() {
            return this.index;
        }
    }
}