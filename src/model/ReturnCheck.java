package model;
public class ReturnCheck implements Identifiable{
    private final String id;
    private final Intervention intervention;
    private final String checkDate;
    private final String checker;
    private final boolean result;
    private final Reading reading;
    private final String comment;

    public ReturnCheck(String id, Intervention intervention, String checkDate, String checker, boolean result, Reading reading, String comment) {
        this.id = id;
        this.intervention = intervention;
        this.checkDate = checkDate;
        this.checker = checker;
        this.result = result;
        this.reading = reading;
        this.comment = comment;
    }
    @Override
    public String getId() {return id;}
    public String getinteventionId() {return intervention.getId();}
    public String getcheckDate() {return checkDate;}
    public String getchecker() {return checker;}
    public boolean getresult() {return result;}
    public String getnewReadingId() {return reading.getId();}
    public String getcomment() {return comment;}
    

    @Override
    public String toString() {
        String r;
        if(result){
            r = "Success";
        }else{
            r = "Fail";
        }
        return "Check " + id + " [ " + checkDate + ", by : " + checker + ", result : " + r + ", value = " + ((String) (reading.getValue())) + " "
                + ((String) (reading.getUnit())) + "]  comment: " + comment;
    }
}
