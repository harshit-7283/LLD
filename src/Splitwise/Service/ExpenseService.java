package Splitwise.Service;

import java.util.List;

import Splitwise.Model.Expense;
import Splitwise.Model.Split;
import Splitwise.Model.User;
import Splitwise.Strategy.SplitStrategy;

public class ExpenseService {


  public Expense createExpense(String expenseId,
      String description,
      double amount,
      User paidBy,
      List<User> users,
      SplitStrategy strategy) {

    List<Split> splits = strategy.calculateSplit(amount, users);

    Expense expense = new Expense(
        expenseId,
        description,
        amount,
        paidBy,
        splits);

    return expense;
  }
}
