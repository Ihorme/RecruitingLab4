package recruiting.tests;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

import recruiting.Candidate;
import recruiting.Vacancy;

public class VacancyTest {

    private Candidate candidate;
    private Vacancy vacancy;

    @Before
    public void setup() {
        candidate = new Candidate("Олег Розробник", "+380931112233", 5, 2500.0);
        candidate.addSkill("Java");
        candidate.addSkill("Spring");
        candidate.addSkill("SQL");

        vacancy = new Vacancy("Java Developer", 2000.0, 3000.0);
        vacancy.addRequiredSkill("Java");
        vacancy.addRequiredSkill("SQL");
    }

    @Test
    public void testSalaryInRangeTrue() {
        assertTrue(vacancy.isSalaryInRange(candidate.getDesiredSalary()));
    }

    @Test
    public void testSalaryInRangeFalse() {
        assertFalse(vacancy.isSalaryInRange(5000.0));
    }

    @Test
    public void testCandidateSuitableTrue() {
        assertTrue(vacancy.isCandidateSuitable(candidate));
    }

    @Test
    public void testCandidateSuitableFalseBySkill() {
        Candidate candidate2 = new Candidate("Тест Кандидат", "+380991234567", 2, 2200.0);
        candidate2.addSkill("Java"); // НЕ додаємо SQL, тому він не підійде
        assertFalse(vacancy.isCandidateSuitable(candidate2));
    }
}
