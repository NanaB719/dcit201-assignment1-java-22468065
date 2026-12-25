// Name: Sackey Nana Banyin Kwamena
// Student ID: 22468065
// Question 3

public class HourlyEmployee extends Employee {
    private double hourlyRate;
    private double hoursWorked;

    public HourlyEmployee(String name, String staffId, double hourlyRate, double hoursWorked) {
        super(name, staffId, 0); // hourly workers have no monthly salary
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double getHoursWorked() {
        return hoursWorked;
    }

    @Override
    public double calculatePay() {
        if (hoursWorked <= 160) {
            return hoursWorked * hourlyRate;
        }
        double extraHours = hoursWorked - 160;
        return 160 * hourlyRate + extraHours * hourlyRate * 1.5;
    }

    @Override
    public String getRole() {
        return "Hourly";
    }
}