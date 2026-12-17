//680610842 มุกอันดา พรหมแพทย์

public class Patient {
    private int id;             // patient's ID
    private String name;        // patient's full name
    private int birthYear;      // patient's year of birth (CE)
    private double height;      // patient's height in centimeters
    private double weight;      // patient's weight in kilograms
    private String bloodGroup;  // patient's blood group (A, B, AB, O with optional +/-)
    private String phoneNumber; // patient's phone number (e.g. 123-456-7890)

    // Main constructor: every other constructor chains to this one
    public Patient(int id, String name, int birthYear, double height, double weight,
                   String bloodGroup, String phoneNumber) {
        this.id = id;
        this.name = name;

        if (birthYear <= 2026) // This year is 2026
            this.birthYear = birthYear;
        else
            this.birthYear = 2000; // assume that default birth year is 2000

        if (height >= 30 && height <= 300) // valid height range 30-300 cm
            this.height = height;
        else
            this.height = 160; // average Thai height

        if (weight >= 0.5 && weight <= 500) // valid weight range 0.5-500 kg
            this.weight = weight;
        else
            this.weight = 60; // average Thai weight

        if (isValidBloodGroup(bloodGroup))
            this.bloodGroup = bloodGroup.trim().toUpperCase();
        else
            this.bloodGroup = "Unknown";

        if (isValidPhoneNumber(phoneNumber))
            this.phoneNumber = phoneNumber.trim();
        else
            this.phoneNumber = "Unknown";
    }

    // Constructor without blood group and phone number (chains to main constructor)
    public Patient(int id, String name, int birthYear, double height, double weight) {
        this(id, name, birthYear, height, weight, "Unknown", "Unknown");
    }

    // Default constructor: id = 999, name = "Unknown", yob = 2026, default height and weight
    public Patient() {
        this(999, "Unknown", 2026, 160, 60);
    }

    // Blood group must be A, B, AB or O, optionally followed by + or -
    private boolean isValidBloodGroup(String bloodGroup) {
        if (bloodGroup == null)
            return false;
        return bloodGroup.trim().toUpperCase().matches("(A|B|AB|O)[+-]?");
    }

    // Phone number may contain digits and dashes, with 9-10 digits in total
    private boolean isValidPhoneNumber(String phoneNumber) {
        if (phoneNumber == null || !phoneNumber.trim().matches("[0-9-]+"))
            return false;
        int digitCount = phoneNumber.replace("-", "").trim().length();
        return digitCount >= 9 && digitCount <= 10;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getBirthYear() {
        return birthYear;
    }

    public double getHeight() {
        return height;
    }

    public double getWeight() {
        return weight;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public int getAge(int currentYear) {
        // verify currentYear
        if (currentYear > 2000) // assumption is that the system is used after 2000
            return currentYear - birthYear;
        else
            return -1; // invalid current year
    }

    // BMI = weight (kg) / (height (m))^2
    public double getBMI() {
        double heightInMeters = height / 100.0;
        return weight / (heightInMeters * heightInMeters);
    }

    public String getDetails(int currentYear) {
        return "Patient Name: " + name + "\n" +
                "Patient Age: " + getAge(currentYear) + "\n" +
                "Patient Height (cm): " + height + "\n" +
                "Patient Weight (kg): " + weight + "\n" +
                "Patient Blood Group: " + bloodGroup + "\n" +
                "Patient Phone Number: " + phoneNumber + "\n" +
                String.format("Patient BMI: %.2f", getBMI());
    }
}
