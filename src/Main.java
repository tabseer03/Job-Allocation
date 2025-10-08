import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Candidate> candidates = Arrays.asList(
                new Candidate("Alice", 1),
                new Candidate("Bob", 2),
                new Candidate("Charlie", 3)
        );

        List<Job> jobs = Arrays.asList(
                new Job("Google", 101),
                new Job("Amazon", 102),
                new Job("Microsoft", 103)
        );

        MatchingEngine engine = new MatchingEngine(candidates, jobs);
        engine.allocate();

        for (Map.Entry<Candidate, Job> entry : engine.getMatches().entrySet()) {
            System.out.println(entry.getKey().getName() + " -> " + entry.getValue().getTitle());
        }
    }
}
