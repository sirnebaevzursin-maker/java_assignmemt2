import java.util.Objects;

public class Teacher extends Person {

    private String subject;
    private int experienceYears;

    public Teacher(String name, int age, String subject, int experienceYears) {
        super(name, age); // Person-нан
        this.subject = subject;
        this.experienceYears = experienceYears;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public int getExperienceYears() {
        return experienceYears;
    }

    public void setExperienceYears(int experienceYears) {
        this.experienceYears = experienceYears;
    }

    @Override
    public String getRole() {
        return "Teacher";
    }

    @Override
    public String toString() {
        return "Teacher{name='" + name + "', age=" + age +
                ", subject='" + subject +
                "', experience=" + experienceYears + " years}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Teacher)) return false;
        Teacher teacher = (Teacher) o;
        return Objects.equals(name, teacher.name) &&
                Objects.equals(subject, teacher.subject);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, subject);
    }
}
