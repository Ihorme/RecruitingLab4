package recruiting;

import java.util.ArrayList;
import java.util.List;

public class Candidate {
    private String fullName;
    private String phone;
    private int experienceYears;
    private double desiredSalary;
    private List<String> skills;

    public Candidate(String fullName, String phone, int experienceYears, double desiredSalary) {
        this.fullName = fullName;
        this.phone = phone;
        this.experienceYears = experienceYears;
        this.desiredSalary = desiredSalary;
        this.skills = new ArrayList<>();
    }

    // --- ГЕТЕРИ ---
    public String getFullName() {
        return fullName;
    }

    public String getPhone() {
        return phone;
    }

    public int getExperienceYears() {
        return experienceYears;
    }

    public double getDesiredSalary() {
        return desiredSalary;
    }

    public List<String> getSkills() {
        return skills;
    }

    // --- МЕТОДИ ЛОГІКИ ---
    public void addSkill(String skill) {
        if (skill != null && !skill.isBlank()) {
            skills.add(skill);
        }
    }

    public boolean hasSkill(String skill) {
        return skills.contains(skill);
    }

    // ЦЕ БУДЕ ВИКОРИСТАНО ДЛЯ IndexOutOfBoundsException
    public String getSkillByIndex(int index) {
        return skills.get(index); // якщо index неправильний -> IndexOutOfBoundsException
    }
}
