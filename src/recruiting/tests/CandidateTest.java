package recruiting.tests;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;

import recruiting.Candidate;

public class CandidateTest {

    private static String commonPhone;
    private Candidate candidate;

    // ОБОВ'ЯЗКОВИЙ ЗАВДЯКИ Z = 1  -> @BeforeClass
    @BeforeClass
    public static void setupBeforeClass() {
        System.out.println("=== START Candidate tests ===");
        commonPhone = "+380501234567";
    }

    @Before
    public void setup() {
        candidate = new Candidate("Ігор Стадников", commonPhone, 3, 2000.0);
        candidate.addSkill("Java");
        candidate.addSkill("SQL");
    }

    // ОБОВ'ЯЗКОВИЙ assertEquals (Y = 1)
    @Test
    public void testDesiredSalaryEquals() {
        double expectedSalary = 2000.0;
        double actualSalary = candidate.getDesiredSalary();
        assertEquals(expectedSalary, actualSalary, 0.0001);
    }

    @Test
    public void testAddSkill() {
        candidate.addSkill("C#");
        assertTrue(candidate.hasSkill("C#"));
    }

    // ОБОВ'ЯЗКОВИЙ IndexOutOfBoundsException (X = 3)
    @Test(expected = IndexOutOfBoundsException.class)
    public void testGetSkillByIndexThrowsException() {
        // У нас лише 2–3 навички, тож індекс 10 точно некоректний
        candidate.getSkillByIndex(10);
    }
}
