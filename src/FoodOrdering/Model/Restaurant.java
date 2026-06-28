package FoodOrdering.Model;

import FoodOrdering.Enum.RestaurantType;

public class Restaurant {
  Menu menu;
  boolean isOpen;
  RestaurantType restaurantType;

  public Menu showMenu(){
    return new Menu();
  }
}
