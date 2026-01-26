package orville.espace;

/**
 * Helper class
 * évite de calculer les distances entre le vaisseau et les objets spatiaux plusieurs fois 
 * (le vaisseau à par exemple un milier de scanner, si chacun doit calculer les distances
 * la charge de calcul serait beaucoup trop grande).
 * Attention la distance calculée n'est valable que pour le tick de simulation actuel.
 */
public class ObjetAvecDistance {
    public final double distance;
    public final ObjetSpatial object;
    
    public ObjetAvecDistance(double distance, ObjetSpatial objet) {
        this.distance = distance;
        this.object = objet;
    }
}