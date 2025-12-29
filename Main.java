public class Main {
    public static void main(String[] args) {
        Student s1 = new Student("Zhursin", 17, "Software engineering", 3.3);
        Student s2 = new Student("Madi", 17, "Computer Science", 3.3);
        s1.increaseGPA(0.2);

        Teacher t1 = new Teacher("Nurlanov Eduard", 45, "Informatics", 15);
        Institution inst = new Institution("Astana IT University", "Astana", 2019);

        inst.addPerson(s1);
        inst.addPerson(s2);
        inst.addPerson(t1);

        System.out.println(s1);
        System.out.println(s2);
        System.out.println(t1);
        System.out.println(inst);
        System.out.println();

        System.out.println("Find by name:");
        System.out.println(inst.findByName("Madi"));

        System.out.println("\nStudents with GPA > 3.4:");
        System.out.println(inst.getStudentsWithGpaAbove(3.4));

        System.out.println("\nSorted by age:");
        System.out.println(inst.sortPeopleByAge());

        if (s1.getAge() > s2.getAge()) {
            System.out.println(s1.getName() + " is older than " + s2.getName());
        } else if (s1.getAge() < s2.getAge()) {
            System.out.println(s2.getName() + " is older than " + s1.getName());
        } else {
            System.out.println("They are the same age.");
        }
    }
}
