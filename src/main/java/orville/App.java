package orville;

import java.util.ArrayList;
import java.util.List;

import orville.espace.Espace;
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
import orville.vaisseau.composants.deplacement.SH9;
import orville.vaisseau.composants.detection.S00;
import orville.vaisseau.composants.detection.S42;
import orville.vaisseau.composants.detection.Scanner;
import orville.vaisseau.composants.energie.Generateur;
import orville.vaisseau.composants.energie.IConsommationEnergie;
import orville.vaisseau.composants.energie.PanneauSolaire;
import orville.vaisseau.systemes.gestionnaires.GestionnaireHyperdrive;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {

        List<Bouclier> shields = new ArrayList<>();
        shields.add(new B24());
        shields.add(new B10());

        List<Moteur> motors = new ArrayList<>();
        motors.add(new MIE3());
        for (int i = 0; i < 5; i++) {
            motors.add(new MA4());
        }
        for (int i = 0; i < 10; i++) {
            motors.add(new MA8());
        }
        for (int i = 0; i < 5; i++) {
            motors.add(new MA22());
        }
        SH9 hyperdriveMotor = new SH9();

        GestionnaireHyperdrive hyperdriveHandler = new GestionnaireHyperdrive(hyperdriveMotor, motors, shields);
        List<IPropulseur> propulsors = new ArrayList<>(motors);
        propulsors.add(hyperdriveMotor);
        
        List<Scanner> scanners = new ArrayList<>();
        for (int i = 0; i < 1000; i++) {
            scanners.add(new S00(new Vecteur3D(Math.random(), Math.random(), Math.random())));
        }
        for (int i = 0; i < 5; i++) {
            scanners.add(new S42(new Vecteur3D(Math.random(), Math.random(), Math.random())));
        }

        List<Canon> weapons = new ArrayList<>();
        for (int i = 0; i < 18; i++) {
            weapons.add(new Canon(Position.AVANT));
        }
        for (int i = 0; i < 12; i++) {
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
        for (int i = 0; i < 100; i++) {
            pannels.add(new PanneauSolaire());
        }

        List<Generateur> generators = new ArrayList<>();
        for (int i = 0; i < 100; i++) {
            generators.add(new Generateur(1000, 500));
        }
        Vaisseau ship = new Vaisseau(new Vecteur3D(0, 0, 0),
                                    propulsors,
                                    shields,
                                    weapons,
                                    scanners,
                                    consumers,
                                    pannels,
                                    generators,
                                    hyperdriveMotor,
                                    hyperdriveHandler);

        Espace space = Espace.getInstance();
        space.spawnObject(ship);
    }
}
