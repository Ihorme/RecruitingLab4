package recruiting;

import java.util.ArrayList;
import java.util.List;

public class Recruiter {
    private String name;
    private List<Candidate> assignedCandidates;

    public Recruiter(String name) {
        this.name = name;
        this.assignedCandidates = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public List<Candidate> getAssignedCandidates() {
        return assignedCandidates;
    }

    // Призначити кандидата на вакансію (спрощено – просто додати до списку)
    public void assignCandidate(Candidate candidate) {
        if (candidate != null) {
            assignedCandidates.add(candidate);
        }
    }

    public int getAssignedCount() {
        return assignedCandidates.size();
    }
}
