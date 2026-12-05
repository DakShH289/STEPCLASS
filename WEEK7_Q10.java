class Cart {
    private final String cartId;
    private final int[] prices;
    private int itemCount;

    // Initializes the cart with a fixed ID and maximum item capacity
    public Cart(String cartId, int maxItems) {
        if (maxItems <= 0) {
            throw new IllegalArgumentException("Cart capacity must be greater than zero.");
        }
        this.cartId = cartId;
        this.prices = new int[maxItems];
        this.itemCount = 0;
    }

    // Adds an item price if space is available and the price is valid
    public boolean addItem(int price) {
        if (price < 0) {
            System.out.println("Invalid item price: " + price);
            return false;
        }
        if (itemCount >= prices.length) {
            System.out.println("Cart is full. Cannot add item with price: " + price);
            return false;
        }
        prices[itemCount] = price;
        itemCount++;
        return true;
    }

    // Computes and returns the total sum of added item prices on request
    public int getTotal() {
        int total = 0;
        for (int i = 0; i < itemCount; i++) {
            total += prices[i];
        }
        return total;
    }

    // Returns the read-only count of items currently in the cart
    public int getItemCount() {
        return itemCount;
    }

    // Returns the read-only cart identifier
    public String getCartId() {
        return cartId;
    }
}

public class WEEK7_Q10 {
    public static void main(String[] args) {
        Cart cart = new Cart("CART-5", 20);
        cart.addItem(250);
        cart.addItem(99);
        cart.addItem(151);

        System.out.println("Cart ID: " + cart.getCartId());
        System.out.println("Total: " + cart.getTotal());         // Output: 500
        System.out.println("Item Count: " + cart.getItemCount()); // Output: 3
    }
}