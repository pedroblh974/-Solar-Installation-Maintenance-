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

        boolean hasNameField = fields.size() > 5 && isEquipmentType(fields.get(5));
        boolean legacyFormat = !hasNameField && fields.size() > 4 && isEquipmentType(fields.get(4));

        String id = fields.get(0);
        String name;
        String installationId;
        boolean status;
        String lastMaintenanceDate;
        String type;
        int offset;

        if (hasNameField) {
            name = fields.get(1);
            installationId = fields.get(2);
            status = FileStorage.parseBoolean(fields.get(3), "equipment status", location);
            lastMaintenanceDate = fields.get(4);
            type = fields.get(5);
            offset = 6;
        } else if (legacyFormat) {
            name = id;
            installationId = fields.get(1);
            status = FileStorage.parseBoolean(fields.get(2), "equipment status", location);
            lastMaintenanceDate = fields.get(3);
            type = fields.get(4);
            offset = 5;
        } else {
            throw new IllegalStateException("Invalid equipment record format in " + FILE_NAME);
        }

        return switch (type) {
            case "INVERTER" -> {
                if (fields.size() == offset + 7) {
                    yield new Inverter(id, name, installationId, status, lastMaintenanceDate,
                            fields.get(offset),
                            FileStorage.parseDouble(fields.get(offset + 1), "rated power", location),
                            FileStorage.parseDouble(fields.get(offset + 2), "maximum input voltage", location),
                            FileStorage.parseDouble(fields.get(offset + 3), "maximum input current", location),
                            FileStorage.parseDouble(fields.get(offset + 4), "output voltage", location),
                            FileStorage.parseDouble(fields.get(offset + 5), "efficiency", location),
                            FileStorage.parseDouble(fields.get(offset + 6), "frequency", location));
                }
                FileStorage.requireFieldCount(fields, offset + 8, location);
                yield new Inverter(id, name, installationId, status, lastMaintenanceDate,
                        fields.get(offset),
                        FileStorage.parseDouble(fields.get(offset + 1), "rated power", location),
                        FileStorage.parseDouble(fields.get(offset + 2), "maximum input voltage", location),
                        FileStorage.parseDouble(fields.get(offset + 3), "maximum input current", location),
                        FileStorage.parseDouble(fields.get(offset + 4), "output voltage", location),
                        FileStorage.parseDouble(fields.get(offset + 5), "efficiency", location),
                        FileStorage.parseDouble(fields.get(offset + 6), "frequency", location),
                        FileStorage.parseInt(fields.get(offset + 7), "phases", location));
            }

            case "PANEL" -> {
                FileStorage.requireFieldCount(fields, offset + 8, location);
                yield new Panel(id, name, installationId, status, lastMaintenanceDate,
                        FileStorage.parseDouble(fields.get(offset), "rated power", location),
                        fields.get(offset + 1),
                        FileStorage.parseDouble(fields.get(offset + 2), "voltage at maximum power", location),
                        FileStorage.parseDouble(fields.get(offset + 3), "current at maximum power", location),
                        FileStorage.parseDouble(fields.get(offset + 4), "open circuit voltage", location),
                        FileStorage.parseDouble(fields.get(offset + 5), "short circuit current", location),
                        FileStorage.parseDouble(fields.get(offset + 6), "efficiency", location),
                        FileStorage.parseDouble(fields.get(offset + 7), "tilt", location));
            }

            case "BATTERY" -> {
                FileStorage.requireFieldCount(fields, offset + 9, location);
                yield new Battery(id, name, installationId, status, lastMaintenanceDate,
                        FileStorage.parseDouble(fields.get(offset), "capacity", location),
                        FileStorage.parseDouble(fields.get(offset + 1), "normal voltage", location),
                        FileStorage.parseDouble(fields.get(offset + 2), "maximum charge current", location),
                        FileStorage.parseDouble(fields.get(offset + 3), "maximum discharge current", location),
                        FileStorage.parseDouble(fields.get(offset + 4), "depth of discharge", location),
                        FileStorage.parseInt(fields.get(offset + 5), "cycle count", location),
                        FileStorage.parseInt(fields.get(offset + 6), "maximum cycle count", location),
                        FileStorage.parseDouble(fields.get(offset + 7), "state of health", location),
                        FileStorage.parseDouble(fields.get(offset + 8), "temperature", location));
            }

            default -> throw new IllegalArgumentException("Unknown equipment type: " + type);
        };
    }

    private static boolean isEquipmentType(String value) {
        return "INVERTER".equals(value) || "PANEL".equals(value) || "BATTERY".equals(value);
    }
}