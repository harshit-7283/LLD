package Splitwise.Service;

import Splitwise.Model.Group;
import Splitwise.Model.User;

public class UserService {

  void updateUserInfo(User user){
    
  }

  void addUserToGroup(Group group, User user){
    user.addGroup(group);
  }
}
