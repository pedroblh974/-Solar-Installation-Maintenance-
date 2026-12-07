package model;

public class ReturnCheck implements Identifiable {

    private final String id;
    private final Intervention intervention;
    private final String checkDate;
    private final String checker;
    private final boolean result;
    private final Reading reading;
    private final String comment;

    public ReturnCheck(String id, Intervention intervention, String checkDate, String checker, boolean result, Reading reading, String comment) {
        this.id = DomainValidation.requireText(id, "Id");
        this.intervention = intervention;
        this.checkDate = DomainValidation.requireDate(checkDate, "check date");
        this.checker = DomainValidation.requireText(checker, "checker");
        this.result = result;
        this.reading = reading;
        this.comment = DomainValidation.requireText(comment, "comment");
    }

    @Override
    public String getId() {
        return id;
    }

    public String getinteventionId() {
        return intervention != null ? intervention.getId() : null;
    }

    public String getcheckDate() {
        return checkDate;
    }

    public String getchecker() {
        return checker;
    }

    public boolean getresult() {
        return result;
    }

    public String getnewReadingId() {
        return reading != null ? reading.getId() : null;
    }

    public String getcomment() {
        return comment;
    }

    @Override
    public String toString() {
        String r = result ? "Success" : "Fail";
        String val = reading != null ? (reading.getValue() + " " + reading.getUnit()) : "N/A";
        return "Check " + id + " [ " + checkDate + ", by : " + checker + ", result : " + r + ", value = " + val + "]  comment: " + comment;
    }
}
