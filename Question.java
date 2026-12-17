import java.util.List;

public class Question {
    private String id;
    private String text;
    private List<String> options;
    private int correctIndex;
    private String concept;

    public Question(String id, String text, List<String> options, int correctIndex, String concept) {
        this.id = id;
        this.text = text;
        this.options = options;
        this.correctIndex = correctIndex;
        this.concept = concept;
    }

    public String getId() {
        return id;
    }

    public String getText() {
        return text;
    }

    public List<String> getOptions() {
        return options;
    }

    public int getCorrectIndex() {
        return correctIndex;
    }

    public String getConcept() {
        return concept;
    }
}
