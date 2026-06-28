package Splitwise.Model;
import java.util.*;

public class User {
  int userId;
  String name;
  String email;
  List<Group> groups = new ArrayList<>();
  Map<User, Double> balances = new HashMap<>();

  public User(int userId, String name, String email) {
    this.userId = userId;
    this.name = name;
    this.email = email;
  }


  public void  addGroup(Group group){
    groups.add(group);
  }

  public Map<User, Double> getBalances() {
        return balances;
    }
}


