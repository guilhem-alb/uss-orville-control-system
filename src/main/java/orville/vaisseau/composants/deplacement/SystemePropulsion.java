package orville.vaisseau.composants.deplacement;

import java.util.ArrayList;
import java.util.List;

import orville.vaisseau.composants.Composant;

public class SystemePropulsion {

    private List<IPropulseur> propulseurs;

    // Constructeur privé appelé par le Builder
    private SystemePropulsion(Builder builder) {
        this.propulseurs = builder.propulseurs;
    }

    public List<IPropulseur> getPropulseurs() {
        return propulseurs;
    }

    // ===== BUILDER =====
    public static class Builder {

        private final List<Composant> componentsList;
        private List<IPropulseur> propulseurs;

        /**
         * 
         * @param componentsList la liste contenant tous les composants du vaisseau
         *  dans laquelle le builder ajoutera ces propres composants
         */
        public Builder(List<Composant> componentsList) {
            this.componentsList = componentsList;
            propulseurs = new ArrayList<>();
        }

        public Builder addMIE3() {
            Moteur m = MoteurFactory.creerMoteur("MIE3");
            componentsList.add(m);
            propulseurs.add(m);

            return this;
        }

        public Builder addMA4(int nb) {
            for (int i = 0; i < nb; i++) {
                Moteur m = MoteurFactory.creerMoteur("MA4");
                componentsList.add((Composant) m);
                propulseurs.add((IPropulseur) m);
            }
            return this;
        }

        public Builder addMA8(int nb) {
            for (int i = 0; i < nb; i++) {
                Moteur m = MoteurFactory.creerMoteur("MA8");
                componentsList.add((Composant) m);
                propulseurs.add((IPropulseur) m);
            }
            return this;
        }

        public Builder addMA22(int nb) {
            for (int i = 0; i < nb; i++) {
                Moteur m = MoteurFactory.creerMoteur("MA22");
                componentsList.add((Composant) m);
                propulseurs.add((IPropulseur) m);
            }
            return this;
        }

        public Builder addHyperdrive() {
            SH9 m = new SH9();
            propulseurs.add(m);
            componentsList.add(m);
            return this;
        }

        public SystemePropulsion build() {
            return new SystemePropulsion(this);
        }
    }
}
