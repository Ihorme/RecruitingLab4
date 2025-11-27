package recruiting.tests;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

import recruiting.Candidate;
import recruiting.Recruiter;

public class RecruiterTest {

    private Recruiter recruiter;
    private Candidate candidate1;
    private Candidate candidate2;

    @Before
    public void setup() {
        recruiter = new Recruiter("Ольга Рекрутер");
        candidate1 = new Candidate("Кандидат 1", "+380501111111", 1, 1000.0);
        candidate2 = new Candidate("Кандидат 2", "+380502222222", 2, 1500.0);
    }

    @Test
    public void testAssignOneCandidate() {
        recruiter.assignCandidate(candidate1);
        assertEquals(1, recruiter.getAssignedCount());
    }

    @Test
    public void testAssignTwoCandidates() {
        recruiter.assignCandidate(candidate1);
        recruiter.assignCandidate(candidate2);
        assertEquals(2, recruiter.getAssignedCount());
    }
}
