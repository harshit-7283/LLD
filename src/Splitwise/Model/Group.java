package Splitwise.Model;

import java.util.ArrayList;
import java.util.List;

public class Group {
  private int groupId;
  private String groupName;
  private List<User> users = new ArrayList<>();
  private List<Expense> expenses = new ArrayList<>();

  public Group(int groupId, String groupName) {
    this.groupId = groupId;
    this.groupName = groupName;
  }

  public void addMember(User user){
    users.add(user);
  }

  public void addExpense(Expense expense){
    expenses.add(expense);
  }

  public List<User> getUsers(){
        return users;
    }
}
