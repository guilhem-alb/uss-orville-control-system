package orville.vaisseau.systemes.navigation;

    /**
     * Représente les différents mode de déplacements possibles du vaisseau
     * en fonction des intervalles de vitesse associés
     */
    public enum ModeDeplacement {
        PRECISION(0,    0.3), // ]0, 0.3]
        CROISIERE(0.3,  1e5), // ]0.3, 10^5]
        HYPERDRIVE(1e5, 1e8); // ]10^5, 10^8]

        private final double minSpeed;
        private final double maxSpeed;

        private ModeDeplacement(double minSpeed, double maxSpeed) {
            this.minSpeed = minSpeed;
            this.maxSpeed = maxSpeed;
        }

        public boolean contains(double speed) {
            return speed >= minSpeed && speed < maxSpeed;
        }

        public double getMinSpeed() {
            return this.minSpeed;
        } 

        public double getMaxSpeed() {
            return this.maxSpeed;
        }

        public double getRandomSpeedInInterval() {
            return Math.random() * (this.getMaxSpeed() - this.getMinSpeed()) + this.getMinSpeed();
        }

        public static ModeDeplacement modeFromSpeed(double speed) {
            for (ModeDeplacement mode : values()) {
                if (mode.contains(speed))
                    return mode;
            }
            throw new IllegalArgumentException("Vitesse invalide: " + speed);
        }
    }