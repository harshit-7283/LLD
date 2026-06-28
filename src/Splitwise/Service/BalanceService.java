package Splitwise.Service;

import java.util.List;

import Splitwise.Model.Split;
import Splitwise.Model.User;

public class BalanceService {
  
  public void updateBalances(User paidBy, List<Split> splits){
    for(Split split : splits){
      User user = split.getUser();
      double amount = split.getAmount();
      if(user == paidBy) continue;

      paidBy.getBalances().put(user, paidBy.getBalances().getOrDefault(user, 0.0) + amount);
      user.getBalances().put(
                    paidBy,
                    user.getBalances().getOrDefault(paidBy, 0.0) - amount
            );

    }
  }
}
