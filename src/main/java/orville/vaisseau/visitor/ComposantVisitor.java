package orville.vaisseau.visitor;

import orville.vaisseau.composants.armement.Canon;
import orville.vaisseau.composants.defense.Bouclier;
import orville.vaisseau.composants.deplacement.Moteur;
import orville.vaisseau.composants.deplacement.SH9;
import orville.vaisseau.composants.detection.Scanner;
import orville.vaisseau.composants.energie.Generateur;
import orville.vaisseau.composants.energie.PanneauSolaire;

public interface ComposantVisitor {
    void visit(Canon canon);
    void visit(Bouclier bouclier);
    void visit(Moteur moteur);
    void visit(SH9 sh9);
    void visit(Generateur generateur);
    void visit(PanneauSolaire pannel);
    void visit(Scanner scanner);


}
