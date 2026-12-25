// Name: Sackey Nana Banyin Kwamena
// Student ID: 22468065
// Question 3

public class Intern extends Employee {
    public Intern(String name, String staffId) {
        super(name, staffId, 1200); // fixed stipend
    }

    @Override
    public String getRole() {
        return "Intern";
    }
}
