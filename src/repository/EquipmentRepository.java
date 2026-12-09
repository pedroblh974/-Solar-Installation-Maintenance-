package repository;

import exception.DuplicateIdException;
import exception.UnknownEquipmentException;
import java.nio.file.Path;
import java.util.ArrayList;
import model.Battery;
import model.Equipment;
import model.Inverter;
import model.Panel;
import storage.FileStorage;

public class EquipmentRepository {

    private static final String FILE_NAME = "equipment.txt";
    private final ArrayList<Equipment> equipmentList = new ArrayList<>();
    private final FileStorage storage;

    public EquipmentRepository() {
        storage = null;
    }

    public EquipmentRepository(Path dataDirectory) {
        storage = new FileStorage(dataDirectory);

        for (ArrayList<String> fields : storage.readRecords(FILE_NAME)) {
            if (fields.size() < 7) {
                throw new IllegalStateException(
                        "Invalid equipment record in " + FILE_NAME);
            }

            try {
                Equipment equipment = readEquipment(fields);

                for (Equipment e : equipmentList) {
                    if (e.getId().equals(equipment.getId())) {
                        throw new IllegalStateException(
                                "Duplicate equipment id in " + FILE_NAME
                                + ": " + equipment.getId());
                    }
                }

                equipmentList.add(equipment);

            } catch (IllegalArgumentException exception) {
                throw new IllegalStateException("Invalid equipment record in " + FILE_NAME, exception);
            }
        }
    }

    public void addEquipment(Equipment equipment) {
        if (equipment == null) {
            throw new IllegalArgumentException("Equipment cannot be null");
        }

        for (Equipment e : equipmentList) {
            if (e.getId().equals(equipment.getId())) {
                throw new DuplicateIdException(equipment.getId());
            }
        }

        equipmentList.add(equipment);

        try {
            saveChanges();
        } catch (RuntimeException exception) {
            equipmentList.remove(equipment);
            throw exception;
        }
    }

    public Equipment getEquipmentById(String id) {
        for (Equipment equipment : equipmentList) {
            if (equipment.getId().equals(id)) {
                return equipment;
            }
        }

        throw new UnknownEquipmentException(id);
    }

    public ArrayList<Equipment> getAllEquipment() {
        return equipmentList;
    }

    public void removeEquipmentById(String id) {
        Equipment equipment = getEquipmentById(id);

        int index = equipmentList.indexOf(equipment);
        equipmentList.remove(index);

        try {
            saveChanges();
        } catch (RuntimeException exception) {
            equipmentList.add(index, equipment);
            throw exception;
        }
    }

    public void saveChanges() {
        if (storage == null) {
            return;
        }

        ArrayList<ArrayList<String>> records = new ArrayList<>();

        for (Equipment equipment : equipmentList) {
            records.add(writeEquipment(equipment));
        }

        storage.writeRecords(FILE_NAME, records);
    }

    private static ArrayList<String> writeEquipment(Equipment equipment) {
        ArrayList<String> fields = new ArrayList<>();

        fields.add(equipment.getId());
        fields.add(equipment.getName());
        fields.add(equipment.getModel());
        fields.add(equipment.getInstallationId());
        fields.add(Boolean.toString(equipment.isStatus()));
        fields.add(equipment.getLastMaintenanceDate());

        if (equipment instanceof Inverter inverter) {
            fields.add("INVERTER");
            fields.add(inverter.getType());
            fields.add(Double.toString(inverter.getRatedPowerKw()));
            fields.add(Double.toString(inverter.getMaxInputVoltage()));
            fields.add(Double.toString(inverter.getMaxInputCurrent()));
            fields.add(Double.toString(inverter.getOutputVoltage()));
            fields.add(Double.toString(inverter.getEfficiency()));
            fields.add(Double.toString(inverter.getFrequencyHz()));
            fields.add(Integer.toString(inverter.getPhases()));

        } else if (equipment instanceof Panel panel) {
            fields.add("PANEL");
            fields.add(Double.toString(panel.getRatedPowerW()));
            fields.add(panel.getType());
            fields.add(Double.toString(panel.getVoltageVmp()));
            fields.add(Double.toString(panel.getCurrentImp()));
            fields.add(Double.toString(panel.getOpenCircuitVoltage()));
            fields.add(Double.toString(panel.getShortCircuitCurrent()));
            fields.add(Double.toString(panel.getEfficiency()));
            fields.add(Double.toString(panel.getTilt()));

        } else if (equipment instanceof Battery battery) {
            fields.add("BATTERY");
            fields.add(Double.toString(battery.getCapacity()));
            fields.add(Double.toString(battery.getNormalVoltage()));
            fields.add(Double.toString(battery.getMaxChargeCurrent()));
            fields.add(Double.toString(battery.getMaxDischargeCurrent()));
            fields.add(Double.toString(battery.getDepthOfDischarge()));
            fields.add(Integer.toString(battery.getCycleCount()));
            fields.add(Integer.toString(battery.getMaxCycleCount()));
            fields.add(Double.toString(battery.getStateOfHealth()));
            fields.add(Double.toString(battery.getTemperature()));

        } else {
            throw new IllegalArgumentException(
                    "Unsupported equipment class: "
                    + equipment.getClass().getName());
        }

        return fields;
    }

