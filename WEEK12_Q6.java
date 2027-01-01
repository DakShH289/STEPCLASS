import java.util.Scanner;

public class WEEK12_Q6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int billedRooms = 0;
        int totalBill = 0;

        for (int i = 0; i < n; i++) {
            String roomNo = sc.next();
            int units = sc.nextInt();

            if (units < 0) {
                System.out.println(roomNo + ": invalid reading");
                continue;
            }

            int bill = 0;

            if (units <= 100) {
                bill = units * 3;
            } 
            else if (units <= 200) {
                bill = (100 * 3) + (units - 100) * 5;
            } 
            else {
                bill = (100 * 3) + (100 * 5) + (units - 200) * 8;
            }

            bill += 50;

            totalBill += bill;
            billedRooms++;

            System.out.println(roomNo + ": " + units + " units, bill " + bill);
        }

        System.out.println("Rooms billed " + billedRooms + ", total " + totalBill);

        sc.close();
    }
}