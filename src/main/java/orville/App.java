package orville;

import java.util.ArrayList;
import java.util.List;

import orville.espace.Espace;
import orville.espace.ObjetSpatial;
import orville.geometry.Vecteur3D;
import orville.vaisseau.Vaisseau;
import orville.vaisseau.composants.Position;
import orville.vaisseau.composants.armement.Canon;
import orville.vaisseau.composants.defense.B10;
import orville.vaisseau.composants.defense.B24;
import orville.vaisseau.composants.defense.Bouclier;
import orville.vaisseau.composants.deplacement.IPropulseur;
import orville.vaisseau.composants.deplacement.MA22;
import orville.vaisseau.composants.deplacement.MA4;
import orville.vaisseau.composants.deplacement.MA8;
import orville.vaisseau.composants.deplacement.MIE3;
import orville.vaisseau.composants.deplacement.Moteur;
import orville.vaisseau.composants.deplacement.MoteurFactory;
import orville.vaisseau.composants.deplacement.SH9;
import orville.vaisseau.composants.detection.S00;
import orville.vaisseau.composants.detection.S42;
import orville.vaisseau.composants.detection.Scanner;
import orville.vaisseau.composants.energie.Generateur;
import orville.vaisseau.composants.energie.IConsommationEnergie;
import orville.vaisseau.composants.energie.PanneauSolaire;
import orville.vaisseau.systemes.gestionnaires.GestionnaireHyperdrive;

public class App 
{
    private static final double SPAWN_RANGE= 10000;
    private static final double ALPHA_SPAWN_CHANCE = 900;

    // Composants du vaisseau
    private static final int NUM_MA4 = 5;
    private static final int NUM_MA8 = 10;
    private static final int NUM_MA22 =5;

    private static final int NUM_S00 = 1000;
    private static final int NUM_S42 = 5;

    private static final int NUM_FRONT_CANON = 18;
    private static final int NUM_BACK_CANON= 12;

    private static final int NUM_PANNELS = 100;
    private static final int NUM_GENERATORS = 100;
    public static void main( String[] args )
    {
        PanneauDeControle panel = PanneauDeControle.getInstance();

        List<Bouclier> shields = new ArrayList<>();
        shields.add(new B24());
        shields.add(new B10());

        List<Moteur> motors = new ArrayList<>();
        motors.add(MoteurFactory.creerMoteur("MIE3"));
        for (int i = 0; i < NUM_MA4; i++) {
          motors.add(MoteurFactory.creerMoteur("MA4"));
        }

        for (int i = 0; i < NUM_MA8; i++) {
            motors.add(MoteurFactory.creerMoteur("MA8"));
        }

        for (int i = 0; i < NUM_MA22; i++) {
           motors.add(MoteurFactory.creerMoteur("MA22"));
        }
        SH9 hyperdriveMotor = new SH9();

        GestionnaireHyperdrive hyperdriveHandler = new GestionnaireHyperdrive(hyperdriveMotor, motors, shields);
        List<IPropulseur> propulsors = new ArrayList<>(motors);
        propulsors.add(hyperdriveMotor);
        
        List<Scanner> scanners = new ArrayList<>();
        for (int i = 0; i < NUM_S00; i++) {
            scanners.add(new S00(new Vecteur3D(Math.random(), Math.random(), Math.random())));
        }
        for (int i = 0; i < NUM_S42; i++) {
            scanners.add(new S42(new Vecteur3D(Math.random(), Math.random(), Math.random())));
        }

        List<Canon> weapons = new ArrayList<>();
        for (int i = 0; i < NUM_FRONT_CANON; i++) {
            weapons.add(new Canon(Position.AVANT));
        }
        for (int i = 0; i < NUM_BACK_CANON; i++) {
            weapons.add(new Canon(Position.ARRIERE));
        }

        List<IConsommationEnergie> consumers = new ArrayList<>();
        for (Scanner sc : scanners)
            consumers.add(sc);
        for (Canon c : weapons)
            consumers.add(c);
        for (Moteur m : motors)
            consumers.add(m);
        for (Bouclier b : shields)
            consumers.add(b);
        consumers.add(hyperdriveMotor);

        List<PanneauSolaire> pannels = new ArrayList<>();
        for (int i = 0; i < NUM_PANNELS; i++) {
            pannels.add(new PanneauSolaire());
        }

        List<Generateur> generators = new ArrayList<>();
        for (int i = 0; i < NUM_GENERATORS; i++) {
            generators.add(new Generateur(1000, 500));
        }
        Vaisseau ship = new Vaisseau(
            new Vecteur3D(0, 0, 0),
            propulsors,
            shields,
            weapons,
            scanners,
            consumers,
            pannels,
            generators,
            hyperdriveMotor,
            hyperdriveHandler
        );

        Espace space = Espace.getInstance();
        space.spawnObject(ship);

        ship.getNavSystem().applyPlan(new Vecteur3D(0.0, 0.0, 1e9));

        int steps = 0;
        // main Loop
        while (true) {
            // Apparition d'objets aléatoires 
            if (Math.random() * 1000 > ALPHA_SPAWN_CHANCE) {
                Vecteur3D spawnPoint = new Vecteur3D(ship.getCoordinates());
                Vecteur3D offset = new Vecteur3D(Math.random() * SPAWN_RANGE, Math.random() * SPAWN_RANGE, Math.random() * SPAWN_RANGE);
                spawnPoint.translate(offset);

                space.spawnObject(new ObjetSpatial(spawnPoint, ObjetSpatial.Type.ASTEROIDE));
            }

            // update
            ship.getNavSystem().update();
            space.simulate();

            // feedback
            if (steps == 10000) {
                System.out.print("coords: ");
                System.out.println(ship.getCoordinates());
                steps = 0;
            }
            steps++;
        }
    }
}