    private static Equipment readEquipment(ArrayList<String> fields) {
        String location = FILE_NAME;

        String id = fields.get(0);
        String name = fields.get(1);
        String model = fields.get(2);
        String installationId = fields.get(3);
        boolean status = FileStorage.parseBoolean(
                fields.get(4), "equipment status", location);
        String lastMaintenanceDate = fields.get(5);

        return switch (fields.get(6)) {

            case "INVERTER" -> {
                FileStorage.requireFieldCount(fields, 15, location);

                yield new Inverter(
                        id, name, model, installationId,
                        status, lastMaintenanceDate,
                        fields.get(7),
                        FileStorage.parseDouble(fields.get(8), "rated power", location),
                        FileStorage.parseDouble(fields.get(9), "maximum input voltage", location),
                        FileStorage.parseDouble(fields.get(10), "maximum input current", location),
                        FileStorage.parseDouble(fields.get(11), "output voltage", location),
                        FileStorage.parseDouble(fields.get(12), "efficiency", location),
                        FileStorage.parseDouble(fields.get(13), "frequency", location),
                        FileStorage.parseInt(fields.get(14), "phases", location)
                );
            }

            case "PANEL" -> {
                FileStorage.requireFieldCount(fields, 15, location);

                yield new Panel(
                        id, name, model, installationId,
                        status, lastMaintenanceDate,
                        FileStorage.parseDouble(fields.get(7), "rated power", location),
                        fields.get(8),
                        FileStorage.parseDouble(fields.get(9), "voltage at maximum power", location),
                        FileStorage.parseDouble(fields.get(10), "current at maximum power", location),
                        FileStorage.parseDouble(fields.get(11), "open circuit voltage", location),
                        FileStorage.parseDouble(fields.get(12), "short circuit current", location),
                        FileStorage.parseDouble(fields.get(13), "efficiency", location),
                        FileStorage.parseDouble(fields.get(14), "tilt", location)
                );
            }

            case "BATTERY" -> {
                FileStorage.requireFieldCount(fields, 16, location);

                yield new Battery(
                        id, name, model, installationId,
                        status, lastMaintenanceDate,
                        FileStorage.parseDouble(fields.get(7), "capacity", location),
                        FileStorage.parseDouble(fields.get(8), "normal voltage", location),
                        FileStorage.parseDouble(fields.get(9), "maximum charge current", location),
                        FileStorage.parseDouble(fields.get(10), "maximum discharge current", location),
                        FileStorage.parseDouble(fields.get(11), "depth of discharge", location),
                        FileStorage.parseInt(fields.get(12), "cycle count", location),
                        FileStorage.parseInt(fields.get(13), "maximum cycle count", location),
                        FileStorage.parseDouble(fields.get(14), "state of health", location),
                        FileStorage.parseDouble(fields.get(15), "temperature", location)
                );
            }

            default -> throw new IllegalArgumentException("Unknown equipment type: " + fields.get(6));
        };
    }
}