package Splitwise.Model;

import java.util.List;

public class Expense {
  private String expenseId;
  private String desc;
  private double amount;
  private User paidBy;
  private List<Split> splits;

  public Expense(String expenseId,
                   String description,
                   double amount,
                   User paidBy,
                   List<Split> splits) {

        this.expenseId = expenseId;
        this.desc = description;
        this.amount = amount;
        this.paidBy = paidBy;
        this.splits = splits;
    }

   public User getPaidBy() {
        return paidBy;
    }

    public List<Split> getSplits() {
        return splits;
    }

}
