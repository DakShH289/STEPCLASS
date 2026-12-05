class PasswordChecker {
    private final String password;

    // Accepts the password once; marked final so it cannot be reassigned
    public PasswordChecker(String password) {
        this.password = (password != null) ? password : "";
    }

    // Evaluates strength using length and returns only the rating label
    public String getStrength() {
        int length = password.length();
        if (length < 6) {
            return "Weak";
        } else if (length <= 9) {
            return "Medium";
        } else {
            return "Strong";
        }
    }
}

public class WEEK7_Q8 {
    public static void main(String[] args) {
        PasswordChecker pcWeak = new PasswordChecker("abcd");
        System.out.println("abcd -> " + pcWeak.getStrength()); // Weak

        PasswordChecker pcMedium = new PasswordChecker("abcdefgh");
        System.out.println("abcdefgh -> " + pcMedium.getStrength()); // Medium

        PasswordChecker pcStrong10 = new PasswordChecker("abcdefghij");
        System.out.println("abcdefghij -> " + pcStrong10.getStrength()); // Strong

        PasswordChecker pcStrong12 = new PasswordChecker("abcdefghijkl");
        System.out.println("abcdefghijkl -> " + pcStrong12.getStrength()); // Strong
    }
}