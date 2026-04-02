package com.klu.Controller;
import com.klu.model.User;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class HomeUserRestController {
 @GetMapping("/{id}")
 public User getUser(@PathVariable int id) {
  return new User(id, "Raju");
 }
 @PostMapping("/create")
 public User createUser(@RequestBody User user) {
  return user;
 }
 @PutMapping("/{id}")
 public User updateUser(@PathVariable int id , @RequestBody User user) {
  user.setId(id);
  return user;
 }
 @DeleteMapping("/{id}")
 public String deleteUser(@PathVariable int id) {
  return "User deleted with id "+id + "";
 }

}