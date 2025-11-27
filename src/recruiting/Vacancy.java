package recruiting;

import java.util.ArrayList;
import java.util.List;

public class Vacancy {
    private String title;
    private double minSalary;
    private double maxSalary;
    private List<String> requiredSkills;

    public Vacancy(String title, double minSalary, double maxSalary) {
        this.title = title;
        this.minSalary = minSalary;
        this.maxSalary = maxSalary;
        this.requiredSkills = new ArrayList<>();
    }

    public String getTitle() {
        return title;
    }

    public double getMinSalary() {
        return minSalary;
    }

    public double getMaxSalary() {
        return maxSalary;
    }

    public List<String> getRequiredSkills() {
        return requiredSkills;
    }

    public void addRequiredSkill(String skill) {
        if (skill != null && !skill.isBlank()) {
            requiredSkills.add(skill);
        }
    }

    // Перевірка, чи зарплата в діапазоні вакансії
    public boolean isSalaryInRange(double salary) {
        return salary >= minSalary && salary <= maxSalary;
    }

    // Перевірка, чи кандидат підходить за навичками і зарплатою
    public boolean isCandidateSuitable(Candidate candidate) {
        if (!isSalaryInRange(candidate.getDesiredSalary())) {
            return false;
        }

        for (String requiredSkill : requiredSkills) {
            if (!candidate.hasSkill(requiredSkill)) {
                return false;
            }
        }
        return true;
    }
}
