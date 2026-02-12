package org.example.tp1_rest_g7.service;


import org.example.tp1_rest_g7.model.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


@Service
public class UserService {
    private List<User> userList;

    public UserService() {
        userList = new ArrayList<>();
        User user1 = new User(1, "zohair", "zohair@mail.com");
        User user2 = new User(2, "hossam", "hossam@mail.com");
        User user3 = new User(3, "walid", "walid@mail.com");
        User user4 = new User(4, "uzi", "uzi@mail.com");
        userList.addAll(Arrays.asList(user1, user2, user3, user4));
    }

    public User getUser(Integer id) {
        for (User usr : userList) {
            if (usr.getId() == id) {
                return usr;
            }
        }
        return null;
    }

    public List<User> getAllUsers() {
        return userList;
    }



    public String updateUser(int id, User user) {
        int i = 0;
        for (User usr : userList) {
            if (usr.getId() == id) {
                userList.set(i, user);
                return String.format("L'utilisateur %s a été bien modifié !", id);
            }
            i++;
        }
        return String.format("L'utilisateur %s n'existe pas !", id);
    }

    public String addUser(User user) {
        userList.add(user);
        return String.format("L'utilisateur %s a été bien ajouté !", user.getId());
    }

    public void suppUser(Integer id){
        for(User usr:userList)
            if(id==usr.getId()) {
                userList.remove(usr);
            }
    }
    public List<User> getUsers(){
        return userList;
    }

}