package model;

public class ReturnCheck implements Identifiable {

    private final String id;
    private final String interventionId;
    private final String checkDate;
    private final String checker;
    private final boolean result;
    private final String readingId;
    private final String comment;

//Creates a new ReturnCheck object.
    public ReturnCheck(String id, String interventionId, String checkDate, String checker, boolean result, String readingId, String comment) {
        this.id = DomainValidation.requireText(id, "Id");
        this.interventionId = DomainValidation.requireText(interventionId, "Intervention Id");
        this.checkDate = DomainValidation.requireDate(checkDate, "check date");
        this.checker = DomainValidation.requireText(checker, "checker");
        this.result = result;
        this.readingId = DomainValidation.requireText(readingId, "reading Id");
        this.comment = DomainValidation.requireText(comment, "comment");
    }

    @Override
//Gets the values stored in this object.
    public String getId() {
        return id;
    }

    public String getinteventionId() {
        return interventionId;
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
        return readingId;
    }

    public String getcomment() {
        return comment;
    }

    @Override
//Returns a text description of this object.
    public String toString() {
        String r;
        if (result) {
            r = "success";
        } else {
            r = "fail";
        }
        return "Check " + id + " [ " + checkDate + ", by : " + checker + ", result : " + r + " ]  comment: " + comment;
    }
}
