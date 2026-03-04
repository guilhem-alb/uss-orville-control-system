package orville.vaisseau.systemes.gestionnaires;

import java.util.List;

import orville.espace.Espace;
import orville.espace.ObjetSpatial;
import orville.geometry.Vecteur3D;
import orville.interfaceutilisateur.InterfaceUtilisateur;
import orville.vaisseau.composants.Position;
import orville.vaisseau.composants.armement.Canon;
import orville.vaisseau.composants.defense.Bouclier;

public class GestionnaireTir {
    List<Canon> weapons;
    List<Bouclier> shields;

    public GestionnaireTir(List<Canon> weapons, List<Bouclier> shields) {
        this.weapons = weapons;
        this.shields = shields;
    }

    /**
     * Détruit l'objet target en tirant avec un des canons si possible.
     * Si impossible renvoie false.
     */
    public boolean destroyObject(ObjetSpatial target) {
        Vecteur3D shipCoords = Espace.getInstance().getShipCoordinates();
        Vecteur3D objCoords = target.getCoordinates();
        Vecteur3D orientation = Espace.getInstance().getShipOrientation();

        Vecteur3D objDir = Vecteur3D.substract(objCoords, shipCoords);
        objDir.normalize();

        Position objectPos = Vecteur3D.dotProduct(objDir, orientation) > 0 ? Position.AVANT : Position.ARRIERE;

        for (Canon weapon : weapons) {
            if (weapon.isActive() && weapon.getPosition() == objectPos) {
                // Désactivation des boucliers pour laisser passer le tir
                for (Bouclier s : shields) {
                    if (s.getPosition() == objectPos && s.isActive()) {
                        s.toggle();
                    }
                }

                weapon.shootAt(objCoords);
                InterfaceUtilisateur.getInstance().getGUI().log("Tir sur l'objet en: " + objCoords);
                return true;
            }
        }

        return false;
    }
}
