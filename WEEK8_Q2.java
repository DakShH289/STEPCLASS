import java.time.LocalDate;
import java.util.Scanner;

// Parent abstract class
abstract class LibraryItem {
    abstract LocalDate calculateDueDate(LocalDate currentDate);
}

// Book class
class Book extends LibraryItem {
    LocalDate calculateDueDate(LocalDate currentDate) {
        return currentDate.plusDays(14);
    }
}

// DVD class
class DVD extends LibraryItem {
    LocalDate calculateDueDate(LocalDate currentDate) {
        return currentDate.plusDays(7);
    }
}

// Magazine class
class Magazine extends LibraryItem {
    LocalDate calculateDueDate(LocalDate currentDate) {
        return currentDate.plusDays(3);
    }
}

// Main class
public class WEEK8_Q2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        sc.nextLine();

        LocalDate currentDate = LocalDate.of(2023, 10, 26);

        for (int i = 0; i < n; i++) {

            String line = sc.nextLine();

            int space = line.indexOf(" ");

            String type = line.substring(0, space);
            String title = line.substring(space + 1).trim();

            // Remove quotation marks
            title = title.replace("\"", "");

            LibraryItem item;

            if (type.equals("BOOK")) {
                item = new Book();
            }
            else if (type.equals("DVD")) {
                item = new DVD();
            }
            else {
                item = new Magazine();
            }

            LocalDate dueDate = item.calculateDueDate(currentDate);

            System.out.println(title + ": " + dueDate);
        }

        sc.close();
    }
}