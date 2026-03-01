package orville.vaisseau.systemes.gestionnaires;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import orville.espace.ObjetAvecDistance;
import orville.vaisseau.composants.detection.S00;
import orville.vaisseau.composants.detection.Scanner;

public class GestionnaireDetection {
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
    public boolean objetDangereuxProche() {
        for (Scanner s : scanners) {   
            if (s instanceof S00) {  
                ObjetAvecDistance obj = s.detect();
                if (obj != null) {
                    return true;
                }
            }
        }
        return false;
    }
}