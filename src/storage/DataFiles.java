package storage;

import java.util.List;

public final class DataFiles {
    public static final String INSTALLATIONS = "installations.txt";
    public static final String EQUIPMENT = "equipment.txt";
    public static final String READINGS = "readings.txt";
    public static final String THRESHOLDS = "thresholds.txt";
    public static final String ANOMALIES = "anomalies.txt";
    public static final String INTERVENTIONS = "interventions.txt";
    public static final String RETURN_CHECKS = "return_checks.txt";

    private DataFiles() {
    }

    public static List<String> all() {
        return List.of(INSTALLATIONS, EQUIPMENT, READINGS, THRESHOLDS, ANOMALIES,
                INTERVENTIONS, RETURN_CHECKS);
    }
}