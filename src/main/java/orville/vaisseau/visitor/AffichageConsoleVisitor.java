package orville.vaisseau.visitor;

import orville.vaisseau.composants.armement.Canon;
import orville.vaisseau.composants.defense.Bouclier;
import orville.vaisseau.composants.deplacement.Moteur;
import orville.vaisseau.composants.deplacement.SH9;
import orville.vaisseau.composants.detection.Scanner;
import orville.vaisseau.composants.energie.Generateur;
import orville.vaisseau.composants.energie.PanneauSolaire;

public class AffichageConsoleVisitor implements ComposantVisitor {
    
    private String state(boolean active) {
        return active ? "ACTIVÉ" : "DÉSACTIVÉ";
    }

    @Override
    public void visit(Canon canon) {
        System.out.println("Canon : " + state(canon.isActive()));
    }

    @Override
    public void visit(Bouclier bouclier) {
        System.out.println("Bouclier : "
                + state(bouclier.isActive())
                + " | Puissance : " + bouclier.getPowerLevel());
    }

    @Override
    public void visit(Moteur moteur) {
        System.out.println("Moteur : "
                + state(moteur.isActive())
                + " | Puissance : " + moteur.getPowerLevel());
    }

    @Override
    public void visit(SH9 hyperdrive) {
        System.out.println("Hyperdrive : "
                + state(hyperdrive.isActive()));
    }

    @Override
    public void visit(Scanner scanner) {
        System.out.println("Scanner : "
                + state(scanner.isActive()));
    }

    @Override
    public void visit(Generateur generateur) {
        System.out.println("Générateur : "
            + state(generateur.isActive()));
    }

    @Override
    public void visit(PanneauSolaire panneau) {
        System.out.println("Panneau solaire : "
            + state(panneau.isActive()));
    }
}
