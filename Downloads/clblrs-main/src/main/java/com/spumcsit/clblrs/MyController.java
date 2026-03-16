package com.spumcsit.clblrs;

import java.sql.Timestamp;
import java.time.Instant;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;


@Controller
public class MyController {
    
    @Autowired
    private UserRepository userRepo;
    
    @GetMapping("/")
    public String index() {
        return "index";
    }
    
    // CREATE PAGE
    @GetMapping("/create")
    public String createPage(Model model){
        model.addAttribute("user", new Users());
        return "create";
    }
    
    // POST
    @PostMapping("/submit")
    public String submitApplication(Users user) {
        Timestamp now = Timestamp.from(Instant.now());
        
        user.setCreatedAt(now);
        user.setUpdatedAt(now);
        userRepo.save(user);
        return "success";
    }

    // VIEW USERS TABLE
    @GetMapping("/users")
    public String viewUsers(Model model){
        model.addAttribute("listUsers", userRepo.findAll());
        return "view";
    }

    // UPDATE PAGE
    @GetMapping("/edit/{id}")
    public String editUser(@PathVariable Long id, Model model){

    Optional<Users> userOptional = (Optional<Users>) userRepo.findById(id);
        if (userOptional.isPresent()) {
        Users user = userOptional.get();
             model.addAttribute("user", user);
             
             return "update";
}       else {
    // Handle user not found - redirect or show error
    return "redirect:/users";
}     
    }

    // DELETE USER
  // 1. Show the confirmation page
@GetMapping("/confirm-delete/{id}")
public String showDeleteConfirmation(@PathVariable Long id, Model model) {
    
    Optional<Users> user = (Optional<Users>) userRepo.findById(id); 
    if (user.isPresent()) {
        model.addAttribute("user", user.get());
        return "delete";
    }
    return "redirect:/users";
}
@Autowired
private JdbcTemplate jdbcTemplate; 

@GetMapping("/delete/execute/{id}")
public String executeDelete(@PathVariable Long id) {
    try {
        jdbcTemplate.update("DELETE FROM sessions WHERE user_id = ?", id);
        jdbcTemplate.update("DELETE FROM faces WHERE user_id = ?", id);
        userRepo.deleteById(id);
    } catch (DataAccessException e) {
    }
    
    return "redirect:/users?deleted=true"; 
}
}

    
    
