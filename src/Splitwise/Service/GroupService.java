package Splitwise.Service;

import Splitwise.Model.Expense;
import Splitwise.Model.Group;
import Splitwise.Model.User;

public class GroupService {

  public void addMember(Group group, User user){
    group.addMember(user);
  }

  public void addExpense(Group group, Expense expense){
    group.addExpense(expense);
  }
}
