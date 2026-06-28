package Splitwise.Model;

public abstract class Split {
  private double amount;
  private User user;
  public Split(double amount, User user) {
    this.amount = amount;
    this.user = user;
  }
  public double getAmount() {
    return amount;
  }
  public void setAmount(double amount) {
    this.amount = amount;
  }
  public User getUser() {
    return user;
  }
  public void setUser(User user) {
    this.user = user;
  }
  
  
}


//should create seperate class for all this split type
class ExactExpense extends Split{
  public ExactExpense(double amount, User user){
      super(amount, user);
  }
  
}


class PercentExpense extends Split{
double percent;
  public PercentExpense(double amount, User user, double percent){
      super(amount, user);
      this.percent = percent;
  }
  
}


