package ShoppingCart.Model;

import java.util.*;

public class Cart {
  private int cartId;
  private Map<Integer, CartItem> items = new HashMap<>();

  public void addItem(Product product, int quantity){
    if(product.getQuantity() < quantity){
      return;
    }

    CartItem item = items.get(product.getProductId());
    if(item == null){
      items.put(product.getProductId(), new CartItem(1, product, quantity));
    } else {
      item.setQuantity(item.getQuantity() + quantity);
    }
  }

  public void removeItem(Product product){
    items.remove(product.getProductId());
  }

  public void updateQuantity(Product product, int quantity){
    CartItem item = items.get(product.getProductId());
    item.setQuantity(quantity);
  }

  //  public double getTotal() {
  //     //  double subtotal = getSubtotal();
  //       double totalDiscount = 0.0;
  //       for (Offer offer : offers) {
  //           totalDiscount += offer.apply(this);
  //       }
  //       double tax = 0.1 * subtotal; // example: 10% tax
  //       double finalTotal = subtotal + tax - totalDiscount;
  //       if (finalTotal < 0) finalTotal = 0;
  //       return finalTotal;
  //   }

    // On checkout: check stock, adjust inventory, return Order or null if fails
    // public Order checkout(User user) {
    //     // First, stock check
    //     for (CartItem item : items.values()) {
    //         if (item.getProduct().getStockQty() < item.getQuantity()) {
    //             System.out.println("Cannot checkout: Not enough stock for " + item.getProduct().getName());
    //             return null;
    //         }
    //     }
    //     // All good, reduce stock
    //     for (CartItem item : items.values()) {
    //         item.getProduct().reduceStock(item.getQuantity());
    //     }
    //     Order order = new Order(UUID.randomUUID().toString(), user, new ArrayList<>(items.values()), getTotal());
    //     System.out.println("Checkout successful! Order Total: $" + getTotal());
    //     items.clear(); // Empty cart
    //     offers.clear();
    //     return order;
    // }

}
