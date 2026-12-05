class TrafficLight {
    private final String id;
    private String color;

    // Initializes the traffic light with a fixed ID and starting color "RED"
    public TrafficLight(String id) {
        this.id = id;
        this.color = "RED";
    }

    // Returns the read-only ID of the traffic light
    public String getId() {
        return id;
    }

    // Returns the current color without allowing external modification
    public String getColor() {
        return color;
    }

    // Advances the light one step in the cycle: RED -> GREEN -> YELLOW -> RED
    public String next() {
        if ("RED".equals(color)) {
            color = "GREEN";
        } else if ("GREEN".equals(color)) {
            color = "YELLOW";
        } else {
            color = "RED";
        }
        return color;
    }
}

public class WEEK7_Q9 {
    public static void main(String[] args) {
        TrafficLight t = new TrafficLight("TL-9");
        System.out.println("ID: " + t.getId());
        System.out.println("Initial: " + t.getColor()); // RED
        System.out.println("Next 1: " + t.next());     // GREEN
        System.out.println("Next 2: " + t.next());     // YELLOW
        System.out.println("Next 3: " + t.next());     // RED
    }
}