package com.example.restfullApi.controller;

import com.example.restfullApi.model.User;
import com.example.restfullApi.service.UserService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
  private final UserService service;

  public UserController(UserService service){
    this.service = service;
  }

  @GetMapping
  public List<User> getAllUsers(){
    return service.findAll();
  }

  @GetMapping("/{id}")
  public User getUser(@PathVariable Long id){
    return service.findById(id);
  }

  @PostMapping()
  public User createUser(@RequestBody User user){
    return service.create(user);
  }

  @PutMapping("/{id}")
  public User updateUser(@PathVariable Long id, @RequestBody User user){
    return service.update(id, user);
  }

  @DeleteMapping("/{id}")
  public void deleteUser(@PathVariable Long id){
    service.delete(id);
  }
}
