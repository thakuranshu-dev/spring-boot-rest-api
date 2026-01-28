package com.example.restfullApi.service;

import com.example.restfullApi.model.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class UserService {
  private final Map<Long, User> users = new HashMap<>();
  private Long nextId = 1L;

  public List<User> findAll(){
    return new ArrayList<>(users.values());
  }

  public User findById(Long id){
    return users.get(id);
  }

  public User create(User user){
    user.setId(nextId++);
    users.put(user.getId(), user);
    return user;
  }

  public User update(Long id, User user){
    user.setId(id);
    users.put(id, user);
    return user;
  }

  public void delete(Long id){
    users.remove(id);
  }
}
