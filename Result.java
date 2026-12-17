import java.util.Date;

public class Result {
    private String username;
    private String concept;
    private int score;
    private int totalQuestions;
    private Date date;

    public Result(String username, String concept, int score, int totalQuestions) {
        this.username = username; this.concept = concept; this.score = score; this.totalQuestions = totalQuestions; this.date = new Date();
    }

    public String getUsername(){ return username; }
    public String getConcept(){ return concept; }
    public int getScore(){ return score; }
    public int getTotalQuestions(){ return totalQuestions; }
    public Date getDate(){ return date; }
    public void setDate(Date d) { this.date = d; }
    public double getAccuracy(){ if(totalQuestions==0) return 0; return (score*100.0)/totalQuestions; }
}
