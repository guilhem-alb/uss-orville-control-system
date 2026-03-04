package orville.vaisseau;

import java.util.ArrayList;
import java.util.List;

import orville.espace.ObjetSpatial;
import orville.geometry.Vecteur3D;
import orville.interfaceutilisateur.ComposantInfoCollecteur;
import orville.interfaceutilisateur.InterfaceGraphique;
import orville.interfaceutilisateur.InterfaceUtilisateur;
import orville.vaisseau.composants.Composant;
import orville.vaisseau.composants.armement.Canon;
import orville.vaisseau.composants.defense.Bouclier;
import orville.vaisseau.composants.deplacement.IPropulseur;
import orville.vaisseau.composants.deplacement.SH9;
import orville.vaisseau.composants.detection.Scanner;
import orville.vaisseau.composants.energie.Generateur;
import orville.vaisseau.composants.energie.IConsommationEnergie;
import orville.vaisseau.composants.energie.PanneauSolaire;
import orville.vaisseau.systemes.gestionnaires.GestionnaireDeplacement;
import orville.vaisseau.systemes.gestionnaires.GestionnaireDetection;
import orville.vaisseau.systemes.gestionnaires.GestionnaireEnergie;
import orville.vaisseau.systemes.gestionnaires.GestionnaireHyperdrive;
import orville.vaisseau.systemes.gestionnaires.GestionnaireTir;
import orville.vaisseau.systemes.navigation.SystemeNavigation;

public class Vaisseau extends ObjetSpatial {
    public final double WEIGHT = 1e5;

    private final List<Composant> components;

    private  SystemeNavigation navSystem;
    private  GestionnaireDetection detector;
    private  PanneauDeControle controls;

    public Vaisseau(Vecteur3D initialPos, List<Composant> components) {
        super(initialPos, ObjetSpatial.Type.VAISSEAU);
        this.components = components;

        this.createSystems();

        //InterfaceUtilisateur.getInstance().startReading();
    }

    private void createSystems() {
        List<IPropulseur> propulsors = new ArrayList<>();
        SH9 hyperdriveMotor = null;
        List<Bouclier> shields = new ArrayList<>();
        List<Canon> weapons = new ArrayList<>();
        List<Scanner> scanners = new ArrayList<>();
        List<IConsommationEnergie> consumers = new ArrayList<>();
        List<PanneauSolaire> pannels = new ArrayList<>();
        List<Generateur> generators = new ArrayList<>();

        for (Composant c : this.components) {
            if (c instanceof IPropulseur p) {
                propulsors.add(p);
            }
            if (c instanceof IConsommationEnergie cons) {
                consumers.add(cons);
            }

            if (c instanceof SH9 h) {
                hyperdriveMotor = h;
            }
            else if (c instanceof Bouclier b) {
                shields.add(b);
            }
            else if (c instanceof Canon w) {
                weapons.add(w);
            }
            else if (c instanceof Scanner s) {
                scanners.add(s);
            }
            else if (c instanceof PanneauSolaire p) {
                pannels.add(p);
            }
            else if (c instanceof Generateur g) {
                generators.add(g);
            }
        }

        GestionnaireHyperdrive hyperdriveHandler = new GestionnaireHyperdrive(hyperdriveMotor, propulsors, shields);
        GestionnaireDeplacement mover = new GestionnaireDeplacement(this, propulsors, hyperdriveHandler);
        GestionnaireEnergie energySystem = new GestionnaireEnergie(pannels, generators, consumers);
        GestionnaireTir shooter = new GestionnaireTir(weapons, shields);


        this.navSystem = new SystemeNavigation(mover, shooter, energySystem, this);
        this.detector = new GestionnaireDetection(scanners);
        this.detector.subscribe(navSystem);

        this.controls = new PanneauDeControle(navSystem, shooter);
    }

    public void updateSystems() {
        for (Composant c: components) {
            c.update();
        }

        this.detector.updateDetection();
        System.out.println("OUI");
        this.navSystem.updateNavigation();

        InterfaceGraphique gui = InterfaceUtilisateur.getInstance().getGUI();

        ComposantInfoCollecteur visitor = new ComposantInfoCollecteur();
        visitor.visite(components);
        gui.updateComponentsDisplay(visitor.createInfoString());

        gui.updateShipPositionDisplay(this.getCoordinates());
    }

    public PanneauDeControle getControls() {
        return this.controls;
    }

    @Override
    public void setSpeed(Vecteur3D speed) {
        super.setSpeed(speed);
    }

    public Vecteur3D getOrientation() {
        Vecteur3D speedVector = this.getSpeedVector();
        if (speedVector.isNullVector()) {
            return new Vecteur3D(1, 0, 0); // toujours donner une orientation
        }
        return this.getSpeedVector().normalize();
    }
}
