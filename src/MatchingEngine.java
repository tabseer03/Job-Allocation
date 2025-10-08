import java.util.*;

public class MatchingEngine {
    private List<Candidate> candidates;
    private List<Job> jobs;
    private Map<Candidate, Job> matches;

    public MatchingEngine(List<Candidate> candidates, List<Job> jobs) {
        this.candidates = candidates;
        this.jobs = jobs;
        this.matches = new HashMap<>();
    }

    public void allocate() {
        // Simple round-robin allocation (placeholder for Gale–Shapley)
        for (int i = 0; i < candidates.size() && i < jobs.size(); i++) {
            matches.put(candidates.get(i), jobs.get(i));
        }
    }

    public Map<Candidate, Job> getMatches() {
        return matches;
    }
}
