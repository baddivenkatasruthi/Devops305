import java.util.List;

public class QuizManager {
    private List<User> users;
    private List<Result> results;
    private List<Question> questions;

    public QuizManager() {
        users = DataStore.loadUsers();
        results = DataStore.loadResults();
        questions = DataStore.loadQuestions();
    }

    public boolean registerUser(String username, String password) {
        for (User u : users) {
            if (u.getUsername().equals(username)) {
                return false;
            }
        }
        User newUser = new User(username, password);
        users.add(newUser);
        DataStore.saveUsers(users);
        return true;
    }

    public boolean validateLogin(String username, String password) {
        for (User u : users) {
            if (u.getUsername().equals(username) && u.getPassword().equals(password)) {
                return true;
            }
        }
        return false;
    }

    public User getUser(String username) {
        for (User u : users) {
            if (u.getUsername().equals(username)) {
                return u;
            }
        }
        return null;
    }

    public List<User> getAllUsers() {
        return new java.util.ArrayList<>(users);
    }

    public List<Question> getQuestions() {
        return questions;
    }

    public List<Question> getQuestionsByConcept(String concept) {
        List<Question> filtered = new java.util.ArrayList<>();
        for (Question q : questions) {
            if (q.getConcept().equals(concept)) {
                filtered.add(q);
            }
        }
        return filtered;
    }

    public void saveResult(Result result) {
        results.add(result);
        DataStore.saveResults(results);
        User u = getUser(result.getUsername());
        if (u != null) {
            u.addScore(result.getScore());
            DataStore.saveUsers(users);
        }
    }

    public List<Result> getResultsByUser(String username) {
        List<Result> userResults = new java.util.ArrayList<>();
        for (Result r : results) {
            if (r.getUsername().equals(username)) {
                userResults.add(r);
            }
        }
        return userResults;
    }
}
