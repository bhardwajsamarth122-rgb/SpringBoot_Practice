package in.samarth.service;

import in.samarth.model.User;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UserService {

    private Map<Integer, User> userDB;

    public UserService(){
        userDB = new HashMap<>();
    }


    public User createUser(User user) {
        userDB.put(user.getId(), user);
        return user;
    }

    public List<User> getAllUsers() {
        List<User> lst = new ArrayList<>();
        for(User user : userDB.values()){
            lst.add(user);
        }
        return lst;
    }

    public User getUserIdBy(Integer id){
        return userDB.getOrDefault(id, null);
    }

    public User updateUser(Integer id, User user){
        if(!userDB.containsKey(id)){
            return null;
        }
        userDB.put(id, user);
        return user;
    }

    public User deleteUser(Integer id){
        return userDB.remove(id);
    }

}
