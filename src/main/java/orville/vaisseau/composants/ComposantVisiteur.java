package orville.vaisseau.composants;

import orville.vaisseau.composants.armement.Canon;
import orville.vaisseau.composants.defense.Bouclier;
import orville.vaisseau.composants.deplacement.Moteur;
import orville.vaisseau.composants.deplacement.SH9;
import orville.vaisseau.composants.detection.Scanner;
import orville.vaisseau.composants.energie.Generateur;
import orville.vaisseau.composants.energie.PanneauSolaire;

public interface ComposantVisiteur {
    public void visite(Generateur composant);
    public void visite(PanneauSolaire composant);
    public void visite(Scanner composant);
    public void visite(SH9 composant);
    public void visite(Moteur composant);
    public void visite(Bouclier composant);
    public void visite(Canon composant);
}
