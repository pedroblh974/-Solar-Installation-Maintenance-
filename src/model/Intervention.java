package model;

public class Intervention implements Identifiable {

    private final String id;
    private final String anomalyId;
    private final String technician;
    private final String startDate;
    private String endDate;
    private String type;
    private String description = "/";
    private String partsReplaced = "/";
    private String cost;

//Creates a new Intervention object.
    public Intervention(String id, String anomalyId, String technician, String startDate) {
        this.id = DomainValidation.requireText(id, "Id");
        this.anomalyId = DomainValidation.requireText(anomalyId, "anomaly id");
        this.technician = DomainValidation.requireText(technician, "technician name");
        this.startDate = DomainValidation.requireDate(startDate, "start date");
        this.endDate = "00/00/0000";
        this.description = "";
        this.partsReplaced = "";
        this.cost = "00";
    }

    @Override
//Gets the values stored in this object.
    public String getId() {
        return id;
    }

    public String getAnomalyId() {
        return anomalyId;
    }

    public String getTechnician() {
        return technician;
    }

    public String getStartDate() {
        return startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public String getType() {
        return type;
    }

    public String getDescription() {
        return description;
    }

    public String getPartsReplaced() {
        return partsReplaced;
    }

    public String getCost() {
        return cost;
    }

//Sets the values stored in this object.
    public void setReport(String type, String description, String partsReplaced,
            String cost, String endDate) {
        this.type = DomainValidation.requireText(type, "type");
        this.description = DomainValidation.requireText(description, "description");
        this.partsReplaced = DomainValidation.requireText(partsReplaced, "parts Replaced");
        this.cost = DomainValidation.requireText(cost, "cost");
        this.endDate = DomainValidation.requireDate(endDate, "end date");
    }

    public static boolean isValidType(String type) {
        if ("repair".equals(type) || "replacement".equals(type)) {
            return true;
        }
        return false;
    }

    @Override
//Checks whether two objects are equal.
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Intervention)) {
            return false;
        }
        Intervention o = (Intervention) other;
        return id != null && id.equals(o.id);
    }

    @Override
//Returns the hash code of this object.
    public int hashCode() {
        return id != null ? id.hashCode() : 0;
    }

    @Override
//Returns a text description of this object.
    public String toString() {
        return "Intervention " + id + " :\n by " + technician + "\nstart date : " + startDate + "    end date : " + endDate + "\ntype : " + type + ", parts replaced : " + partsReplaced + "\ncost : " + cost + "\ndescription : " + description;
    }

}
