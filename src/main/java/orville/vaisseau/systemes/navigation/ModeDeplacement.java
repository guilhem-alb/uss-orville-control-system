package orville.vaisseau.systemes.navigation;

    public enum ModeDeplacement {
        PRECISION(0, 0.3), // ]0, 0.3]
        CROISIERE(0.3, 10000), // ]0.3, 10^5]
        HYPERDRIVE(10000, Double.MAX_VALUE); // ]10^5, 10^8]

        private final double minSpeed;
        private final double maxSpeed;

        private ModeDeplacement(double minSpeed, double maxSpeed) {
            this.minSpeed = minSpeed;
            this.maxSpeed = maxSpeed;
        }

        private boolean contains(double speed) {
            return speed >= minSpeed && speed < maxSpeed;
        }

        public double getMinSpeed() {
            return this.minSpeed;
        } 

        public double getMaxSpeed() {
            return this.maxSpeed;
        }

        public static ModeDeplacement modeFromSpeed(double speed) {
            for (ModeDeplacement mode : values()) {
                if (mode.contains(speed))
                    return mode;
            }
            throw new IllegalArgumentException("Vitesse invalide: " + speed);
        }
    }