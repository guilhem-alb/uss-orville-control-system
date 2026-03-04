package orville.interfaceutilisateur;

import java.util.List;

public class InterfaceUtilisateur {
    private static final InterfaceUtilisateur instance = new InterfaceUtilisateur();

    private final InterfaceGraphique gui; // gère l'affichage
    private final LecteurEntree reader;

    private Thread inputThread;

    private boolean listening = false;

    private InterfaceUtilisateur() {
        this.gui = new InterfaceGraphique();
        this.reader = new LecteurEntree();
    }

    public static InterfaceUtilisateur getInstance() {
        return instance;
    }

    /**
     * Gestion des entrees
     */
    public void startReading() {
        if (!listening) {
            this.reader.start();
            this.inputThread = new Thread(reader);
            this.inputThread.start();
            listening = true;
        }
    }

    public void stopReading() {
        if (listening) {
            try {
                this.reader.stop();
                this.inputThread.join();
            }
            catch (InterruptedException ie) {}
            listening = false;
        }
    }

    public boolean isReading() {
        return this.listening;
    }

    public List<String> getInputs() {
        return this.reader.getInputs();
    }

    /**
     * Pour les sorties
     */
    public InterfaceGraphique getGUI() {
        return this.gui;
    }
}
