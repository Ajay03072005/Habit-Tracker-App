package service;

import model.user;

import java.util.HashMap;

public class Authenticate {
    public HashMap<String,user> map = new HashMap<>();
    public boolean register(String username, String password) {
        if(map.containsKey(username)){
            return false;
        }
        else{
            map.put(username,new user(username,password));
            return true;
        }
    }
    public boolean login(String username, String password) {
        if(!map.containsKey(username)){
            return false;
        }
        user u = map.get(username);
        return u.password.equals(password);
    }
}
