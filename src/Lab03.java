//680610842 มุกอันดา พรหมแพทย์

public class Lab03 {
    public static void main(String[] args) {
        int currentYear = 2026;

        // Example usage from the assignment
        Patient patient = new Patient(1001, "John Doe", 1978, 175.5, 78.0, "A", "123-456-7890");
        System.out.printf("Patient BMI: %.2f%n", patient.getBMI());
        System.out.println("Blood Group: " + patient.getBloodGroup());
        System.out.println("Phone Number: " + patient.getPhoneNumber());
        System.out.println();

        // Test valid patient
        System.out.println(patient.getDetails(currentYear));
        System.out.println();

        // Test invalid height, weight, blood group and phone number
        Patient invalidPt = new Patient(1002, "Joe Dohn", 1990, -160.0, -65.0, "X", "abc");
        System.out.println(invalidPt.getDetails(currentYear));
        System.out.println();

        // Test constructor without blood group and phone number
        Patient jaifoo = new Patient(1, "Jai Foofong", 2006, 3000, 2000.5);
        System.out.println(jaifoo.getDetails(currentYear));
        System.out.println();

        // Test default constructor
        Patient unknownPt = new Patient();
        System.out.println(unknownPt.getDetails(currentYear));
        System.out.println();

        // Test invalid currentYear
        System.out.println(patient.getDetails(1026));
    }
}
