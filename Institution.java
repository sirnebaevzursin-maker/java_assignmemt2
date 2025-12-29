import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Institution {
    private String name;
    private String location;
    private int foundedYear;
    private List<Person> people = new ArrayList<>();

    public Institution(String name, String location, int foundedYear) {
        this.name = name;
        this.location = location;
        this.foundedYear = foundedYear;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public int getFoundedYear() { return foundedYear; }
    public void setFoundedYear(int foundedYear) { this.foundedYear = foundedYear; }

    public void addPerson(Person person) {
        people.add(person);
    }

    public Person findByName(String name) {
        for (Person p : people) {
            if (p.getName().equalsIgnoreCase(name)) {
                return p;
            }
        }
        return null;
    }

    public List<Student> getStudentsWithGpaAbove(double gpa) {
        List<Student> result = new ArrayList<>();
        for (Person p : people) {
            if (p instanceof Student) {
                Student s = (Student) p;
                if (s.getGpa() > gpa) {
                    result.add(s);
                }
            }
        }
        return result;
    }

    public List<Person> sortPeopleByAge() {
        people.sort(Comparator.comparingInt(Person::getAge));
        return people;
    }

    @Override
    public String toString() {
        return "Institution{name='" + name + "', location='" + location +
                "', foundedYear=" + foundedYear + "}";
    }
}