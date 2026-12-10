import java.util.Scanner;

abstract class Appliance {
    double power;

    Appliance(double power) {
        this.power = power;
    }

    // Common method to calculate electricity units
    double calculateUnits(double hours) {
        return (power * hours) / 1000;
    }
}

// Interface for appliances supporting saver mode
interface SaverMode {
    double applySaver(double units);
}

class Fridge extends Appliance {
    Fridge() {
        super(150);
    }
}

class AC extends Appliance implements SaverMode {
    AC() {
        super(1500);
    }

    public double applySaver(double units) {
        return units * 0.75;
    }
}

class TV extends Appliance {
    TV() {
        super(100);
    }
}

class Washer extends Appliance implements SaverMode {
    Washer() {
        super(500);
    }

    public double applySaver(double units) {
        return units * 0.75;
    }
}

public class Q10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        double totalCost = 0;

        for (int i = 0; i < n; i++) {
            String type = sc.next();
            double hours = sc.nextDouble();

            boolean saver = false;

            if (sc.hasNext("SAVER")) {
                sc.next();
                saver = true;
            }

            Appliance appliance = null;

            if (type.equalsIgnoreCase("FRIDGE")) {
                appliance = new Fridge();
            }
            else if (type.equalsIgnoreCase("AC")) {
                appliance = new AC();
            }
            else if (type.equalsIgnoreCase("TV")) {
                appliance = new TV();
            }
            else if (type.equalsIgnoreCase("WASHER")) {
                appliance = new Washer();
            }

            // Check saver mode support
            if (saver && !(appliance instanceof SaverMode)) {
                System.out.println(type + ": saver mode not supported");
                continue;
            }

            double units = appliance.calculateUnits(hours);

            // Apply saver mode if requested
            if (saver) {
                SaverMode s = (SaverMode) appliance;
                units = s.applySaver(units);
            }

            double cost = units * 8;

            System.out.printf(
                "%s: Units=%.2f Cost=%.2f%n",
                type, units, cost
            );

            totalCost += cost;
        }

        System.out.printf("Total Cost: %.2f%n", totalCost);

        sc.close();
    }
}