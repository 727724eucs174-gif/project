package com.examly.springapp.controller;

import com.examly.springapp.model.AdminUser;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/admin")

public class AdminUserController {

  private final List<AdminUser> admins = new ArrayList<>();

  @PostMapping("/create")
  public AdminUser add(@RequestBody AdminUser admin) {
    admin.setId(1L);
    admins.add(admin);
    return admin;
  }

  @GetMapping("/{id}")
  public AdminUser get(@PathVariable Long id) {
    AdminUser a = new AdminUser();
    a.setId(id);
    a.setUsername("admin1");
    return a;
  }

  @PutMapping("/{id}")
  public AdminUser update(@PathVariable Long id, @RequestBody AdminUser admin) {
    admin.setId(id);
    return admin;
  }

  @GetMapping
  public List<AdminUser> getAll() {
    return admins;
  }
}

