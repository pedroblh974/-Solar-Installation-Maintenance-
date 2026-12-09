package storage;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import model.Battery;
import model.Equipment;
import model.Inverter;
import model.Panel;
import repository.EquipmentRepository;

public final class FileEquipmentRepository extends TextFileRepository<Equipment>
        implements EquipmentRepository {
    public FileEquipmentRepository(Path directory) {
        super(directory, DataFiles.EQUIPMENT);
    }

    @Override
    protected int expectedFieldCount() {
        return 15;
    }

    @Override
    protected List<String> toFields(Equipment equipment) {
        List<String> fields = new ArrayList<>(List.of(
                equipment.getId(), equipment.getName(), equipment.getModel(),
                equipment.getInstallationId(), Boolean.toString(equipment.isOperational()),
                value(equipment.getLastMaintenanceDate())));
        switch (equipment.getEquipmentType()) {
            case "INVERTER" -> {
                Inverter inverter = (Inverter) equipment;
                fields.addAll(List.of("INVERTER", inverter.getInverterType(),
                        Double.toString(inverter.getRatedPowerKw()),
                        Double.toString(inverter.getMaxInputVoltage()),
                        Double.toString(inverter.getMaxInputCurrent()),
                        Double.toString(inverter.getOutputVoltage()),
                        Double.toString(inverter.getEfficiency()),
                        Double.toString(inverter.getFrequencyHz()),
                        Integer.toString(inverter.getPhases())));
            }
            case "PANEL" -> {
                Panel panel = (Panel) equipment;
                fields.addAll(List.of("PANEL", Double.toString(panel.getRatedPowerW()),
                        panel.getPanelType(), Double.toString(panel.getVoltageVmp()),
                        Double.toString(panel.getCurrentImp()),
                        Double.toString(panel.getOpenCircuitVoltage()),
                        Double.toString(panel.getShortCircuitCurrent()),
                        Double.toString(panel.getEfficiency()), Double.toString(panel.getTilt())));
            }
            case "BATTERY" -> {
                Battery battery = (Battery) equipment;
                fields.addAll(List.of("BATTERY", Double.toString(battery.getCapacityKwh()),
                        Double.toString(battery.getNormalVoltage()),
                        Double.toString(battery.getMaxChargeCurrent()),
                        Double.toString(battery.getMaxDischargeCurrent()),
                        Double.toString(battery.getDepthOfDischarge()),
                        Integer.toString(battery.getCycleCount()),
                        Integer.toString(battery.getMaxCycleCount()),
                        Double.toString(battery.getStateOfHealth())));
            }
            default -> throw new IllegalArgumentException("Unsupported equipment type: "
                    + equipment.getEquipmentType());
        }
        return fields;
    }

    @Override
    protected Equipment fromFields(List<String> fields, String location) {
        String type = fields.get(6);
        boolean operational = parseBooleanField(fields.get(4), "equipment operational", location);
        switch (type) {
            case "INVERTER" -> {
                return new Inverter(fields.get(0), fields.get(1), fields.get(2), fields.get(3),
                        operational, optional(fields.get(5)), fields.get(7),
                        parseDoubleField(fields.get(8), "rated power", location),
                        parseDoubleField(fields.get(9), "maximum input voltage", location),
                        parseDoubleField(fields.get(10), "maximum input current", location),
                        parseDoubleField(fields.get(11), "output voltage", location),
                        parseDoubleField(fields.get(12), "efficiency", location),
                        parseDoubleField(fields.get(13), "frequency", location),
                        parseIntField(fields.get(14), "phases", location));
            }
            case "PANEL" -> {
                return new Panel(fields.get(0), fields.get(1), fields.get(2), fields.get(3),
                        operational, optional(fields.get(5)),
                        parseDoubleField(fields.get(7), "rated power", location), fields.get(8),
                        parseDoubleField(fields.get(9), "voltage at maximum power", location),
                        parseDoubleField(fields.get(10), "current at maximum power", location),
                        parseDoubleField(fields.get(11), "open circuit voltage", location),
                        parseDoubleField(fields.get(12), "short circuit current", location),
                        parseDoubleField(fields.get(13), "efficiency", location),
                        parseDoubleField(fields.get(14), "tilt", location));
            }
            case "BATTERY" -> {
                return new Battery(fields.get(0), fields.get(1), fields.get(2), fields.get(3),
                        operational, optional(fields.get(5)),
                        parseDoubleField(fields.get(7), "battery capacity", location),
                        parseDoubleField(fields.get(8), "normal voltage", location),
                        parseDoubleField(fields.get(9), "maximum charge current", location),
                        parseDoubleField(fields.get(10), "maximum discharge current", location),
                        parseDoubleField(fields.get(11), "depth of discharge", location),
                        parseIntField(fields.get(12), "cycle count", location),
                        parseIntField(fields.get(13), "maximum cycle count", location),
                        parseDoubleField(fields.get(14), "state of health", location));
            }
            default -> throw new IllegalArgumentException("Unknown equipment type in " + location + ": " + type);
        }
    }
}
