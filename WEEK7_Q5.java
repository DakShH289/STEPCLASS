class AttendanceSheet {

    private String[] students;
    private int count = 0;

    // Constructor
    AttendanceSheet(int size) {
        students = new String[size];
    }

    // Method to mark a student present
    public void markPresent(String name) {

        // Check if student is already present
        if (isPresent(name)) {
            System.out.println(name + " is already marked present.");
            return;
        }

        // Check if array is full
        if (count < students.length) {
            students[count] = name;
            count++;
            System.out.println(name + " marked present.");
        } else {
            System.out.println("Attendance sheet is full.");
        }
    }

    // Method to return total present students
    public int getPresentCount() {
        return count;
    }

    // Method to check whether a student is present
    public boolean isPresent(String name) {

        for (int i = 0; i < count; i++) {
            if (students[i].equals(name)) {
                return true;
            }
        }

        return false;
    }
}

public class WEEK7_Q5 {
    public static void main(String[] args) {

        AttendanceSheet sheet = new AttendanceSheet(30);

        sheet.markPresent("Ana");
        sheet.markPresent("Ben");
        sheet.markPresent("Ana");

        System.out.println("Present Count: " + sheet.getPresentCount());

        System.out.println("Is Ben present? " + sheet.isPresent("Ben"));
        System.out.println("Is Chen present? " + sheet.isPresent("Chen"));
    }
}