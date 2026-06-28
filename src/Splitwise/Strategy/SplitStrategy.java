package Splitwise.Strategy;

import java.util.List;

import Splitwise.Model.Split;
import Splitwise.Model.User;

public interface SplitStrategy {
  List<Split> calculateSplit(double amount, List<User> users);
}
