package model;

public class Intervention implements Identifiable {

    private final String id;
    private final Anomaly anomaly;
    private final String technician;
    private final String startDate;
    private String endDate;
    private String type;
    private String description = "/";
    private String partsReplaced = "/";
    private String cost;

    public Intervention(String id, Anomaly anomaly, String technician, String startDate) {
        this.id = id;
        this.anomaly = anomaly;
        this.technician = technician;
        this.startDate = startDate;
        this.endDate = "00/00/0000";
        this.description = "";
        this.partsReplaced = "";
        this.cost = "00";
    }

    @Override
    public String getId() { return id; }
    public String getAnomalyId() { return anomaly != null ? anomaly.getId() : null; }
    public String getTechnician() { return technician; }
    public String getStartDate() { return startDate; }
    public String getEndDate() { return endDate; }
    public String getType() { return type; }
    public String getDescription() { return description; }
    public String getPartsReplaced() { return partsReplaced; }
    public String getCost() { return cost; }

    public void setReport(String type, String description, String partsReplaced,
                          String cost, String endDate) {
        this.type = type;
        this.description = description;
        this.partsReplaced = partsReplaced;
        this.cost = cost;
        this.endDate = endDate;
    }

    public static boolean isValidType(String type) {
        return "repair".equals(type) || "replacement".equals(type);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof Intervention)) return false;
        Intervention o = (Intervention) other;
        return id != null && id.equals(o.id);
    }

    @Override
    public int hashCode() {
        return id != null ? id.hashCode() : 0;
    }

    @Override
    public String toString() {
        return "Intervention " + id + " :\n by " + technician + "\nstart date : " + startDate + "    end date : " + endDate + "\ntype : " + type + ", parts replaced : " + partsReplaced + "\ncost : " + cost + "\ndescription : " + description;
    }

}