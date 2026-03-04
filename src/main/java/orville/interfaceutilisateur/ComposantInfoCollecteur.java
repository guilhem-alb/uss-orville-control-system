package orville.interfaceutilisateur;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

import orville.vaisseau.composants.Composant;
import orville.vaisseau.composants.ComposantVisiteur;
import orville.vaisseau.composants.armement.Canon;
import orville.vaisseau.composants.defense.Bouclier;
import orville.vaisseau.composants.deplacement.Moteur;
import orville.vaisseau.composants.deplacement.SH9;
import orville.vaisseau.composants.detection.Scanner;
import orville.vaisseau.composants.energie.Generateur;
import orville.vaisseau.composants.energie.PanneauSolaire;

public class ComposantInfoCollecteur implements ComposantVisiteur {
    private final Map<Composant.State, Integer> generateurInfos = 
        new EnumMap<>(Composant.State.class);
    private final Map<Composant.State, Integer> panneauInfos = 
        new EnumMap<>(Composant.State.class);
    private final Map<Composant.State, Integer> scannerInfos = 
        new EnumMap<>(Composant.State.class);
    private final Map<Composant.State, Integer> hyperdriveInfos = 
        new EnumMap<>(Composant.State.class);
    private final Map<Composant.State, Integer> canonInfos = 
        new EnumMap<>(Composant.State.class);

    private final Map<Composant.State, Integer> moteurInfos = 
        new EnumMap<>(Composant.State.class);
    private int moteurTotalPower = 0;

    private final Map<Composant.State, Integer> bouclierInfos = 
        new EnumMap<>(Composant.State.class);
    private int bouclierTotalPower = 0;

    public ComposantInfoCollecteur() {}

    @Override
    public void visite(Generateur composant) {
        generateurInfos.merge(composant.getState(), 1, Integer::sum);
    }

    @Override
    public void visite(PanneauSolaire composant) {
        panneauInfos.merge(composant.getState(), 1, Integer::sum);
    }

    @Override
    public void visite(Scanner composant) {
        scannerInfos.merge(composant.getState(), 1, Integer::sum);
    }

    @Override
    public void visite(SH9 composant) {
        hyperdriveInfos.merge(composant.getState(), 1, Integer::sum);
    }

    @Override
    public void visite(Moteur composant) {
        moteurInfos.merge(composant.getState(), 1, Integer::sum);

        this.moteurTotalPower += composant.getPowerLevel();
    }

    @Override
    public void visite(Bouclier composant) {
        bouclierInfos.merge(composant.getState(), 1, Integer::sum);

        this.bouclierTotalPower += composant.getPowerLevel();
    }

    @Override
    public void visite(Canon composant) {
        canonInfos.merge(composant.getState(), 1, Integer::sum);
    }

    public void visite(List<Composant> composants) {
        for (Composant c : composants) {
            c.accept(this);
        }
    }

    /**
     * Produit une chaine de caracteres prete a etre affiche
     * contenant toutes les informations collectes jusqu'a present
     */
    public String createInfoString() {
        StringBuilder sb = new StringBuilder();

        sb.append("---------------- Etat des composants ------------------\n");

        sb.append("Generateurs: ").append(generateurInfos.toString()).append("\n");
        sb.append("Panneaux solaires: ").append(panneauInfos.toString()).append("\n");
        sb.append("Scanners: ").append(scannerInfos.toString()).append("\n");
        sb.append("Systemes hyperdrive: ").append(hyperdriveInfos.toString()).append("\n");
        sb.append("Canons: ").append(canonInfos.toString()).append("\n");

        sb.append("Moteurs: ").append(moteurInfos.toString());
        sb.append("\n   Puissance totale: ").append(moteurTotalPower).append("\n");

        sb.append("Boucliers: ").append(bouclierInfos.toString());
        sb.append("\n   Puissance totale: ").append(bouclierTotalPower).append("\n");

        sb.append("-------------------------------------------------------");

        return sb.toString();
    }
}
