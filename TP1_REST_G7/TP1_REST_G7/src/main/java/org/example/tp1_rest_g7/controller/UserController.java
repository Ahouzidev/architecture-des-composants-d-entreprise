package org.example.tp1_rest_g7.controller;
import org.example.tp1_rest_g7.model.User;
import org.example.tp1_rest_g7.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/UserController")
public class UserController {

    private final UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/user/{p}")
    public User getUser(@PathVariable("p") Integer id) {
        return userService.getUser(id);
    }

    @GetMapping("/users")
    public List<User> getUsers() {
        return userService.getAllUsers();
    }


    @PostMapping("/add")
    public String addUtilisateur(@RequestBody User user) {
        return userService.addUser(user);
    }

    @PutMapping("/update/{p}")
    public String updateUser(@PathVariable("p") int id, @RequestBody User user) {
        return userService.updateUser(id, user);
    }

    @DeleteMapping("/supp")
    public void SupprimerUser(@RequestParam("p") Integer id){
        userService.suppUser(id);
    }
}
