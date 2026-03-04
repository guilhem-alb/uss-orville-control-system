package orville;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

import orville.espace.Espace;
import orville.espace.ObjetSpatial;
import orville.geometry.Vecteur3D;
import orville.interfaceutilisateur.InterfaceUtilisateur;
import orville.vaisseau.PanneauDeControle;
import orville.vaisseau.Vaisseau;
import orville.vaisseau.composants.Composant;
import orville.vaisseau.composants.Position;
import orville.vaisseau.composants.armement.Canon;
import orville.vaisseau.composants.deplacement.SystemePropulsion;
import orville.vaisseau.composants.detection.S00;
import orville.vaisseau.composants.detection.S42;
import orville.vaisseau.composants.energie.Generateur;
import orville.vaisseau.composants.energie.PanneauSolaire;

public class App 
{
    // Generation d'obstacles
    private static final double SPAWN_RANGE = 1000;
    private static final double ALPHA_SPAWN_CHANCE = 500;

    // Composants du vaisseau
    private static final int NUM_MA4  = 5;
    private static final int NUM_MA8  = 10;
    private static final int NUM_MA22 = 5;

    private static final int NUM_FRONT_S00 = 250;
    private static final int NUM_BACK_S00  = 250;
    private static final int NUM_LEFT_S00  = 250;
    private static final int NUM_RIGHT_S00 = 250;

    private static final int NUM_S42 = 5;

    private static final int NUM_FRONT_CANON = 18;
    private static final int NUM_BACK_CANON  = 12;

    private static final int NUM_PANNELS    = 100;
    private static final int NUM_GENERATORS = 100;

    // temps entre mises à jours de la simulation
    private static final long TICK_TIME = 200; // ms
    private static final int TICKS_PER_MOVEMENT_UPDATE = 5;

    private static int tickCounter = 0;

    private static Vaisseau createShip(Vecteur3D startPos) {
        List<Composant> components = new ArrayList<>();
        SystemePropulsion.Builder propBuilder = new SystemePropulsion.Builder(components);

        propBuilder.addHyperdrive().addMA22(NUM_MA22).addMA4(NUM_MA4).addMA8(NUM_MA8).addMIE3();
        
        for (int i = 0; i < NUM_FRONT_S00; i++) {
            components.add(new S00(new Vecteur3D(Math.random(), Math.random(), Math.random()), Position.AVANT));
        }
        for (int i = 0; i < NUM_BACK_S00; i++) {
            components.add(new S00(new Vecteur3D(Math.random(), Math.random(), Math.random()), Position.ARRIERE));
        }
        for (int i = 0; i < NUM_LEFT_S00; i++) {
            components.add(new S00(new Vecteur3D(Math.random(), Math.random(), Math.random()), Position.GAUCHE));
        }
        for (int i = 0; i < NUM_RIGHT_S00; i++) {
            components.add(new S00(new Vecteur3D(Math.random(), Math.random(), Math.random()), Position.DROITE));
        }
        for (int i = 0; i < NUM_S42; i++) {
            components.add(new S42(new Vecteur3D(Math.random(), Math.random(), Math.random()), Position.AVANT));
        }

        for (int i = 0; i < NUM_FRONT_CANON; i++) {
            components.add(new Canon(Position.AVANT));
        }
        for (int i = 0; i < NUM_BACK_CANON; i++) {
            components.add(new Canon(Position.ARRIERE));
        }

        for (int i = 0; i < NUM_PANNELS; i++) {
            components.add(new PanneauSolaire());
        }

        for (int i = 0; i < NUM_GENERATORS; i++) {
            components.add(new Generateur(1000, 500));
        }
        
        Vaisseau ship = new Vaisseau(startPos, components, propBuilder.build().getPropulseurs());

        Espace space = Espace.getInstance();
        space.spawnObject(ship);

        return ship;
    }

    // Parse les commandes et execute l'action du panneau de controle correspondante
    static private void execInput(String input, PanneauDeControle commands) {
        String[] parts = input.split(input); // séparation des arguments

        switch (parts[0]) {
            case "goto":
                if (parts.length < 4) {
                    InterfaceUtilisateur.getInstance().getGUI().log("pas assez de coordonnees pour definir une destination");
                }
                int x = Integer.parseInt(parts[1]);
                int y = Integer.parseInt(parts[2]);
                int z = Integer.parseInt(parts[3]);

                commands.goTo(new Vecteur3D(x, y, z));
                break;
            case "stop":
                commands.stopFlight();
            default:
                InterfaceUtilisateur.getInstance().getGUI().log("Commande inconnue: '" + parts[0] + "'");
        }
    }

    public static void main( String[] args )
    {
        Vaisseau ship = createShip(new Vecteur3D(0.0, 0.0, 0.0));
        PanneauDeControle commands = ship.getControls();
        Espace space = Espace.getInstance();

        commands.goTo(new Vecteur3D(1e11, -1e5, 1e7));

        ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();

        // Thread de simulation 
        scheduler.scheduleAtFixedRate(() -> {
            tickCounter++;
            if (Math.random() * 1000 > ALPHA_SPAWN_CHANCE) {
                Vecteur3D spawnPoint = new Vecteur3D(ship.getCoordinates());
                Vecteur3D offset = new Vecteur3D(Math.random() * SPAWN_RANGE, Math.random() * SPAWN_RANGE, Math.random() * SPAWN_RANGE);
                spawnPoint.translate(offset);
                space.spawnObject(new ObjetSpatial(spawnPoint, ObjetSpatial.Type.ASTEROIDE));
            }
            if (tickCounter >= TICKS_PER_MOVEMENT_UPDATE) {
                // List<String> inputs = InterfaceUtilisateur.getInstance().getInputs();
                // for (String i : inputs) {
                //     execInput(i, commands);
                // }
                ship.updateSystems();
                space.simulate();
                InterfaceUtilisateur.getInstance().getGUI().render();
                tickCounter = 0;
            }

        }, 0, TICK_TIME, TimeUnit.MILLISECONDS);
    }
}
