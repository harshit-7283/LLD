package Splitwise.Strategy;

import java.util.ArrayList;
import java.util.List;

import Splitwise.Model.EqualSplit;
import Splitwise.Model.Split;
import Splitwise.Model.User;

public class EqualSplitStrategy implements SplitStrategy {
  public List<Split> calculateSplit(double amount, List<User> users) {

        List<Split> splits = new ArrayList<>();

        double splitAmount = amount / users.size();

        for (User user : users) {
            splits.add(new EqualSplit( splitAmount, user));
        }

        return splits;
    }
}
