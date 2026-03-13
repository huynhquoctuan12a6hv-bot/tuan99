package Until;

import java.time.LocalDate;
import java.time.Period;

public class Validator {
	public static boolean checkAge(LocalDate birthDate) {
        int age = Period.between(birthDate, LocalDate.now()).getYears();
        return age >= 15 && age <= 110;
    }

    public static boolean checkGPA(double gpa) {
        return gpa >= 0.0 && gpa <= 10.0;
    }

    public static boolean checkMajor(String major) {
        return major.equals("CNTT") || major.equals("KTPM");
    }

    public static boolean checkStudentId(String id) {
        return id.matches("455105\\d{4}") || id.matches("455109\\d{4}");
    }

    public static String normalizeName(String name) {

        name = name.trim().toLowerCase();
        String[] words = name.split("\\s+");

        String result = "";

        for (String w : words) {
            result += Character.toUpperCase(w.charAt(0)) + w.substring(1) + " ";
        }

        return result.trim();
    }

}
