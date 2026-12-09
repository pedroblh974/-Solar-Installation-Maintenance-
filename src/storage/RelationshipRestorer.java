package storage;

import java.util.Optional;

import exception.StorageException;
import model.Anomaly;
import model.Equipment;
import model.Installation;
import model.Intervention;
import model.Reading;
import model.ReturnCheck;
import model.Threshold;
import repository.RepositoryBundle;

public final class RelationshipRestorer {
    private RelationshipRestorer() {
    }

    public static void restore(RepositoryBundle bundle) {
        for (Equipment equipment : bundle.getEquipment().findAll()) {
            Installation installation = require(
                    bundle.getInstallations().findById(equipment.getInstallationId()),
                    "installation", equipment.getInstallationId(), "equipment " + equipment.getId());
            equipment.linkInstallation(installation);
        }

        for (Threshold threshold : bundle.getThresholds().findAll()) {
            Equipment equipment = require(bundle.getEquipment().findById(threshold.getEquipmentId()),
                    "equipment", threshold.getEquipmentId(), "threshold " + threshold.getId());
            threshold.linkEquipment(equipment);
        }

        for (Reading reading : bundle.getReadings().findAll()) {
            Equipment equipment = require(bundle.getEquipment().findById(reading.getEquipmentId()),
                    "equipment", reading.getEquipmentId(), "reading " + reading.getId());
            reading.linkEquipment(equipment);
        }

        for (Anomaly anomaly : bundle.getAnomalies().findAll()) {
            Equipment equipment = require(bundle.getEquipment().findById(anomaly.getEquipmentId()),
                    "equipment", anomaly.getEquipmentId(), "anomaly " + anomaly.getId());
            Reading reading = require(bundle.getReadings().findById(anomaly.getReadingId()),
                    "reading", anomaly.getReadingId(), "anomaly " + anomaly.getId());
            Threshold threshold = require(bundle.getThresholds().findById(anomaly.getThresholdId()),
                    "threshold", anomaly.getThresholdId(), "anomaly " + anomaly.getId());
            anomaly.linkReferences(equipment, reading, threshold);
        }

        for (Intervention intervention : bundle.getInterventions().findAll()) {
            Anomaly anomaly = require(bundle.getAnomalies().findById(intervention.getAnomalyId()),
                    "anomaly", intervention.getAnomalyId(), "intervention " + intervention.getId());
            intervention.linkAnomaly(anomaly);
        }

        for (ReturnCheck check : bundle.getReturnChecks().findAll()) {
            Intervention intervention = require(
                    bundle.getInterventions().findById(check.getInterventionId()),
                    "intervention", check.getInterventionId(), "return check " + check.getId());
            check.linkIntervention(intervention);
        }

        for (Intervention intervention : bundle.getInterventions().findAll()) {
            String checkId = intervention.getReturnCheckId();
            if (checkId != null) {
                ReturnCheck check = require(bundle.getReturnChecks().findById(checkId),
                        "return check", checkId, "intervention " + intervention.getId());
                intervention.linkReturnCheck(check);
            }
            if (intervention.isClosed()) {
                if (!intervention.hasWorkReport()) {
                    throw new StorageException("Closed intervention " + intervention.getId()
                            + " has no work report");
                }
                if (!intervention.hasSuccessfulReturnCheck()) {
                    throw new StorageException("Closed intervention " + intervention.getId()
                            + " has no successful return check");
                }
                if (intervention.getAnomaly().isActive()) {
                    throw new StorageException("Closed intervention " + intervention.getId()
                            + " references active anomaly " + intervention.getAnomalyId());
                }
            }
        }
    }

    private static <T> T require(Optional<T> value, String type, String id, String owner) {
        return value.orElseThrow(() -> new StorageException(
                "Missing " + type + " reference '" + id + "' in " + owner));
    }
}
