    package orville.vaisseau.systemes.gestionnaires;

    import java.util.List;

    import orville.espace.Espace;
    import orville.espace.ObjetSpatial;
    import orville.geometry.Vecteur3D;
    import orville.vaisseau.systemes.navigation.ModeDeplacement;
    import orville.vaisseau.systemes.navigation.Triplet;
    
    /** Classe utilisée pour déléguer la gestion des obstacles */
    public class GestionnaireCollision {
        private final GestionnaireTir shooter;
        private final GestionnaireDeplacement mover;

        private final static double DODGE_SPEED = ModeDeplacement.CROISIERE.getMaxSpeed(); // vitesse max en moteur auxiliaire
        private final static double DODGE_TIME = 1.0;
        
        public GestionnaireCollision(GestionnaireTir shooter, GestionnaireDeplacement mover) {
            this.shooter = shooter;
            this.mover = mover;
        }

        private void destroy(ObjetSpatial o) {
            shooter.destroyObject(o);
        }

        private void dodge(ObjetSpatial o) {
            Vecteur3D shipPos = Espace.getInstance().getShipCoordinates();
            Vecteur3D objectDirection = Vecteur3D.substract(o.getCoordinates(), shipPos);
            Vecteur3D dodgeDirection = new Vecteur3D(0, 1, 0); // choisi arbitrairement

            dodgeDirection = Vecteur3D.crossProduct(objectDirection, dodgeDirection).normalize();
            dodgeDirection.scale(DODGE_SPEED).scale(DODGE_TIME).translate(shipPos);
            mover.applyPlan(new Triplet(DODGE_SPEED, dodgeDirection, DODGE_TIME));
        }

        public void handleCollisions(List<ObjetSpatial> dangerousObjects) {
            // Stratégie simple détruire tous les objets sauf 1 et éviter le dernier
            for (ObjetSpatial o : dangerousObjects) {
                if (o != dangerousObjects.getLast()) {
                    destroy(o);
                }
                else {
                    dodge(o);
                }
            }
        }
    }