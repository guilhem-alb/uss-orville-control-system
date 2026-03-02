package orville.vaisseau.systemes.gestionnaires;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import orville.espace.ObjetAvecDistance;
import orville.espace.ObjetSpatial;
import orville.vaisseau.composants.detection.Scanner;

public class GestionnaireDetection {
    private final static double CRITICAL_DISTANCE_THRESHOLD = 10000;
    private final List<Scanner> scanners;

    public GestionnaireDetection(List<Scanner> scanners) {
        this.scanners = scanners;
    }

    public List<ObjetAvecDistance> detectObjects() {
        Set<ObjetAvecDistance> detectedObjects = new HashSet<>(); // Pour filtrer les doublons
        for (Scanner s : scanners) {
            ObjetAvecDistance detectedObject = s.detect();
            if (detectedObject != null)
                detectedObjects.add(detectedObject);
        }
        return new ArrayList<>(detectedObjects);
    }

    public List<ObjetSpatial> detectDangerousObjects() {
        List<ObjetSpatial> dangerousObjects = new ArrayList<>();
        List<ObjetAvecDistance> objects =  this.detectObjects();

        for (ObjetAvecDistance o : objects) {
            if(o.object.getType() == ObjetSpatial.Type.VAISSEAU || o.object.getType() == ObjetSpatial.Type.PROJECTILE)
                continue; // on ne s'intéresse pas aux objets créés ou appartenant au vaisseau
            if (o.distance < CRITICAL_DISTANCE_THRESHOLD) {
                dangerousObjects.add(o.object);
            }
        }

        return dangerousObjects;
    }
}