import java.util.Scanner;

// Parent abstract class
abstract class Question {
    abstract double gradeAnswer(String correctAnswer, String studentAnswer, double points);
}

// MCQ class
class MCQ extends Question {
    double gradeAnswer(String correctAnswer, String studentAnswer, double points) {
        if (correctAnswer.equalsIgnoreCase(studentAnswer)) {
            return points;
        }
        return 0;
    }
}

// True False class
class TF extends Question {
    double gradeAnswer(String correctAnswer, String studentAnswer, double points) {
        if (correctAnswer.equalsIgnoreCase(studentAnswer)) {
            return points;
        }
        return 0;
    }
}

// Essay class
class Essay extends Question {
    double gradeAnswer(String correctAnswer, String studentAnswer, double points) {

        String[] keywords = correctAnswer.split(",");
        int count = 0;

        for (int i = 0; i < keywords.length; i++) {
            if (studentAnswer.toLowerCase().contains(keywords[i].trim().toLowerCase())) {
                count++;
            }
        }

        if (count >= 2) {
            return points * 0.75;
        }
        else if (count == 1) {
            return points * 0.50;
        }
        else {
            return 0;
        }
    }
}

// Main class
public class WEEK8_Q4 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = Integer.parseInt(sc.nextLine());
        double total = 0;

        for (int i = 0; i < n; i++) {

            String line = sc.nextLine();

            // Extract input values
            String[] data = line.split("\"");

            String type = data[0].trim().split(" ")[0];

            String correctAnswer = data[2].trim();
            String studentAnswer = data[4].trim();

            double points = Double.parseDouble(data[5].trim());

            Question q;

            if (type.equals("MCQ")) {
                q = new MCQ();
            }
            else if (type.equals("TF")) {
                q = new TF();
            }
            else {
                q = new Essay();
            }

            double score = q.gradeAnswer(correctAnswer, studentAnswer, points);

            System.out.printf("%s: %.2f%n", type, score);

            total += score;
        }

        System.out.printf("Total Score: %.2f%n", total);

        sc.close();
    }
}